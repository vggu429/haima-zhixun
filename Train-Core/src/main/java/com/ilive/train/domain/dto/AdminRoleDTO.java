package com.ilive.train.domain.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

/**
 * 角色 DTO（管理员-角色管理）
 *
 * @author group3
 * @since 2026/12/11
 */
@Data
@ApiModel(value = "AdminRoleDTO", description = "角色")
public class AdminRoleDTO {

    @ApiModelProperty("角色码")
    private String roleCode;

    @ApiModelProperty("角色名称")
    private String roleName;

    @ApiModelProperty("职责描述")
    private String description;

    @ApiModelProperty("关联菜单路径")
    private List<String> menus;

    @ApiModelProperty("是否内置角色（内置不可删除）")
    private Boolean builtin;
}
