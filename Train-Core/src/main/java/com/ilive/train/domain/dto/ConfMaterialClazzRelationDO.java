package com.ilive.train.domain.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.*;
import java.io.Serializable;

/**
 * 项目教学班关系表
 * @author somnuscy
 * @since 2026/09/24
 */
@Data
@ApiModel(value = "ConfMaterialClazzRelation数据对象", description = "项目教学班关系表")
public class ConfMaterialClazzRelationDO implements Serializable {

    private  static final long serialVersionUID = 1L;

    /**
     * 项目素材ID（关联conf_project_material.id）
     */
    @ApiModelProperty("项目素材ID（关联conf_project_material.id）")
    private Long materialId;
    /**
     * 教学班ID
     */
    @ApiModelProperty("教学班ID")
    private Long clazzId;
    /**
     * 教学班名称
     */
    @ApiModelProperty("教学班名称")
    private String clazzName;
    /**
     * 教学班编号
     */
    @ApiModelProperty("教学班编号")
    private String clazzCode;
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
