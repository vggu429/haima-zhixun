package com.ilive.train.domain.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.*;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 学生评项目-项目学生关系与评价表
 * @author zhachang
 * @since 2026/05/06
 */
@Data
@ApiModel(value = "ProcMaterialStudentEvaluation数据对象", description = "学生评项目-项目学生关系与评价表")
public class ProcMaterialStudentEvaluationDO implements Serializable {

    private  static final long serialVersionUID = 1L;

    /**
     * 所属实战项目ID
     */
    @ApiModelProperty("所属实战项目ID")
    private Long materialId;
    /**
     * 实战项目子流程ID
     */
    @ApiModelProperty("实战项目子流程ID")
    private Long materialProcessId;
    /**
     * 学生ID
     */
    @ApiModelProperty("学生ID")
    private Long studentId;
    /**
     * 学生姓名（冗余）
     */
    @ApiModelProperty("学生姓名（冗余）")
    private String studentName;
    /**
     * 学号（冗余）
     */
    @ApiModelProperty("学号（冗余）")
    private String studentNo;
    /**
     * 项目难度与探究性评分（1.0-5.0）
     */
    @ApiModelProperty("项目难度与探究性评分（1.0-5.0）")
    private BigDecimal difficultyScore;
    /**
     * 时间管理与进度安排评分（1.0-5.0）
     */
    @ApiModelProperty("时间管理与进度安排评分（1.0-5.0）")
    private BigDecimal timeManagementScore;
    /**
     * 导师指导质量评分（1.0-5.0）
     */
    @ApiModelProperty("导师指导质量评分（1.0-5.0）")
    private BigDecimal mentorGuidanceScore;
    /**
     * 团队协作与沟通评分（1.0-5.0）
     */
    @ApiModelProperty("团队协作与沟通评分（1.0-5.0）")
    private BigDecimal teamCooperationScore;
    /**
     * 知识应用与创新评分（1.0-5.0）
     */
    @ApiModelProperty("知识应用与创新评分（1.0-5.0）")
    private BigDecimal knowledgeApplicationScore;
    /**
     * 总体评价：项目中最有价值的经历
     */
    @ApiModelProperty("总体评价：项目中最有价值的经历")
    private String valuableExperience;
    /**
     * 总体评价：如果重新参与会改变的决策或行为
     */
    @ApiModelProperty("总体评价：如果重新参与会改变的决策或行为")
    private String improvementSuggestion;
    /**
     * 总体评价：对导师、团队或机构的额外建议
     */
    @ApiModelProperty("总体评价：对导师、团队或机构的额外建议")
    private String additionalAdvice;
    /**
     * 评价状态（0:未评价，1:已评价）
     */
    @ApiModelProperty("评价状态（0:未评价，1:已评价）")
    private String evaluationStatus;
    /**
     * 评价时间
     */
    @ApiModelProperty("评价时间")
    private LocalDateTime evaluationTime;
    /**
     * 数据权限编码
     */
    @ApiModelProperty("数据权限编码")
    private String orgCode;
    /**
     * 权限机构名称
     */
    @ApiModelProperty("权限机构名称")
    private String orgName;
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
