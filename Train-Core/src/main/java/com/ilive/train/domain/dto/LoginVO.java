package com.ilive.train.domain.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

/**
 * 登录成功返回：令牌 + 角色 + 用户资料。
 *
 * @author group3
 * @since 2026/12/14
 */
@Data
@ApiModel(value = "LoginVO", description = "登录成功返回")
public class LoginVO {

    @ApiModelProperty("访问令牌")
    private String token;

    @ApiModelProperty("当前角色码：ADMIN / MANAGER / BUILDER")
    private String role;

    @ApiModelProperty("角色码列表（多角色候选）")
    private List<String> roles;

    @ApiModelProperty("用户姓名")
    private String userName;

    @ApiModelProperty("用户数字ID（本地演示账号固定分配，用于创建人过滤）")
    private Long userId;

    @ApiModelProperty("所属学院编码")
    private String orgCode;
}
