package com.ilive.train.entity;

import lombok.*;
import lombok.experimental.SuperBuilder;
import com.baomidou.mybatisplus.annotation.*;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import com.ilive.common.core.domain.BaseEntity;


import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * 教学机构表实体
 * @author somnuscy
 * @since 2026/07/14
 */
@Data
@EqualsAndHashCode(callSuper = true)
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
@TableName("conf_teaching_organization")
@ApiModel(value = "ConfTeachingOrganization实体对象", description = "教学机构表")
public class ConfTeachingOrganization extends BaseEntity {

    private static final long serialVersionUID = 1L;

    /**
    * 主键ID
    */
    @ApiModelProperty("主键ID")
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;
    /**
    * 教学机构名称
    */
    @ApiModelProperty("教学机构名称")
    @TableField("teaching_organization")
    private String teachingOrganization;
    /**
    * 机构负责人
    */
    @ApiModelProperty("机构负责人")
    @TableField("organization_leader")
    private String organizationLeader;
    /**
    * 机构联系方式
    */
    @ApiModelProperty("机构联系方式")
    @TableField("organization_contact")
    private String organizationContact;
    /**
    * 机构管理学院
    */
    @ApiModelProperty("机构管理学院")
    @TableField("managing_college")
    private String managingCollege;
    /**
    * 组织编码
    */
    @ApiModelProperty("组织编码")
    @TableField("org_code")
    private String orgCode;
    /**
    * 组织名称
    */
    @ApiModelProperty("组织名称")
    @TableField("org_name")
    private String orgName;
    /**
    * SaaS租户ID
    */
    @ApiModelProperty("SaaS租户ID")
    @TableField(value = "saas_id", fill = FieldFill.INSERT)
    private Long saasId;
    /**
    * 平台编码
    */
    @ApiModelProperty("平台编码")
    @TableField(value = "platform_code", fill = FieldFill.INSERT)
    private String platformCode;
    /**
    * 机构管理学院id
    */
    @ApiModelProperty("机构管理学院id")
    @TableField("managing_college_id")
    private String managingCollegeId;
    /**
    * 排序字段
    */
    @ApiModelProperty("排序字段")
    @TableField("sort")
    private Long sort;
    /**
    * 机构简介
    */
    @ApiModelProperty("机构简介")
    @TableField("description")
    private String description;

}
