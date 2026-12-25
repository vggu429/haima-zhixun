package com.ilive.train.entity;

import lombok.*;
import lombok.experimental.SuperBuilder;
import com.baomidou.mybatisplus.annotation.*;
import com.ilive.common.core.domain.BaseEntity;

import java.math.BigDecimal;

/**
 * 阶段信息实体（t_project_phase，扁平阶段表）
 *
 * <p>对齐现有库表列：id / project_id / phase_name / task_desc / deliverable / duration_hours /
 * phase_status / sort_order + 审计与租户列。</p>
 *
 * <p>说明：现有库表为单行单阶段的扁平结构，未承载"阶段 → 任务"两层子表及任务类型 / 角色 /
 * 技能点等列。下列两层任务相关字段标记 exist=false，仅用于 DTO 传输与前端临时交互，不参与数据库读写；
 * 任务子级待后续任务表接入后再持久化。</p>
 *
 * @author group3
 * @since 2026/12/11
 */
@Data
@EqualsAndHashCode(callSuper = true)
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
@TableName("t_project_phase")
public class ProjectPhase extends BaseEntity {

    private static final long serialVersionUID = 1L;

    @TableId("id")
    private String id;

    /** 关联项目ID（t_project_resource.id） */
    @TableField("project_id")
    private String projectId;

    /** 排序号 */
    @TableField("sort_order")
    private Integer sortOrder;

    /** 阶段名称 */
    @TableField("phase_name")
    private String phaseName;

    /** 阶段讲解 / 阶段描述（对应库表 task_desc） */
    @TableField("task_desc")
    private String taskDesc;

    /** 阶段成果物（对应库表 deliverable） */
    @TableField("deliverable")
    private String deliverable;

    /** 建议学时（对应库表 duration_hours） */
    @TableField("duration_hours")
    private Integer durationHours;

    /** 阶段状态：DONE 已完成 / DOING 进行中 / TODO 待开始 / REJECT 已驳回（旧兼容列 phase_status） */
    @TableField("phase_status")
    private String phaseStatus;

    /** 父节点ID（任务指向所属阶段；阶段行为 NULL） */
    @TableField("parent_id")
    private String parentId;

    /** 层级：1 阶段 / 2 任务 */
    @TableField("level")
    private Integer level;

    /** 建议学时（阶段，新列 study_hours；旧兼容列 duration_hours） */
    @TableField("study_hours")
    private BigDecimal studyHours;

    /** 阶段描述 / 阶段讲解（新列 phase_description；旧兼容列 task_desc） */
    @TableField("phase_description")
    private String phaseDescription;

    /** 任务描述（任务子级） */
    @TableField("task_description")
    private String taskDescription;

    /** 任务类型（任务子级） */
    @TableField("task_type")
    private String taskType;

    /** 角色（任务子级） */
    @TableField("role")
    private String role;

    /** 能力技能点（任务子级，逗号分隔） */
    @TableField("skill_points")
    private String skillPoints;

    /** 成果物模板地址（任务子级） */
    @TableField("result_template_url")
    private String resultTemplateUrl;

    /** 完成状态（新列 task_status；旧兼容列 phase_status） */
    @TableField("task_status")
    private String taskStatus;

    /** 租户ID */
    @TableField(value = "saas_id", fill = FieldFill.INSERT)
    private Long saasId;

    /** 逻辑平台编码 */
    @TableField(value = "platform_code", fill = FieldFill.INSERT)
    private String platformCode;
}
