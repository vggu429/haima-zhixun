package com.ilive.train.controller;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.ilive.common.core.domain.OutVo;
import com.ilive.train.domain.dto.PhaseTemplateDTO;
import com.ilive.train.entity.ConfPhaseTemplate;
import com.ilive.train.mapper.ConfPhaseTemplateMapper;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * 评分指标 / 阶段模板控制器。
 *
 * <p>对应手册「新增阶段：默认阶段数据来源为配置管理-评分指标，按学院下配置的团队或个人项目展示」。
 * 优先读取配置表 t_conf_phase_template；无配置或表未就绪时返回内置兜底三段式。</p>
 *
 * @author group3
 * @since 2026/12/11
 */
@Slf4j
@RestController
@RequiredArgsConstructor
@Api(tags = "实验三-评分指标阶段模板")
@RequestMapping("/api/scoring")
public class ScoringController {

    private final ConfPhaseTemplateMapper phaseTemplateMapper;

    @ApiOperation("按项目类型获取默认阶段模板（个人 / 团队）")
    @GetMapping("/phaseTemplates")
    public OutVo<List<PhaseTemplateDTO>> phaseTemplates(@RequestParam(required = false) String practiceMode) {
        String mode = "TEAM".equalsIgnoreCase(practiceMode) ? "TEAM" : "PERSONAL";
        List<PhaseTemplateDTO> templates;
        try {
            templates = loadFromConfig(mode);
        } catch (Exception e) {
            log.warn("读取评分指标阶段模板失败，走内置兜底：{}", e.getMessage());
            templates = Collections.emptyList();
        }
        if (CollUtil.isEmpty(templates)) {
            templates = fallbackTemplates(mode);
        }
        return OutVo.ok(templates);
    }

    /** 从配置表读取并按分组聚合为阶段 + 任务结构 */
    private List<PhaseTemplateDTO> loadFromConfig(String mode) {
        LambdaQueryWrapper<ConfPhaseTemplate> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(ConfPhaseTemplate::getPracticeMode, mode)
                .eq(ConfPhaseTemplate::getDelFlag, "0")
                .orderByAsc(ConfPhaseTemplate::getSortOrder);
        List<ConfPhaseTemplate> rows = phaseTemplateMapper.selectList(wrapper);
        if (CollUtil.isEmpty(rows)) {
            return Collections.emptyList();
        }

        Map<String, PhaseTemplateDTO> phaseMap = new LinkedHashMap<>();
        Map<String, ConfPhaseTemplate> taskMap = new LinkedHashMap<>();
        for (ConfPhaseTemplate row : rows) {
            String key = row.getGroupKey() == null ? row.getId() : row.getGroupKey();
            if (row.getLevel() != null && row.getLevel() == 2) {
                taskMap.put(key, row);
                continue;
            }
            PhaseTemplateDTO dto = new PhaseTemplateDTO();
            dto.setName(row.getPhaseName());
            dto.setStudyHours(row.getStudyHours() == null ? null : row.getStudyHours().intValue());
            dto.setPhaseDescription(row.getPhaseDescription());
            phaseMap.put(key, dto);
        }
        for (Map.Entry<String, ConfPhaseTemplate> entry : taskMap.entrySet()) {
            ConfPhaseTemplate task = entry.getValue();
            PhaseTemplateDTO dto = phaseMap.get(entry.getKey());
            if (dto == null) {
                continue;
            }
            PhaseTemplateDTO.TaskTemplate tpl = new PhaseTemplateDTO.TaskTemplate();
            tpl.setName(task.getTaskName());
            tpl.setTaskType(task.getTaskType());
            tpl.setRole(task.getRole());
            tpl.setSkillPoints(task.getSkillPoints());
            tpl.setTaskDescription(task.getTaskDescription());
            dto.setTask(tpl);
        }
        return new ArrayList<>(phaseMap.values());
    }

    /** 内置兜底三段式：配置表未就绪时与前端兜底模板口径一致 */
    private List<PhaseTemplateDTO> fallbackTemplates(String mode) {
        List<PhaseTemplateDTO> list = new ArrayList<>();
        if ("TEAM".equals(mode)) {
            list.add(teamPhase("需求与任务分工", 2, "拆解项目需求，明确成员角色与分工。",
                    "拆解需求并明确成员分工", "文档", "组长", "需求分析,团队协作", "输出任务分工表与角色职责。"));
            list.add(teamPhase("设计与协作开发", 6, "按分工完成方案设计与协作开发。",
                    "按分工完成设计与开发", "实操", "开发", "系统设计,编码实现", "协同完成模块设计与功能实现。"));
            list.add(teamPhase("测试与项目交付", 3, "联调测试，汇总成果并完成交付。",
                    "联调测试并整理交付成果", "实操", "测试", "测试验收,文档撰写", "提交测试报告与交付成果包。"));
        } else {
            list.add(teamPhase("选题与需求分析", 2, "确定项目选题，调研背景与目标，梳理需求要点。",
                    "完成选题与需求调研", "调研", "个人", "需求分析,文档撰写", "提交选题说明与需求清单。"));
            list.add(teamPhase("设计与实现", 6, "完成方案设计并落地编码实现。",
                    "完成方案设计与编码实现", "实操", "个人", "系统设计,编码实现", "按设计方案完成核心功能开发。"));
            list.add(teamPhase("测试与验收", 3, "验证功能可用性，整理成果与文档。",
                    "完成测试验证与成果整理", "实操", "个人", "测试验收,文档撰写", "提交测试结果与项目成果材料。"));
        }
        return list;
    }

    private PhaseTemplateDTO teamPhase(String phaseName, int hours, String phaseDesc,
                                       String taskName, String taskType, String role,
                                       String skillPoints, String taskDesc) {
        PhaseTemplateDTO dto = new PhaseTemplateDTO();
        dto.setName(phaseName);
        dto.setStudyHours(hours);
        dto.setPhaseDescription(phaseDesc);
        PhaseTemplateDTO.TaskTemplate task = new PhaseTemplateDTO.TaskTemplate();
        task.setName(taskName);
        task.setTaskType(taskType);
        task.setRole(role);
        task.setSkillPoints(skillPoints);
        task.setTaskDescription(taskDesc);
        dto.setTask(task);
        return dto;
    }
}
