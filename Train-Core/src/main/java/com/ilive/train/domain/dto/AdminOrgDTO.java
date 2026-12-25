package com.ilive.train.domain.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * 学院 / 租户 DTO（管理员-学院管理）
 *
 * @author group3
 * @since 2026/12/11
 */
@Data
@ApiModel(value = "AdminOrgDTO", description = "学院 / 租户")
public class AdminOrgDTO {

    @ApiModelProperty("学院编码")
    private String orgCode;

    @ApiModelProperty("学院名称")
    private String orgName;

    @ApiModelProperty("联系人")
    private String contact;

    @ApiModelProperty("成员数")
    private Integer memberCount;

    @ApiModelProperty("状态：ENABLED 启用 / DISABLED 禁用")
    private String status;
}
