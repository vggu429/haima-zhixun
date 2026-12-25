package com.ilive.train.domain.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.*;
import java.io.Serializable;
import java.math.BigDecimal;

/**
 * 导师教学质量评价主表(教评系统对接)
 * @author somnuscy
 * @since 2026/07/06
 */
@Data
@ApiModel(value = "ConfMaterialMentorEvaluation数据对象", description = "导师教学质量评价主表(教评系统对接)")
public class ConfMaterialMentorEvaluationDO implements Serializable {

    private  static final long serialVersionUID = 1L;

    /**
     * 项目素材ID
     */
    @ApiModelProperty("项目素材ID")
    private Long materialId;
    /**
     * 导师ID
     */
    @ApiModelProperty("导师ID")
    private Long mentorId;
    /**
     * 导师工号
     */
    @ApiModelProperty("导师工号")
    private String mentorWorknum;
    /**
     * 导师姓名
     */
    @ApiModelProperty("导师姓名")
    private String mentorName;
    /**
     * 导师类型：校内导师、企业导师
     */
    @ApiModelProperty("导师类型：校内导师、企业导师")
    private String mentorType;
    /**
     * 督导ID
     */
    @ApiModelProperty("督导ID")
    private Long supervisorId;
    /**
     * 督导工号
     */
    @ApiModelProperty("督导工号")
    private String supervisorWorknum;
    /**
     * 督导姓名
     */
    @ApiModelProperty("督导姓名")
    private String supervisorName;
    /**
     * 督导账号
     */
    @ApiModelProperty("督导账号")
    private String supervisorAccount;
    /**
     * 总分
     */
    @ApiModelProperty("总分")
    private BigDecimal totalScore;
    /**
     * 总体评价与建议
     */
    @ApiModelProperty("总体评价与建议")
    private String overallComment;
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
    /**
     * 课程id
     */
    @ApiModelProperty("课程id")
    private Long courseId;
    /**
     * 课程code
     */
    @ApiModelProperty("课程code")
    private String courseCode;
    /**
     * 课程名字
     */
    @ApiModelProperty("课程名字")
    private String courseName;
    /**
     * 学期
     */
    @ApiModelProperty("学期")
    private String semesterName;
    /**
     * 学年
     */
    @ApiModelProperty("学年")
    private String semesterYear;

}
