package com.ilive.train.entity;

import lombok.*;
import lombok.experimental.SuperBuilder;
import com.baomidou.mybatisplus.annotation.*;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import com.ilive.common.core.domain.BaseEntity;

import java.math.BigDecimal;

/**
 * 级别配置表实体
 * @author zhachang
 * @since 2026/04/29
 */
@Data
@EqualsAndHashCode(callSuper = true)
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
@TableName("conf_phase_config")
@ApiModel(value = "ConfPhaseConfig实体对象", description = "级别配置表")
public class ConfPhaseConfig extends BaseEntity {

    private static final long serialVersionUID = 1L;

    /**
    * 主键ID
    */
    @ApiModelProperty("主键ID")
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;
    /**
    * 级别名称，如：见习、协助、独立、帮带、不合格
    */
    @ApiModelProperty("级别名称，如：见习、协助、独立、帮带、不合格")
    @TableField("level_name")
    private String levelName;
    /**
    * 最小分数，支持2位小数
    */
    @ApiModelProperty("最小分数，支持2位小数")
    @TableField("min_score")
    private BigDecimal minScore;
    /**
    * 最大分数，支持2位小数
    */
    @ApiModelProperty("最大分数，支持2位小数")
    @TableField("max_score")
    private BigDecimal maxScore;
    /**
    * 说明，描述该级别的具体要求和标准
    */
    @ApiModelProperty("说明，描述该级别的具体要求和标准")
    @TableField("description")
    private String description;
    /**
    * 排序号
    */
    @ApiModelProperty("排序号")
    @TableField("sort_order")
    private Integer sortOrder;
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
