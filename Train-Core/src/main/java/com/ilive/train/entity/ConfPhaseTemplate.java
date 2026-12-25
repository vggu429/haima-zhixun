package com.ilive.train.entity;

import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.ilive.common.core.domain.BaseEntity;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

import java.math.BigDecimal;

/**
 * 评分指标阶段模板实体（t_conf_phase_template）。
 *
 * <p>手册口径：新增项目步骤③的默认阶段来源于「配置管理-评分指标」，按学院与项目类型
 * （个人 PERSONAL / 团队 TEAM）配置阶段与任务。配置管理写入本表后，新建项目按类型拉取；
 * 本表无配置时由后端返回内置兜底三段式，保证演示链路可用。</p>
 *
 * @author group3
 * @since 2026/12/11
 */
@Data
@EqualsAndHashCode(callSuper = true)
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
@TableName("t_conf_phase_template")
public class ConfPhaseTemplate extends BaseEntity {

    private static final long serialVersionUID = 1L;

    @TableId("id")
    private String id;

    /** 项目类型：PERSONAL 个人 / TEAM 团队 */
    @TableField("practice_mode")
    private String practiceMode;

    /** 层级：1 阶段 / 2 任务 */
    @TableField("level")
    private Integer level;

    /** 阶段分组键：同一阶段内阶段行与任务行使用相同 group_key 关联 */
    @TableField("group_key")
    private String groupKey;

    /** 排序号 */
    @TableField("sort_order")
    private Integer sortOrder;

    /** 阶段名称 */
    @TableField("phase_name")
    private String phaseName;

    /** 建议学时（阶段） */
    @TableField("study_hours")
    private BigDecimal studyHours;

    /** 阶段描述 / 阶段讲解（阶段） */
    @TableField("phase_description")
    private String phaseDescription;

    /** 任务名称（任务） */
    @TableField("task_name")
    private String taskName;

    /** 任务类型（任务） */
    @TableField("task_type")
    private String taskType;

    /** 角色（任务） */
    @TableField("role")
    private String role;

    /** 能力技能点（任务，逗号分隔） */
    @TableField("skill_points")
    private String skillPoints;

    /** 任务描述（任务） */
    @TableField("task_description")
    private String taskDescription;

    /** 数据权限编码（学院编码，预留） */
    @TableField("org_code")
    private String orgCode;

    /** 租户ID */
    @TableField(value = "saas_id", fill = FieldFill.INSERT)
    private Long saasId;

    /** 逻辑平台编码 */
    @TableField(value = "platform_code", fill = FieldFill.INSERT)
    private String platformCode;
}
