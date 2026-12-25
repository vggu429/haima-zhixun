package com.ilive.train.domain.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * 账号密码登录请求
 *
 * @author group3
 * @since 2026/12/14
 */
@Data
@ApiModel(value = "LoginReq", description = "账号密码登录请求")
public class LoginReq {

    @ApiModelProperty("登录账号 / 工号")
    private String username;

    @ApiModelProperty("密码")
    private String password;
}
