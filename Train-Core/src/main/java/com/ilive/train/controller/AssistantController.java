package com.ilive.train.controller;

import cn.hutool.http.HttpRequest;
import cn.hutool.http.HttpResponse;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.ilive.common.core.domain.OutVo;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.Data;
import lombok.extern.slf4j.Slf4j;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.apache.poi.xwpf.usermodel.XWPFDocument;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.text.PDFTextStripper;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * AI 项目助手会话控制器
 *
 * <p>对接实验二编排的 Dify chatflow：配置 train.assistant.dify-url / api-key 后转发；
 * 未配置或调用异常时返回规则兜底回复，保证前端会话链路可联调。接口契约与前端
 * /api/assistant/chat 对齐：入参 { message }，出参 { reply }。</p>
 *
 * @author group3
 * @since 2026/12/11
 */
@Slf4j
@RestController
@Api(tags = "实验五-AI 项目助手会话")
@RequestMapping("/api/assistant")
public class AssistantController {

    /** Dify 应用 API 地址 base（末尾不带 /chat-messages）；留空则走规则兜底 */
    @Value("${train.assistant.dify-base-url:}")
    private String difyBaseUrl;

    /** 兼容旧配置：直接配置完整端点（/chat-messages 或 /workflows/run） */
    @Value("${train.assistant.dify-url:}")
    private String difyUrl;

    /** Dify 应用 API Key（app- 开头） */
    @Value("${train.assistant.api-key:}")
    private String apiKey;

    /** 会话归属用户标识（Dify 必填 user 字段） */
    @Value("${train.assistant.user:group3}")
    private String assistantUser;

    /** 应用类型：chatflow / workflow */
    @Value("${train.assistant.app-type:chatflow}")
    private String appType;

    private static final ObjectMapper OBJECT_MAPPER = new ObjectMapper();

    @ApiOperation("发送会话消息，取回助手回复")
    @PostMapping("/chat")
    public OutVo<AssistantReply> chat(@RequestBody AssistantChatReq req) {
        String message = req == null ? "" : req.getMessage() == null ? "" : req.getMessage().trim();
        String docText = req == null ? "" : req.getDocText() == null ? "" : req.getDocText().trim();
        String scene = req == null || req.getScene() == null ? "BASIC" : req.getScene().trim();
        String difyFileId = req == null ? null : req.getDifyFileId();
        String reply = forwardToDify(message, docText, scene, difyFileId);
        if (reply == null || reply.trim().isEmpty()) {
            reply = fallbackReply(message, docText, scene);
        } else {
            // 清洗 Dify 原文里的 JSON 代码块与工程接口提醒，避免直接展示给用户
            reply = sanitizeReply(reply);
        }
        AssistantFill fill = buildFill(message, docText, scene, reply, req == null ? null : req.getPrevFill());
        // BASIC 场景且抽到结构化信息时，统一渲染成中文字段清单，不展示原始 JSON
        if (fillHasBasic(fill) && !"FILE".equalsIgnoreCase(scene) && !"PHASE".equalsIgnoreCase(scene)) {
            reply = renderSummary(fill);
        }
        AssistantReply result = new AssistantReply();
        result.setReply(reply);
        result.setFill(fill);
        return OutVo.ok(result);
    }

    @ApiOperation("解析上传文档（docx / xlsx / txt）为纯文本，供助手回填")
    @PostMapping("/parseDoc")
    public OutVo<DocParseResult> parseDoc(@RequestParam("file") MultipartFile file) {
        DocParseResult result = new DocParseResult();
        if (file == null || file.isEmpty()) {
            throw new com.ilive.common.core.exception.BizException("上传文件不能为空");
        }
        result.setFileName(file.getOriginalFilename());
        String extension = extensionOf(file.getOriginalFilename());
        String text;
        try {
            if ("docx".equals(extension)) {
                text = readDocx(file);
            } else if ("xlsx".equals(extension)) {
                text = readXlsx(file);
            } else if ("txt".equals(extension)) {
                text = readText(file);
            } else if ("pdf".equals(extension)) {
                text = readPdf(file);
            } else {
                text = "";
                result.setUnsupported(true);
            }
        } catch (Exception e) {
            log.warn("文档解析失败：{}", e.getMessage());
            text = "";
            result.setUnsupported(true);
        }
        result.setDocText(text);
        // 同步把原始文档上传到 Dify 文件库，聊天时通过 files 通道引用，保证工作流节点读到全文
        result.setDifyFileId(uploadFileToDify(file));
        return OutVo.ok(result);
    }

    /** 转发 Dify chatflow / workflow；未配置或异常时返回 null，由调用方走兜底 */
    private String forwardToDify(String message, String docText, String scene, String difyFileId) {
        String endpoint = resolveEndpoint();
        boolean hasFile = difyFileId != null && !difyFileId.trim().isEmpty();
        if (endpoint == null || ((message == null || message.isEmpty()) && (docText == null || docText.isEmpty()) && !hasFile)) {
            return null;
        }
        try {
            String query = buildQuery(message, docText, hasFile);
            Map<String, Object> bodyMap = new LinkedHashMap<>();
            bodyMap.put("query", query);
            bodyMap.put("inputs", new LinkedHashMap<>());
            bodyMap.put("response_mode", "blocking");
            bodyMap.put("user", assistantUser);
            if (hasFile) {
                Map<String, Object> fileRef = new LinkedHashMap<>();
                fileRef.put("type", "document");
                fileRef.put("transfer_method", "local_file");
                fileRef.put("upload_file_id", difyFileId.trim());
                bodyMap.put("files", Collections.singletonList(fileRef));
            }
            String body = OBJECT_MAPPER.writeValueAsString(bodyMap);
            HttpRequest request = HttpRequest.post(endpoint)
                .header("Content-Type", "application/json")
                .body(body)
                .timeout(45000);
            if (apiKey != null && !apiKey.trim().isEmpty()) {
                request.header("Authorization", "Bearer " + apiKey.trim());
            }
            try (HttpResponse response = request.execute()) {
                if (!response.isOk()) {
                    log.warn("Dify 助手返回非 200：{}，{}", response.getStatus(), response.body());
                    return null;
                }
                return cleanAnswer(extractAnswer(response.body()));
            }
        } catch (Exception e) {
            log.warn("转发 AI 助手失败，走规则兜底：{}", e.getMessage());
            return null;
        }
    }

    /** 上传原始文档到 Dify 文件库，返回 upload_file_id；未配置 / 失败返回 null（原生 multipart，避开 Hutool 版本差异） */
    private String uploadFileToDify(MultipartFile file) {
        String url = resolveFileUploadUrl();
        if (url == null || file == null || file.isEmpty()) {
            return null;
        }
        String boundary = "----DifyBoundary" + System.currentTimeMillis();
        HttpURLConnection conn = null;
        try {
            conn = (HttpURLConnection) new URL(url).openConnection();
            conn.setRequestMethod("POST");
            conn.setConnectTimeout(15000);
            conn.setReadTimeout(45000);
            conn.setDoOutput(true);
            conn.setRequestProperty("Authorization", "Bearer " + apiKey.trim());
            conn.setRequestProperty("Content-Type", "multipart/form-data; boundary=" + boundary);

            String filename = file.getOriginalFilename() == null ? "upload.dat" : file.getOriginalFilename();
            byte[] fileBytes = file.getBytes();
            ByteArrayOutputStream body = new ByteArrayOutputStream();
            writeTextPart(body, boundary, "user", assistantUser);
            writeFilePart(body, boundary, "file", filename, fileBytes);
            body.write(("--" + boundary + "--\r\n").getBytes(StandardCharsets.UTF_8));

            try (OutputStream out = conn.getOutputStream()) {
                out.write(body.toByteArray());
            }
            int status = conn.getResponseCode();
            InputStream stream = status >= 200 && status < 300 ? conn.getInputStream() : conn.getErrorStream();
            String resp = readAll(stream);
            if (status < 200 || status >= 300) {
                log.warn("Dify 文件上传非 200：{}，{}", status, resp);
                return null;
            }
            return text(OBJECT_MAPPER.readTree(resp), "id");
        } catch (Exception e) {
            log.warn("上传文档到 Dify 失败，走文本兜底：{}", e.toString());
            return null;
        } finally {
            if (conn != null) {
                conn.disconnect();
            }
        }
    }

    /** 写 multipart 普通文本字段 */
    private void writeTextPart(ByteArrayOutputStream body, String boundary, String name, String value) throws Exception {
        body.write(("--" + boundary + "\r\n").getBytes(StandardCharsets.UTF_8));
        body.write(("Content-Disposition: form-data; name=\"" + name + "\"\r\n\r\n").getBytes(StandardCharsets.UTF_8));
        body.write((value == null ? "" : value).getBytes(StandardCharsets.UTF_8));
        body.write("\r\n".getBytes(StandardCharsets.UTF_8));
    }

    /** 写 multipart 文件字段 */
    private void writeFilePart(ByteArrayOutputStream body, String boundary, String name, String filename, byte[] content) throws Exception {
        body.write(("--" + boundary + "\r\n").getBytes(StandardCharsets.UTF_8));
        body.write(("Content-Disposition: form-data; name=\"" + name + "\"; filename=\"" + filename + "\"\r\n").getBytes(StandardCharsets.UTF_8));
        body.write("Content-Type: application/octet-stream\r\n\r\n".getBytes(StandardCharsets.UTF_8));
        body.write(content);
        body.write("\r\n".getBytes(StandardCharsets.UTF_8));
    }

    /** 读取输入流为字符串 */
    private String readAll(InputStream stream) throws Exception {
        if (stream == null) {
            return "";
        }
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        byte[] buf = new byte[4096];
        int n;
        while ((n = stream.read(buf)) != -1) {
            out.write(buf, 0, n);
        }
        return out.toString("UTF-8");
    }

    /** 组装发送给 Dify 的 query：用户消息为主；文档已走 files 通道时不再重复拼入全文，否则附带上文档解析文本（截断防超长） */
    private String buildQuery(String message, String docText, boolean hasFile) {
        String msg = message == null ? "" : message.trim();
        if (hasFile) {
            // 文档已走 files 通道，query 只放用户指令；用户未输入文字时补默认解析指令，避免 Dify 报 query is required
            if (msg.isEmpty()) {
                return "请阅读我上传的项目文档，提取可填写到项目表单的基础信息（项目名称、应用领域、实训方式、实训时长、应用技术、实训环境、涉及课程、教学团队、项目简介），按“标签：值”的形式分行列出供我核对。";
            }
            return msg;
        }
        String doc = docText == null ? "" : docText.trim();
        if (doc.length() > 2000) {
            doc = doc.substring(0, 2000);
        }
        if (doc.isEmpty()) {
            return msg;
        }
        if (msg.isEmpty()) {
            return "请阅读以下项目资料，提取可填写到项目表单的基础信息（项目名称、应用领域、实训方式、实训时长、应用技术、实训环境、涉及课程、教学团队、项目简介），按“标签：值”的形式列出供我核对：\n\n参考资料：\n" + doc;
        }
        return msg + "\n\n参考资料：\n" + doc;
    }

    /** 剥离推理模型输出的 <think>...</think> 段与 HTML 注释，避免推理链展示到前端 */
    private String cleanAnswer(String answer) {
        if (answer == null) {
            return null;
        }
        String cleaned = answer.replaceAll("<think>[\\s\\S]*?</think>", "")
            .replaceAll("<!--[\\s\\S]*?-->", "")
            .trim();
        return cleaned.isEmpty() ? answer.trim() : cleaned;
    }

    /**
     * 解析 base / 完整端点配置，得到实际调用地址；未配置返回 null。
     * base 以 /v1 结尾时按应用类型拼接 /chat-messages 或 /workflows/run。
     */
    private String resolveEndpoint() {
        String raw = difyBaseUrl;
        if (raw == null || raw.trim().isEmpty()) {
            raw = difyUrl;
        }
        if (raw == null || raw.trim().isEmpty()) {
            return null;
        }
        String s = raw.trim();
        if (s.endsWith("/chat-messages") || s.endsWith("/workflows/run")) {
            return s;
        }
        if (s.endsWith("/")) {
            s = s.substring(0, s.length() - 1);
        }
        String path = "workflow".equalsIgnoreCase(appType) ? "/workflows/run" : "/chat-messages";
        return s + path;
    }

    /** 解析 Dify 文件上传端点（/files/upload）；未配置返回 null */
    private String resolveFileUploadUrl() {
        String raw = difyBaseUrl;
        if (raw == null || raw.trim().isEmpty()) {
            raw = difyUrl;
        }
        if (raw == null || raw.trim().isEmpty()) {
            return null;
        }
        String s = raw.trim();
        if (s.endsWith("/chat-messages")) {
            s = s.substring(0, s.length() - "/chat-messages".length());
        }
        if (s.endsWith("/workflows/run")) {
            s = s.substring(0, s.length() - "/workflows/run".length());
        }
        if (s.endsWith("/")) {
            s = s.substring(0, s.length() - 1);
        }
        return s + "/files/upload";
    }

    /** 从 Dify 阻塞返回体中提取回复文本；兼容 chat-messages(answer) 与 workflow(result) 两种结构，解析失败回退原文 */
    private String extractAnswer(String body) {
        if (body == null || body.trim().isEmpty()) {
            return null;
        }
        try {
            JsonNode root = OBJECT_MAPPER.readTree(body);
            String answer = firstNonBlank(text(root, "answer"), text(root, "result"));
            if (answer != null) {
                return answer;
            }
            JsonNode data = root.get("data");
            if (data != null) {
                answer = firstNonBlank(text(data, "answer"), text(data, "result"));
                if (answer != null) {
                    return answer;
                }
                JsonNode outputs = data.get("outputs");
                if (outputs != null) {
                    answer = firstNonBlank(text(outputs, "result"), text(outputs, "answer"), text(outputs, "text"));
                    if (answer != null) {
                        return answer;
                    }
                }
            }
            return body.trim();
        } catch (Exception e) {
            return body.trim();
        }
    }

    /** 安全读取 JsonNode 文本字段，缺节点 / 空节点返回 null */
    private String text(JsonNode node, String field) {
        if (node == null) {
            return null;
        }
        JsonNode n = node.get(field);
        return n == null || n.isNull() ? null : n.asText();
    }

    private String firstNonBlank(String... candidates) {
        for (String candidate : candidates) {
            if (candidate != null && !candidate.trim().isEmpty()) {
                return candidate.trim();
            }
        }
        return null;
    }

    /** 规则兜底：未接 Dify 时按场景给出引导建议 */
    private String fallbackReply(String message, String docText, String scene) {
        if ("FILE".equalsIgnoreCase(scene)) {
            if (docText != null && !docText.trim().isEmpty()) {
                return "已读取项目资料，可在资料列表查看自动生成的文件说明；如需调整，直接在资料卡片上补充描述即可。";
            }
            return "建议上传以下项目资料（资料越丰富越有利于其他人了解你的项目哦）：教学大纲、实训课题资料、项目说明书。支持 .pdf / .docx / .xlsx / .txt / 图片 / 视频，上传后我会帮你整理文件说明。";
        }
        if ("PHASE".equalsIgnoreCase(scene)) {
            return "已根据材料拆分阶段与任务建议，可在步骤③左侧阶段树查看并继续增删调整。";
        }
        if (message.isEmpty()) {
            // 仅有上传文档：不再重复索要描述，告知已读取材料；结构化字段仍由 buildFill 从文档抽取
            if (docText != null && !docText.trim().isEmpty()) {
                return "已读取你上传的项目文档，正在为你整理项目基础信息；如需补充说明，可直接告诉我项目名称、应用领域或实训要求。";
            }
            return "请描述你的实训项目（例如“开发一个智能垃圾分类小程序”），或上传项目描述文件，我会帮你生成选题与简介建议。";
        }
        if (message.contains("选题") || message.contains("做什么") || message.contains("题目")) {
            return "建议按“技术栈 + 业务场景 + 实训目标”拟定选题，例如：基于 Spring Boot + Vue 的校园二手交易平台，覆盖需求分析、设计、开发、测试完整流程。你也可以告诉我意向领域，我再给 2-3 个备选题目。";
        }
        if (message.contains("简介") || message.contains("介绍") || message.contains("描述")) {
            return "项目简介可按三句话组织：背景与痛点 → 功能与技术栈 → 实训收获；控制在 500 字以内。把你写好的初稿发我，我帮你精简和润色。";
        }
        return "已收到你的描述：“" + message + "”。建议先在第 1 步补齐项目名称、应用领域、实训方式与简介，第 2 步上传需求文档 / 参考资料，第 3 步拆分阶段与任务；需要我针对选题、简介或阶段拆分给出建议，直接告诉我即可。";
    }

    /** BASIC 场景是否抽到了可展示的结构化字段 */
    private boolean fillHasBasic(AssistantFill fill) {
        return fill != null && (fill.getProjectTitle() != null || fill.getFieldCategory() != null
            || fill.getPracticeMode() != null || fill.getPracticeHours() != null || fill.getTechTags() != null
            || fill.getCourseSummary() != null || fill.getProjectIntro() != null || fill.getPracticeEnv() != null
            || fill.getTeamName() != null);
    }

    /** 把结构化建议渲染成中文字段清单（对齐参考版式），不输出 JSON */
    private String renderSummary(AssistantFill fill) {
        StringBuilder sb = new StringBuilder();
        sb.append("📋 已从文档解析出以下项目信息，请核对：\n\n");
        appendSummaryLine(sb, "项目名称", fill.getProjectTitle());
        appendSummaryLine(sb, "应用领域", fill.getFieldCategory());
        String modeText = null;
        if (fill.getPracticeMode() != null) {
            modeText = "TEAM".equals(fill.getPracticeMode()) ? "团队"
                : "PERSONAL".equals(fill.getPracticeMode()) ? "个人" : fill.getPracticeMode();
        }
        appendSummaryLine(sb, "实训方式", modeText);
        appendSummaryLine(sb, "实训时长", fill.getPracticeHours() == null ? null : fill.getPracticeHours() + "学时");
        appendSummaryLine(sb, "应用技术", fill.getTechTags());
        appendSummaryLine(sb, "实训环境", envText(fill.getPracticeEnv()));
        appendSummaryLine(sb, "涉及课程", fill.getCourseSummary() == null ? null : "《" + fill.getCourseSummary() + "》");
        appendSummaryLine(sb, "教学团队", fill.getTeamName());
        appendSummaryLine(sb, "项目简介", fill.getProjectIntro());
        sb.append("\n以上信息确认无误，请回复：确认使用此内容填写信息\n");
        sb.append("如需调整，直接告诉我改哪一项即可。");
        return sb.toString();
    }

    private void appendSummaryLine(StringBuilder sb, String label, String value) {
        String v = value == null ? "" : value.trim();
        sb.append(label).append("：").append(v.isEmpty() ? "未提供" : v).append("\n");
    }

    /** 清洗智能体原文：去掉 JSON / 代码块，以及接口路径、Header、字段名等工程提醒行 */
    private String sanitizeReply(String answer) {
        if (answer == null) {
            return null;
        }
        String withoutCode = answer.replaceAll("```[\\s\\S]*?```", "").trim();
        StringBuilder out = new StringBuilder();
        for (String line : withoutCode.split("\\r?\\n")) {
            String t = line == null ? "" : line.trim();
            if (t.isEmpty()) {
                continue;
            }
            if (t.contains("courseIds") || t.contains("courseInfo/list") || t.contains("saasId")
                || t.contains("platformCode") || t.contains("saveOrUpdate") || t.contains("请求体")
                || t.contains("Header") || t.contains("/api/") || t.toLowerCase().contains("json")) {
                continue;
            }
            out.append(t).append('\n');
        }
        String cleaned = out.toString().trim();
        return cleaned.isEmpty() ? withoutCode : cleaned;
    }

    /**
     * 从用户描述 / 文档纯文本中抽取可回填的结构化建议，按场景分流：
     * BASIC 回填标题 / 简介；FILE 回填资料说明；PHASE 回填阶段任务。
     */
    private AssistantFill buildFill(String message, String docText, String scene, String reply, AssistantFill prevFill) {
        String source = docText != null && !docText.isEmpty() ? docText : message;
        if ("FILE".equalsIgnoreCase(scene)) {
            AssistantFill f = new AssistantFill();
            f.setFileDescription(source == null ? null : describeFile(source));
            return f;
        }
        if ("PHASE".equalsIgnoreCase(scene)) {
            List<PhaseFill> phases = source == null ? null : buildPhases(source);
            AssistantFill f = new AssistantFill();
            if (phases != null && !phases.isEmpty()) {
                f.setPhases(phases);
            }
            return f;
        }

        AssistantFill fill = new AssistantFill();
        if (source == null || source.trim().isEmpty()) {
            // 本轮无文档 / 原文：直接从上一轮候选起步，再叠加本地修改指令
            mergeFill(fill, prevFill);
            applyInlineEdit(message, fill);
            return fillHasBasic(fill) ? fill : null;
        }

        // BASIC：优先从智能体回复抽取结构化建议——先“标签：值”，再 JSON 字段，最后退回原文兜底
        String title = firstNonBlank(extractLabel(reply, "项目名称"), extractLabel(source, "项目名称"),
            extractJsonField(reply, "projectTitle", "projectName", "title"), extractJsonField(source, "projectTitle", "projectName", "title"));
        String category = firstNonBlank(extractLabel(reply, "应用领域"), extractLabel(source, "应用领域"),
            extractJsonField(reply, "fieldCategory", "category", "field"), extractJsonField(source, "fieldCategory", "category", "field"));
        String modeRaw = firstNonBlank(extractLabel(reply, "实训方式"), extractLabel(source, "实训方式"),
            extractJsonField(reply, "practiceMode", "practiceType", "mode"), extractJsonField(source, "practiceMode", "practiceType", "mode"));
        String hoursRaw = firstNonBlank(extractLabel(reply, "实训时长"), extractLabel(source, "实训时长"),
            extractJsonField(reply, "practiceHours", "hours", "studyHours"), extractJsonField(source, "practiceHours", "hours", "studyHours"),
            extractJsonNumber(reply, "practiceHours", "hours", "studyHours"), extractJsonNumber(source, "practiceHours", "hours", "studyHours"));
        String tags = firstNonBlank(extractLabel(reply, "技能标签"), extractLabel(source, "技能标签"),
            extractLabel(reply, "应用技术"), extractLabel(source, "应用技术"),
            extractJsonField(reply, "techTags", "tags", "techTag"), extractJsonField(source, "techTags", "tags", "techTag"));
        String course = firstNonBlank(extractLabel(reply, "涉及课程"), extractLabel(source, "涉及课程"),
            extractJsonField(reply, "courseSummary", "course", "courseName"), extractJsonField(source, "courseSummary", "course", "courseName"));
        String intro = firstNonBlank(extractLabel(reply, "项目简介"), extractLabel(source, "项目简介"),
            extractJsonField(reply, "projectIntro", "projectDescription", "intro", "description"), extractJsonField(source, "projectIntro", "projectDescription", "intro", "description"));
        String env = firstNonBlank(extractLabel(reply, "实训环境"), extractLabel(source, "实训环境"),
            extractJsonField(reply, "practiceEnv", "env", "practiceEnvironment"), extractJsonField(source, "practiceEnv", "env", "practiceEnvironment"));
        String team = firstNonBlank(extractLabel(reply, "教学团队"), extractLabel(source, "教学团队"),
            extractJsonField(reply, "teamName", "team", "teacher"), extractJsonField(source, "teamName", "team", "teacher"));

        category = normalizeCategory(category);
        String mode = normalizeMode(modeRaw);
        Integer hours = extractHours(hoursRaw);
        course = normalizeCourse(course);
        env = normalizeEnv(env);

        boolean any = title != null || category != null || mode != null || hours != null
            || tags != null || course != null || intro != null || env != null || team != null;
        if (any) {
            fill.setProjectTitle(title);
            fill.setFieldCategory(category);
            fill.setPracticeMode(mode);
            fill.setPracticeHours(hours);
            fill.setTechTags(tags);
            fill.setCourseSummary(course);
            fill.setPracticeEnv(env);
            fill.setTeamName(team);
            if (intro != null) {
                String introText = intro.length() > 500 ? intro.substring(0, 500) : intro;
                fill.setProjectIntro(introText);
            }
        } else if (prevFill == null) {
            String[] lines = source.split("\\r?\\n");
            if (title == null) {
                title = extractMarkdownTitle(reply);
            }
            StringBuilder introBuf = new StringBuilder();
            for (String line : lines) {
                String trimmed = line == null ? "" : line.trim();
                if (trimmed.isEmpty()) {
                    continue;
                }
                if (title == null && trimmed.length() <= 64) {
                    title = trimmed;
                    continue;
                }
                if (introBuf.length() > 0) {
                    introBuf.append(" ");
                }
                introBuf.append(trimmed);
            }
            if (title != null) {
                fill.setProjectTitle(title);
            }
            String introText = introBuf.toString();
            if (!introText.isEmpty()) {
                if (introText.length() > 500) {
                    introText = introText.substring(0, 500);
                }
                fill.setProjectIntro(introText);
            }
        }

        // 多轮合并：本轮未抽到的字段沿用上一轮候选，避免局部修改时把已有结果清空
        mergeFill(fill, prevFill);
        // 本地解析“某字段改为 / 改成 X”这类确定性修改指令，直接覆盖对应字段
        applyInlineEdit(message, fill);

        return fillHasBasic(fill) ? fill : null;
    }

    /** 用上一轮候选补全本轮空缺字段；prevFill 为空直接返回 */
    private void mergeFill(AssistantFill fill, AssistantFill prevFill) {
        if (fill == null || prevFill == null) {
            return;
        }
        if (isBlank(fill.getProjectTitle())) fill.setProjectTitle(prevFill.getProjectTitle());
        if (isBlank(fill.getProjectIntro())) fill.setProjectIntro(prevFill.getProjectIntro());
        if (isBlank(fill.getFieldCategory())) fill.setFieldCategory(prevFill.getFieldCategory());
        if (isBlank(fill.getPracticeMode())) fill.setPracticeMode(prevFill.getPracticeMode());
        if (fill.getPracticeHours() == null) fill.setPracticeHours(prevFill.getPracticeHours());
        if (isBlank(fill.getTechTags())) fill.setTechTags(prevFill.getTechTags());
        if (isBlank(fill.getCourseSummary())) fill.setCourseSummary(prevFill.getCourseSummary());
        if (isBlank(fill.getPracticeEnv())) fill.setPracticeEnv(prevFill.getPracticeEnv());
        if (isBlank(fill.getTeamName())) fill.setTeamName(prevFill.getTeamName());
    }

    private boolean isBlank(String v) {
        return v == null || v.trim().isEmpty();
    }

    /**
     * 解析用户的确定性修改指令，如“实训环境改为代码编辑器”“实训方式改成团队”。
     * 命中的字段直接归一后写入 fill，优先级高于模型 / 上一轮结果。
     */
    private void applyInlineEdit(String message, AssistantFill fill) {
        if (message == null || message.trim().isEmpty() || fill == null) {
            return;
        }
        String m = message.trim();
        // 实训环境：代码编辑器 / Devops全流程 / 无环境
        String envVal = matchEditValue(m, "实训环境", "环境");
        if (envVal != null) {
            String env = normalizeEnv(envVal);
            if (env != null) fill.setPracticeEnv(env);
        }
        // 实训方式：个人 / 团队
        String modeVal = matchEditValue(m, "实训方式", "方式", "形式");
        if (modeVal != null) {
            String mode = normalizeMode(modeVal);
            if (mode != null) fill.setPracticeMode(mode);
        }
        // 实训时长：抽取数字学时
        String hoursVal = matchEditValue(m, "实训时长", "时长", "学时");
        if (hoursVal != null) {
            Integer hours = extractHours(hoursVal);
            if (hours != null) fill.setPracticeHours(hours);
        }
        // 应用技术 / 技能标签
        String tagsVal = matchEditValue(m, "应用技术", "技能标签", "技术标签", "技术栈", "技术");
        if (tagsVal != null) fill.setTechTags(tagsVal);
        // 应用领域
        String categoryVal = matchEditValue(m, "应用领域", "领域");
        if (categoryVal != null) fill.setFieldCategory(categoryVal);
        // 涉及课程
        String courseVal = matchEditValue(m, "涉及课程", "课程");
        if (courseVal != null) fill.setCourseSummary(courseVal);
        // 教学团队
        String teamVal = matchEditValue(m, "教学团队", "团队", "指导教师");
        if (teamVal != null) fill.setTeamName(teamVal);
        // 项目名称
        String titleVal = matchEditValue(m, "项目名称", "名称", "题目");
        if (titleVal != null) fill.setProjectTitle(titleVal);
        // 项目简介
        String introVal = matchEditValue(m, "项目简介", "简介", "描述");
        if (introVal != null) fill.setProjectIntro(introVal.length() > 500 ? introVal.substring(0, 500) : introVal);
    }

    /** 匹配“<标签>（改为|改成|调整为|换成|设为|更新为|是|为）<值>”，返回值文本，未命中 null */
    private String matchEditValue(String message, String... labels) {
        for (String label : labels) {
            Pattern p = Pattern.compile(
                Pattern.quote(label) + "\\s*(?:改为|改成|调整为|换成|设为|更新为|修改为|是|为)\\s*([^\\n，,。；;]+)");
            Matcher matcher = p.matcher(message);
            if (matcher.find()) {
                String v = matcher.group(1).trim();
                if (!v.isEmpty()) {
                    return v;
                }
            }
        }
        return null;
    }

    /**
     * 从智能体回复中按“标签：值”抽取指定字段；值为“未提供”或空时视为未命中返回 null。
     * 先取行内单行值，未命中再按多行块截取到下一个已知标签。
     */
    private String extractLabel(String reply, String label) {
        if (reply == null || reply.trim().isEmpty()) {
            return null;
        }
        Matcher line = Pattern.compile(Pattern.quote(label) + "[：:]\\s*([^\\n。；;]*)").matcher(reply);
        if (line.find()) {
            String value = cleanFieldValue(line.group(1));
            if (value != null) {
                return value;
            }
        }
        String block = Pattern.quote(label) + "[：:]\\s*([\\s\\S]*?)(?=\\n\\s*(?:项目名称|应用领域|实训方式|实训时长|应用技术|技能标签|实训环境|涉及课程|教学团队|项目简介)[：:]|$)";
        Matcher blockMatcher = Pattern.compile(block).matcher(reply);
        if (blockMatcher.find()) {
            String value = cleanFieldValue(blockMatcher.group(1));
            if (value != null) {
                return value;
            }
        }
        return null;
    }

    /** 清洗抽取到的字段值：剔除“未提供”与确认 / 提示话术行，剩余为空返回 null */
    private String cleanFieldValue(String value) {
        if (value == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        for (String raw : value.split("\\r?\\n")) {
            String t = raw == null ? "" : raw.trim();
            if (t.isEmpty()) {
                continue;
            }
            if (t.contains("未提供") || t.contains("确认无误") || t.contains("请回复")
                || t.contains("如需调整") || t.contains("直接告诉我") || t.contains("填写信息")) {
                continue;
            }
            if (sb.length() > 0) {
                sb.append(" ");
            }
            sb.append(t);
        }
        String v = sb.toString().trim();
        return v.isEmpty() ? null : v;
    }

    /** 从回复内的 JSON / 转义 JSON 代码块中按字段名取值；兼容 \" 转义引号，未命中返回 null */
    private String extractJsonField(String reply, String... fields) {
        if (reply == null || reply.trim().isEmpty()) {
            return null;
        }
        String normalized = reply.replace("\\\"", "\"").replace("\\n", " ").replace("\\\\", "\\");
        for (String field : fields) {
            Matcher m = Pattern.compile("\"" + Pattern.quote(field) + "\"\\s*:\\s*\"((?:[^\"\\\\]|\\\\.)*)\"").matcher(normalized);
            if (m.find()) {
                String value = m.group(1).replace("\\\"", "\"").replace("\\n", " ").trim();
                if (!value.isEmpty() && !"未提供".equals(value) && !"null".equals(value)) {
                    return value;
                }
            }
        }
        return null;
    }

    /** 应用领域：去掉“（推断）/（建议）”等后缀标注，空值返回 null */
    private String normalizeCategory(String value) {
        if (value == null) {
            return null;
        }
        String v = value.replaceAll("[（(](推断|建议|待定)[)）]", "").trim();
        return v.isEmpty() ? null : v;
    }

    /** 实训方式：归一为 PERSONAL / TEAM；无法识别返回 null */
    private String normalizeMode(String value) {
        if (value == null) {
            return null;
        }
        String v = value.trim();
        if (v.isEmpty()) {
            return null;
        }
        if (v.contains("团队") || v.contains("团体") || v.equalsIgnoreCase("TEAM")) {
            return "TEAM";
        }
        if (v.contains("个人") || v.equalsIgnoreCase("PERSONAL")) {
            return "PERSONAL";
        }
        return null;
    }

    /** 实训环境：归一为 NONE / CODE_EDITOR / DEVOPS；无法识别返回 null */
    private String normalizeEnv(String value) {
        if (value == null) {
            return null;
        }
        String v = value.trim();
        if (v.isEmpty()) {
            return null;
        }
        if (v.contains("代码编辑器") || v.contains("在线编辑") || v.equalsIgnoreCase("CODE_EDITOR")) {
            return "CODE_EDITOR";
        }
        if (v.toLowerCase().contains("devops") || v.contains("全流程") || v.contains("构建") || v.contains("部署")) {
            return "DEVOPS";
        }
        if (v.contains("无环境") || v.contains("线下") || v.equalsIgnoreCase("NONE")) {
            return "NONE";
        }
        return null;
    }

    /** 实训环境枚举转中文展示，未识别返回 null */
    private String envText(String env) {
        if (env == null) {
            return null;
        }
        switch (env) {
            case "CODE_EDITOR": return "代码编辑器";
            case "DEVOPS": return "Devops全流程";
            case "NONE": return "无环境";
            default: return env;
        }
    }

    /** 实训时长：从文本中抽取首个非负整数学时；无数字返回 null */
    private Integer extractHours(String value) {
        if (value == null) {
            return null;
        }
        Matcher m = Pattern.compile("\\d+").matcher(value);
        if (m.find()) {
            try {
                return Integer.valueOf(m.group());
            } catch (NumberFormatException ignored) {
                return null;
            }
        }
        return null;
    }

    /** 涉及课程：去掉书名号与首尾空白，空值返回 null */
    private String normalizeCourse(String value) {
        if (value == null) {
            return null;
        }
        String v = value.replaceAll("[《》<>]", "").trim();
        return v.isEmpty() ? null : v;
    }

    /** 从 JSON 中抽取数字字段（如 practiceHours: 96）；未命中返回 null */
    private String extractJsonNumber(String reply, String... fields) {
        if (reply == null || reply.trim().isEmpty()) {
            return null;
        }
        String normalized = reply.replace("\\\"", "\"");
        for (String field : fields) {
            Matcher m = Pattern.compile("\"" + Pattern.quote(field) + "\"\\s*:\\s*(\\d+)").matcher(normalized);
            if (m.find()) {
                return m.group(1);
            }
        }
        return null;
    }

    /** 取回复中首个 Markdown 标题（# ~ ####）作为兜底项目名称；未命中返回 null */
    private String extractMarkdownTitle(String reply) {
        if (reply == null || reply.trim().isEmpty()) {
            return null;
        }
        Matcher m = Pattern.compile("^#{1,4}\\s+(.+?)\\s*$", Pattern.MULTILINE).matcher(reply);
        if (m.find()) {
            String value = m.group(1).replaceAll("[*`]", "").trim();
            if (!value.isEmpty() && value.length() <= 64) {
                return value;
            }
        }
        return null;
    }

    /** 资料说明：取文档前若干句作为自动生成的文件说明 */
    private String describeFile(String source) {
        String text = source.replaceAll("\\s+", " ").trim();
        if (text.isEmpty()) {
            return null;
        }
        return text.length() > 120 ? text.substring(0, 120) : text;
    }

    /** 阶段任务拆分：按非空行拆为阶段，每行对应一条任务建议；行不足时返回空 */
    private List<PhaseFill> buildPhases(String source) {
        String[] lines = source.split("\\r?\\n");
        List<PhaseFill> phases = new ArrayList<>();
        for (String line : lines) {
            String trimmed = line == null ? "" : line.trim();
            if (trimmed.isEmpty()) {
                continue;
            }
            PhaseFill phase = new PhaseFill();
            phase.setName(trimmed.length() > 40 ? trimmed.substring(0, 40) : trimmed);
            phase.setPhaseDescription(trimmed.length() > 120 ? trimmed.substring(0, 120) : trimmed);
            TaskFill task = new TaskFill();
            task.setName(trimmed.length() > 20 ? trimmed.substring(0, 20) + " 任务" : trimmed + " 任务");
            task.setTaskDescription(trimmed);
            phase.setTask(task);
            phases.add(phase);
            if (phases.size() >= 5) {
                break;
            }
        }
        return phases;
    }

    // ==================== 文档解析（POI） ====================

    private String readDocx(MultipartFile file) throws Exception {
        StringBuilder text = new StringBuilder();
        try (XWPFDocument document = new XWPFDocument(file.getInputStream())) {
            document.getParagraphs().forEach(p -> {
                if (p.getText() != null && !p.getText().trim().isEmpty()) {
                    text.append(p.getText()).append('\n');
                }
            });
        }
        return text.toString().trim();
    }

    private String readXlsx(MultipartFile file) throws Exception {
        StringBuilder text = new StringBuilder();
        try (XSSFWorkbook workbook = new XSSFWorkbook(file.getInputStream())) {
            workbook.forEach(sheet -> sheet.forEach(row -> row.forEach(cell -> {
                if (cell != null && cell.toString() != null && !cell.toString().trim().isEmpty()) {
                    text.append(cell.toString().trim()).append('\t');
                }
            })));
        }
        return text.toString().trim();
    }

    private String readText(MultipartFile file) throws Exception {
        StringBuilder text = new StringBuilder();
        try (BufferedReader reader = new BufferedReader(
                new InputStreamReader(file.getInputStream(), StandardCharsets.UTF_8))) {
            String line;
            while ((line = reader.readLine()) != null) {
                text.append(line).append('\n');
            }
        }
        return text.toString().trim();
    }

    private String readPdf(MultipartFile file) throws Exception {
        try (PDDocument document = PDDocument.load(file.getBytes())) {
            PDFTextStripper stripper = new PDFTextStripper();
            return stripper.getText(document).trim();
        }
    }

    private String extensionOf(String fileName) {
        if (fileName == null) {
            return "";
        }
        int dot = fileName.lastIndexOf('.');
        return dot < 0 ? "" : fileName.substring(dot + 1).toLowerCase();
    }

    @Data
    public static class AssistantChatReq {
        /** 用户输入 */
        private String message;
        /** 上传文档解析出的纯文本（txt 直读；docx/pdf/xlsx 由后端 / Dify 解析后回填） */
        private String docText;
        /** 场景预留：BASIC 基础信息 / FILE 资料说明 / PHASE 阶段任务 */
        private String scene;
        /** Dify 文件库 upload_file_id（parseDoc 阶段上传后回传，聊天时通过 files 通道引用） */
        private String difyFileId;
        /** 上一轮已抽取 / 已确认的结构化建议，本轮抽不到的字段沿用，避免多轮清空 */
        private AssistantFill prevFill;
        /** 历史消息（预留，Dify 会话记忆模式下使用） */
        private List<AssistantMessage> history = Collections.emptyList();
    }

    @Data
    public static class AssistantMessage {
        private String role;
        private String content;
    }

    @Data
    public static class AssistantReply {
        /** 助手回复文本 */
        private String reply;
        /** 可回填到表单的结构化建议（标题 / 简介 / 资料说明 / 阶段任务），无建议时为 null */
        private AssistantFill fill;
    }

    @Data
    public static class AssistantFill {
        /** 建议项目名称 */
        private String projectTitle;
        /** 建议项目简介 */
        private String projectIntro;
        /** 建议应用领域 */
        private String fieldCategory;
        /** 建议实训方式：PERSONAL / TEAM */
        private String practiceMode;
        /** 建议实训时长（学时） */
        private Integer practiceHours;
        /** 建议技能标签 / 应用技术（逗号分隔） */
        private String techTags;
        /** 建议涉及课程名称 */
        private String courseSummary;
        /** 建议实训环境：NONE / CODE_EDITOR / DEVOPS */
        private String practiceEnv;
        /** 建议教学团队 */
        private String teamName;
        /** 建议文件说明（资料场景回填到当前资料） */
        private String fileDescription;
        /** 建议阶段任务（阶段场景回填到阶段树） */
        private List<PhaseFill> phases;
    }

    @Data
    public static class PhaseFill {
        /** 阶段名称 */
        private String name;
        /** 建议学时（预留） */
        private Integer studyHours;
        /** 阶段描述 / 阶段讲解 */
        private String phaseDescription;
        /** 阶段下任务建议 */
        private TaskFill task;
    }

    @Data
    public static class TaskFill {
        /** 任务名称 */
        private String name;
        /** 任务类型（预留） */
        private String taskType;
        /** 角色（预留） */
        private String role;
        /** 能力技能点（预留） */
        private String skillPoints;
        /** 任务描述 */
        private String taskDescription;
    }

    @Data
    public static class DocParseResult {
        /** 文件名 */
        private String fileName;
        /** 解析出的纯文本 */
        private String docText;
        /** Dify 文件库 upload_file_id，聊天时通过 files 通道引用 */
        private String difyFileId;
        /** 是否为不支持解析的格式（pdf 等） */
        private Boolean unsupported;
    }
}
