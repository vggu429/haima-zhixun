package com.ilive.train.domain.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;
import java.util.List;

/**
 * 系统管理员首页概览 DTO。
 *
 * <p>管理员视角面向平台账号、角色、学院与基础配置，不做逐条项目审核；
 * 统计口径为全平台（跨租户），与院级管理者的本院项目看板区分。</p>
 *
 * @author group3
 * @since 2026/12/16
 */
@Data
@ApiModel(value = "AdminOverviewDTO", description = "系统管理员首页概览")
public class AdminOverviewDTO implements Serializable {

    private static final long serialVersionUID = 1L;

    @ApiModelProperty("用户总数（未删除）")
    private Integer userTotal;

    @ApiModelProperty("启用账号数")
    private Integer userEnabled;

    @ApiModelProperty("禁用账号数")
    private Integer userDisabled;

    @ApiModelProperty("角色数量")
    private Integer roleCount;

    @ApiModelProperty("学院数量")
    private Integer orgCount;

    @ApiModelProperty("阶段模板数量")
    private Integer templateCount;

    @ApiModelProperty("全平台项目总数（未删除、TRAIN 平台）")
    private Integer projectTotal;

    @ApiModelProperty("用户角色分布")
    private List<Item> roleDistribution;

    @ApiModelProperty("项目状态分布（全平台）")
    private List<Item> statusDistribution;

    @ApiModelProperty("项目领域分布（全平台）")
    private List<Item> categoryDistribution;

    /**
     * 通用计数项：key 为编码，name 为展示名，count 为数量。
     */
    @Data
    @ApiModel(value = "AdminOverviewItem", description = "概览计数项")
    public static class Item implements Serializable {

        private static final long serialVersionUID = 1L;

        @ApiModelProperty("编码（角色码 / 状态码 / 领域名）")
        private String key;

        @ApiModelProperty("展示名称")
        private String name;

        @ApiModelProperty("数量")
        private Integer count;

        public Item() {
        }

        public Item(String key, String name, Integer count) {
            this.key = key;
            this.name = name;
            this.count = count;
        }
    }
}
