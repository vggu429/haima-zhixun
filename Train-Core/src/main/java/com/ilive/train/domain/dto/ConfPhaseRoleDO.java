package com.ilive.train.domain.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.*;
import java.io.Serializable;

/**
 * 阶段角色配置表
 * @author zhachang
 * @since 2025/09/15
 */
@Data
@ApiModel(value = "ConfPhaseRole数据对象", description = "阶段角色配置表")
public class ConfPhaseRoleDO implements Serializable {

    private  static final long serialVersionUID = 1L;

    @ApiModelProperty("角色名称")
    private String name;
    @ApiModelProperty("院系名称")
    private String orgName;
    @ApiModelProperty("数据权限编码")
    private String orgCode;
    @ApiModelProperty("租户ID")
    private Long saasId;
    @ApiModelProperty("逻辑平台编码")
    private String platformCode;
    @ApiModelProperty("描述")
    private String remark;
    @ApiModelProperty("形象照")
    private String image;
    @ApiModelProperty("图标")
    private String icon;

}
