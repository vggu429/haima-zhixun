package com.ilive.train.domain.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.*;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 定阶任务操作记录表
 * @author somnuscy
 * @since 2026/09/21
 */
@Data
@ApiModel(value = "ProcMaterialTaskSubmitLog数据对象", description = "定阶任务操作记录表")
public class ProcMaterialTaskSubmitLogDO implements Serializable {

    private  static final long serialVersionUID = 1L;

    /**
     * 定阶任务学生关系ID（关联 proc_material_task_student_relation.id）
     */
    @ApiModelProperty("定阶任务学生关系ID（关联 proc_material_task_student_relation.id）")
    private Long taskStudentRelationId;
    /**
     * 定阶任务ID
     */
    @ApiModelProperty("定阶任务ID")
    private Long taskId;
    /**
     * 所属项目ID
     */
    @ApiModelProperty("所属项目ID")
    private Long materialId;
    /**
     * 学生ID
     */
    @ApiModelProperty("学生ID")
    private Long studentId;
    /**
     * 学生姓名
     */
    @ApiModelProperty("学生姓名")
    private String studentName;
    /**
     * 操作类型（提交/打回/定阶）
     */
    @ApiModelProperty("操作类型（提交/打回/定阶）")
    private String actionType;
    /**
     * 第几次提交（仅提交时记录，从1递增）
     */
    @ApiModelProperty("第几次提交（仅提交时记录，从1递增）")
    private Integer submitRound;
    /**
     * 成绩（仅定阶时记录）
     */
    @ApiModelProperty("成绩（仅定阶时记录）")
    private BigDecimal score;
    /**
     * 定阶阶段ID（仅定阶时记录）
     */
    @ApiModelProperty("定阶阶段ID（仅定阶时记录）")
    private Long phaseId;
    /**
     * 定阶阶段名称（仅定阶时记录）
     */
    @ApiModelProperty("定阶阶段名称（仅定阶时记录）")
    private String phaseName;
    /**
     * 操作内容（提交时：任务成果；打回时：打回原因；定阶时：定阶评语）
     */
    @ApiModelProperty("操作内容（提交时：任务成果；打回时：打回原因；定阶时：定阶评语）")
    private String content;
    /**
     * 操作导师ID（打回/定阶时记录）
     */
    @ApiModelProperty("操作导师ID（打回/定阶时记录）")
    private Long mentorId;
    /**
     * 操作导师姓名（打回/定阶时记录）
     */
    @ApiModelProperty("操作导师姓名（打回/定阶时记录）")
    private String mentorName;
    /**
     * 操作时间
     */
    @ApiModelProperty("操作时间")
    private LocalDateTime operationTime;
    /**
     * 备注
     */
    @ApiModelProperty("备注")
    private String remark;
    /**
     * 数据权限编码
     */
    @ApiModelProperty("数据权限编码")
    private String orgCode;
    /**
     * 租户ID
     */
    @ApiModelProperty("租户ID")
    private Long saasId;
    /**
     * 逻辑平台编码
     */
    @ApiModelProperty("逻辑平台编码")
    private String platformCode;

}
