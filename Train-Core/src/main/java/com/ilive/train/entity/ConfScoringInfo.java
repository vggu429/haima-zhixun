package com.ilive.train.entity;

import lombok.*;
import lombok.experimental.SuperBuilder;
import com.baomidou.mybatisplus.annotation.*;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import com.ilive.common.core.domain.BaseEntity;

/**
 * 评分指标基础信息表实体
 * @author zhachang
 * @since 2025/09/19
 */
@Data
@EqualsAndHashCode(callSuper = true)
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
@TableName("conf_scoring_info")
@ApiModel(value = "ConfScoringInfo实体对象", description = "评分指标基础信息表")
public class ConfScoringInfo extends BaseEntity {

    private static final long serialVersionUID = 1L;

    /**
    * 主键ID
    */
    @ApiModelProperty("主键ID")
    /**
    * 主键
    */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;
    /**
    * 学院编码
    */
    @ApiModelProperty("学院编码")
    @TableField("college_code")
    private String collegeCode;
    /**
    * 学院名称
    */
    @ApiModelProperty("学院名称")
    @TableField("college_name")
    private String collegeName;
    /**
    * 使用类型编码
    */
    @ApiModelProperty("使用类型编码")
    @TableField("use_type_code")
    private String useTypeCode;
    /**
    * 使用类型名称
    */
    @ApiModelProperty("使用类型名称")
    @TableField("use_type_name")
    private String useTypeName;
    /**
    * 指标名称
    */
    @ApiModelProperty("指标名称")
    @TableField("indicator_name")
    private String indicatorName;
    /**
    * 指标描述
    */
    @ApiModelProperty("指标描述")
    @TableField("indicator_desc")
    private String indicatorDesc;
    /**
    * 排序序号
    */
    @ApiModelProperty("排序序号")
    @TableField("sort_order")
    private Integer sortOrder;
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
    @TableField("saas_id")
    private Long saasId;
    /**
    * 逻辑平台编码
    */
    @ApiModelProperty("逻辑平台编码")
    @TableField("platform_code")
    private String platformCode;
    /**
    * 数据权限名称
    */
    @ApiModelProperty("数据权限名称")
    @TableField("org_name")
    private String orgName;

}
