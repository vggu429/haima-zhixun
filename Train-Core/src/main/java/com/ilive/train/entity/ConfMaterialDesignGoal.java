package com.ilive.train.entity;

import lombok.*;
import lombok.experimental.SuperBuilder;
import com.baomidou.mybatisplus.annotation.*;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import com.ilive.common.core.domain.BaseEntity;

/**
 * 项目训练目标表实体
 * @author somnuscy
 * @since 2026/09/02
 */
@Data
@EqualsAndHashCode(callSuper = true)
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
@TableName("conf_material_design_goal")
@ApiModel(value = "ConfMaterialDesignGoal实体对象", description = "项目训练目标表")
public class ConfMaterialDesignGoal extends BaseEntity {

    private static final long serialVersionUID = 1L;

    /**
    * 主键ID
    */
    @ApiModelProperty("主键ID")
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;
    /**
    * 所属项目ID
    */
    @ApiModelProperty("所属项目ID")
    @TableField("material_id")
    private Long materialId;
    /**
    * 设计ID
    */
    @ApiModelProperty("设计ID")
    @TableField("design_id")
    private Long designId;
    /**
    * 训练目标内容
    */
    @ApiModelProperty("训练目标内容")
    @TableField("goal_content")
    private String goalContent;
    /**
    * 排序字段
    */
    @ApiModelProperty("排序字段")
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
