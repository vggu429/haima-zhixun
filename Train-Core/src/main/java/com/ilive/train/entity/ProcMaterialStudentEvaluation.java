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
 * 学生评项目-项目学生关系与评价表实体
 * @author zhachang
 * @since 2026/05/06
 */
@Data
@EqualsAndHashCode(callSuper = true)
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
@TableName("proc_material_student_evaluation")
@ApiModel(value = "ProcMaterialStudentEvaluation实体对象", description = "学生评项目-项目学生关系与评价表")
public class ProcMaterialStudentEvaluation extends BaseEntity {

    private static final long serialVersionUID = 1L;

    /**
    * 主键ID
    */
    @ApiModelProperty("主键ID")
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;
    /**
    * 所属实战项目ID
    */
    @ApiModelProperty("所属实战项目ID")
    @TableField("material_id")
    private Long materialId;
    /**
    * 实战项目子流程ID
    */
    @ApiModelProperty("实战项目子流程ID")
    @TableField("material_process_id")
    private Long materialProcessId;
    /**
    * 学生ID
    */
    @ApiModelProperty("学生ID")
    @TableField("student_id")
    private Long studentId;
    /**
    * 学生姓名（冗余）
    */
    @ApiModelProperty("学生姓名（冗余）")
    @TableField("student_name")
    private String studentName;
    /**
    * 学号（冗余）
    */
    @ApiModelProperty("学号（冗余）")
    @TableField("student_no")
    private String studentNo;
    /**
    * 项目难度与探究性评分（1.0-5.0）
    */
    @ApiModelProperty("项目难度与探究性评分（1.0-5.0）")
    @TableField("difficulty_score")
    private BigDecimal difficultyScore;
    /**
    * 时间管理与进度安排评分（1.0-5.0）
    */
    @ApiModelProperty("时间管理与进度安排评分（1.0-5.0）")
    @TableField("time_management_score")
    private BigDecimal timeManagementScore;
    /**
    * 导师指导质量评分（1.0-5.0）
    */
    @ApiModelProperty("导师指导质量评分（1.0-5.0）")
    @TableField("mentor_guidance_score")
    private BigDecimal mentorGuidanceScore;
    /**
    * 团队协作与沟通评分（1.0-5.0）
    */
    @ApiModelProperty("团队协作与沟通评分（1.0-5.0）")
    @TableField("team_cooperation_score")
    private BigDecimal teamCooperationScore;
    /**
    * 知识应用与创新评分（1.0-5.0）
    */
    @ApiModelProperty("知识应用与创新评分（1.0-5.0）")
    @TableField("knowledge_application_score")
    private BigDecimal knowledgeApplicationScore;
    /**
    * 总体评价：项目中最有价值的经历
    */
    @ApiModelProperty("总体评价：项目中最有价值的经历")
    @TableField("valuable_experience")
    private String valuableExperience;
    /**
    * 总体评价：如果重新参与会改变的决策或行为
    */
    @ApiModelProperty("总体评价：如果重新参与会改变的决策或行为")
    @TableField("improvement_suggestion")
    private String improvementSuggestion;
    /**
    * 总体评价：对导师、团队或机构的额外建议
    */
    @ApiModelProperty("总体评价：对导师、团队或机构的额外建议")
    @TableField("additional_advice")
    private String additionalAdvice;
    /**
    * 评价状态（0:未评价，1:已评价）
    */
    @ApiModelProperty("评价状态（0:未评价，1:已评价）")
    @TableField("evaluation_status")
    private String evaluationStatus;
    /**
    * 评价时间
    */
    @ApiModelProperty("评价时间")
    @TableField("evaluation_time")
    private LocalDateTime evaluationTime;
    /**
    * 数据权限编码
    */
    @ApiModelProperty("数据权限编码")
    @TableField("org_code")
    private String orgCode;
    /**
    * 权限机构名称
    */
    @ApiModelProperty("权限机构名称")
    @TableField("org_name")
    private String orgName;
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
