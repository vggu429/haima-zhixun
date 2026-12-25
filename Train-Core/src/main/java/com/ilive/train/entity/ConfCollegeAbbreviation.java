package com.ilive.train.entity;

import com.baomidou.mybatisplus.annotation.*;
import com.ilive.common.core.domain.BaseEntity;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.*;
import lombok.experimental.SuperBuilder;

/**
 * 学院简称配置表实体
 *
 * @author zhachang
 * @since 2026/09/07
 */
@Data
@EqualsAndHashCode(callSuper = true)
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
@TableName("conf_college_abbreviation")
@ApiModel(value = "ConfCollegeAbbreviation实体对象", description = "学院简称配置表")
public class ConfCollegeAbbreviation extends BaseEntity {

    private static final long serialVersionUID = 1L;

    /**
     * 主键ID
     */
    @ApiModelProperty("主键ID")
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 机构编码
     */
    @ApiModelProperty("机构编码")
    @TableField("org_code")
    private String orgCode;

    /**
     * 学院简称
     */
    @ApiModelProperty("学院简称")
    @TableField("abbreviation")
    private String abbreviation;

    /**
     * 学院全称
     */
    @ApiModelProperty("学院全称")
    @TableField("college_name")
    private String collegeName;

    /**
     * 数据权限机构名称
     */
    @ApiModelProperty("数据权限机构名称")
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
