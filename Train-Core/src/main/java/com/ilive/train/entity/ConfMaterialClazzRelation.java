package com.ilive.train.entity;

import lombok.*;
import lombok.experimental.SuperBuilder;
import com.baomidou.mybatisplus.annotation.*;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import com.ilive.common.core.domain.BaseEntity;

/**
 * 项目教学班关系表实体
 * @author zhachang
 * @since 2026/09/24
 */
@Data
@EqualsAndHashCode(callSuper = true)
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
@TableName("conf_material_clazz_relation")
@ApiModel(value = "ConfMaterialClazzRelation实体对象", description = "项目教学班关系表")
public class ConfMaterialClazzRelation extends BaseEntity {

    private static final long serialVersionUID = 1L;

    /**
    * 主键ID
    */
    @ApiModelProperty("主键ID")
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;
    /**
    * 项目素材ID
    */
    @ApiModelProperty("项目素材ID")
    @TableField("material_id")
    private Long materialId;
    /**
    * 教学班ID
    */
    @ApiModelProperty("教学班ID")
    @TableField("clazz_id")
    private Long clazzId;
    /**
    * 教学班名称
    */
    @ApiModelProperty("教学班名称")
    @TableField("clazz_name")
    private String clazzName;
    /**
    * 教学班编号
    */
    @ApiModelProperty("教学班编号")
    @TableField("clazz_code")
    private String clazzCode;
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
