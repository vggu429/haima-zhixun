package com.ilive.train.domain.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * 系统用户 DTO（管理员-用户管理）
 *
 * @author group3
 * @since 2026/12/11
 */
@Data
@ApiModel(value = "AdminUserDTO", description = "系统用户")
public class AdminUserDTO {

    @ApiModelProperty("用户ID")
    private String id;

    @ApiModelProperty("工号（登录名）")
    private String username;

    @ApiModelProperty("姓名")
    private String name;

    @ApiModelProperty("所属学院编码")
    private String orgCode;

    @ApiModelProperty("所属学院名称")
    private String orgName;

    @ApiModelProperty("角色码")
    private String roleCode;

    @ApiModelProperty("角色名称")
    private String roleName;

    @ApiModelProperty("状态：ENABLED 启用 / DISABLED 禁用")
    private String status;

    @ApiModelProperty("创建时间")
    private String createdAt;
}
