package com.ilive.train.controller;

import com.ilive.common.core.domain.OutVo;
import com.ilive.train.domain.dto.ProjectFileDTO;
import com.ilive.common.core.exception.BizException;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.UUID;

/**
 * 项目资料文件上传控制器
 *
 * <p>联调环境未接入 OSS 时，文件落盘到本地目录（train.file.upload-dir），返回相对访问路径；
 * 接入 OSS 后在 OssUtils.uploadToOss 处替换为对象存储地址即可，接口契约不变。</p>
 *
 * @author group3
 * @since 2026/12/11
 */
@Slf4j
@RestController
@RequiredArgsConstructor
@Api(tags = "实验四-项目资料文件上传")
@RequestMapping("/api/file")
public class FileController {

    /** 本地上传根目录（未配置时取工作目录下 uploads） */
    @Value("${train.file.upload-dir:./uploads}")
    private String uploadDir;

    /** 访问路径前缀（与静态资源映射 / 网关路由保持一致） */
    @Value("${train.file.url-prefix:/uploads}")
    private String urlPrefix;

    private static final DateTimeFormatter DIR_FMT = DateTimeFormatter.ofPattern("yyyy/MM/dd");

    @ApiOperation("上传项目资料文件（封面 / 视频 / 附件）")
    @PostMapping("/upload")
    public OutVo<ProjectFileDTO> upload(@RequestParam("file") MultipartFile file,
                                         @RequestParam(value = "fileType", required = false) String fileType) {
        if (file == null || file.isEmpty()) {
            throw new BizException("上传文件不能为空");
        }
        String originalName = file.getOriginalFilename();
        String extension = extractExtension(originalName);
        String dateDir = LocalDate.now().format(DIR_FMT);
        String storedName = UUID.randomUUID().toString().replace("-", "")
                + (extension.isEmpty() ? "" : "." + extension);

        // 必须解析为绝对路径：MultipartFile.transferTo 会把相对路径解析到容器临时目录，
        // 那里没有按日期创建的子目录，会抛 NoSuchFileException；这里统一用流拷贝落盘到工作目录。
        File baseDir = new File(uploadDir).getAbsoluteFile();
        File targetDir = new File(baseDir, dateDir);
        if (!targetDir.exists() && !targetDir.mkdirs()) {
            throw new BizException("上传目录创建失败");
        }
        File target = new File(targetDir, storedName);
        try (InputStream in = file.getInputStream()) {
            Files.copy(in, target.toPath(), StandardCopyOption.REPLACE_EXISTING);
        } catch (IOException e) {
            log.error("文件落盘失败：{}", e.getMessage(), e);
            throw new BizException("文件上传失败，请稍后重试");
        }

        ProjectFileDTO dto = new ProjectFileDTO();
        dto.setFileName(originalName);
        dto.setFileSize(file.getSize());
        dto.setFileExtension(extension);
        dto.setFileType(resolveFileType(fileType, extension));
        dto.setFileUrl(urlPrefix + "/" + dateDir + "/" + storedName);
        return OutVo.ok(dto);
    }

    /** 取文件名后缀（不含点号，小写） */
    private String extractExtension(String fileName) {
        if (fileName == null) {
            return "";
        }
        int dot = fileName.lastIndexOf('.');
        return dot < 0 ? "" : fileName.substring(dot + 1).toLowerCase();
    }

    /** 未显式指定类型时，按后缀推断 IMAGE / VIDEO / FILE */
    private String resolveFileType(String fileType, String extension) {
        if (fileType != null && !fileType.trim().isEmpty()) {
            return fileType;
        }
        if ("png".equals(extension) || "jpg".equals(extension) || "jpeg".equals(extension)
                || "gif".equals(extension) || "webp".equals(extension)) {
            return "IMAGE";
        }
        if ("mp4".equals(extension) || "mov".equals(extension) || "avi".equals(extension)
                || "webm".equals(extension)) {
            return "VIDEO";
        }
        return "FILE";
    }
}
