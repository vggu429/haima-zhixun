package com.ilive.train.domain.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.*;
import java.io.Serializable;

import java.math.BigDecimal;
import java.time.LocalDate;


/**
 * 教学机构表
 * @author somnuscy
 * @since 2026/07/14
 */
@Data
@ApiModel(value = "ConfTeachingOrganization数据对象", description = "教学机构表")
public class ConfTeachingOrganizationDO implements Serializable {

    private  static final long serialVersionUID = 1L;

    /**
     * 教学机构名称
     */
    @ApiModelProperty("教学机构名称")
    private String teachingOrganization;
    /**
     * 机构负责人
     */
    @ApiModelProperty("机构负责人")
    private String organizationLeader;
    /**
     * 机构联系方式
     */
    @ApiModelProperty("机构联系方式")
    private String organizationContact;
    /**
     * 机构管理学院
     */
    @ApiModelProperty("机构管理学院")
    private String managingCollege;
    /**
     * 组织编码
     */
    @ApiModelProperty("组织编码")
    private String orgCode;
    /**
     * 组织名称
     */
    @ApiModelProperty("组织名称")
    private String orgName;
    /**
     * SaaS租户ID
     */
    @ApiModelProperty("SaaS租户ID")
    private Long saasId;
    /**
     * 平台编码
     */
    @ApiModelProperty("平台编码")
    private String platformCode;
    /**
     * 机构管理学院id
     */
    @ApiModelProperty("机构管理学院id")
    private String managingCollegeId;
    /**
     * 排序字段
     */
    @ApiModelProperty("排序字段")
    private Long sort;

}
