package com.ilive.train.entity;

import lombok.*;
import lombok.experimental.SuperBuilder;
import com.baomidou.mybatisplus.annotation.*;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import com.ilive.common.core.domain.BaseEntity;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 定阶任务操作记录表实体
 * @author somnuscy
 * @since 2026/09/21
 */
@Data
@EqualsAndHashCode(callSuper = true)
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
@TableName("proc_material_task_submit_log")
@ApiModel(value = "ProcMaterialTaskSubmitLog实体对象", description = "定阶任务操作记录表")
public class ProcMaterialTaskSubmitLog extends BaseEntity {

    private static final long serialVersionUID = 1L;

    /**
    * 主键ID
    */
    @ApiModelProperty("主键ID")
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;
    /**
    * 定阶任务学生关系ID（关联 proc_material_task_student_relation.id）
    */
    @ApiModelProperty("定阶任务学生关系ID（关联 proc_material_task_student_relation.id）")
    @TableField("task_student_relation_id")
    private Long taskStudentRelationId;
    /**
    * 定阶任务ID
    */
    @ApiModelProperty("定阶任务ID")
    @TableField("task_id")
    private Long taskId;
    /**
    * 所属项目ID
    */
    @ApiModelProperty("所属项目ID")
    @TableField("material_id")
    private Long materialId;
    /**
    * 学生ID
    */
    @ApiModelProperty("学生ID")
    @TableField("student_id")
    private Long studentId;
    /**
    * 学生姓名
    */
    @ApiModelProperty("学生姓名")
    @TableField("student_name")
    private String studentName;
    /**
    * 操作类型（提交/打回/定阶）
    */
    @ApiModelProperty("操作类型（提交/退回/定阶）")
    @TableField("action_type")
    private String actionType;
    /**
    * 第几次提交（仅提交时记录，从1递增）
    */
    @ApiModelProperty("第几次提交（仅提交时记录，从1递增）")
    @TableField("submit_round")
    private Integer submitRound;
    /**
    * 成绩（仅定阶时记录）
    */
    @ApiModelProperty("成绩（仅定阶时记录）")
    @TableField("score")
    private BigDecimal score;
    /**
    * 定阶阶段ID（仅定阶时记录）
    */
    @ApiModelProperty("定阶阶段ID（仅定阶时记录）")
    @TableField("phase_id")
    private Long phaseId;
    /**
    * 定阶阶段名称（仅定阶时记录）
    */
    @ApiModelProperty("定阶阶段名称（仅定阶时记录）")
    @TableField("phase_name")
    private String phaseName;
    /**
    * 操作内容（提交时：任务成果；打回时：打回原因；定阶时：定阶评语）
    */
    @ApiModelProperty("操作内容（提交时：任务成果；打回时：打回原因；定阶时：定阶评语）")
    @TableField("content")
    private String content;
    /**
    * 操作导师ID（打回/定阶时记录）
    */
    @ApiModelProperty("操作导师ID（打回/定阶时记录）")
    @TableField("mentor_id")
    private Long mentorId;
    /**
    * 操作导师姓名（打回/定阶时记录）
    */
    @ApiModelProperty("操作导师姓名（打回/定阶时记录）")
    @TableField("mentor_name")
    private String mentorName;
    /**
    * 操作时间
    */
    @ApiModelProperty("操作时间")
    @TableField("operation_time")
    private LocalDateTime operationTime;
    /**
    * 备注
    */
    @ApiModelProperty("备注")
    @TableField("remark")
    private String remark;
    /**
    * 数据权限编码
    */
    @ApiModelProperty("数据权限编码")
    @TableField("org_code")
    private String orgCode;
    /**
    * 租户ID
    */
    @ApiModelProperty("租户ID")
    @TableField(value = "saas_id", fill = FieldFill.INSERT)
    private Long saasId;
    /**
    * 逻辑平台编码
    */
    @ApiModelProperty("逻辑平台编码")
    @TableField(value = "platform_code", fill = FieldFill.INSERT)
    private String platformCode;

}
