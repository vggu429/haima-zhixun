package com.ilive.train.domain.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.*;
import java.io.Serializable;

/**
 * 项目导师能力测评表
 * @author zhachang
 * @since 2026/03/12
 */
@Data
@ApiModel(value = "ConfMaterialMentorAssessment数据对象", description = "项目导师能力测评表")
public class ConfMaterialMentorAssessmentDO implements Serializable {

    private  static final long serialVersionUID = 1L;

    /**
     * 所属项目ID
     */
    @ApiModelProperty("所属项目ID")
    private Long materialId;
    /**
     * 所属导师ID
     */
    @ApiModelProperty("所属导师ID")
    private Long mentorId;
    /**
     * 导师类型，字典：企业导师、校聘共用导师、双师型项目导师、双师型教师
     */
    @ApiModelProperty("导师类型，字典：企业导师、校聘共用导师、双师型项目导师、双师型教师")
    private String mentorType;
    /**
     * 评分，企业发起对老师的测评结果
     */
    @ApiModelProperty("评分，企业发起对老师的测评结果")
    private Integer score;
    /**
     * 测评结果，企业发起对老师的测评结果
     */
    @ApiModelProperty("测评结果，企业发起对老师的测评结果")
    private String assessmentResult;
    /**
     * 评语，企业发起对老师的测评结果
     */
    @ApiModelProperty("评语，企业发起对老师的测评结果")
    private String comment;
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
