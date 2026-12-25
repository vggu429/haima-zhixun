package com.ilive.train.entity;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.time.ZonedDateTime;

/**
 * @Author: hao
 * @CreateTime: 2025-02-21
 * @Description:
 * @Version: 1.0
 */
@Data
public class DictItem {
    private Long id;

    /**
     * 字典id
     */
    @ApiModelProperty(value = "字典id")
    private Long dictId;

    /**
     * 数值
     */
    @ApiModelProperty(value = "数值")
    private String value;

    /**
     * 标签名
     */
    @ApiModelProperty(value = "标签名")
    private String label;

    /**
     * 类型
     */
    @ApiModelProperty(value = "类型")
    private String type;


    @ApiModelProperty(value = "子类型")
    private String childType;

    /**
     * 描述
     */
    @ApiModelProperty(value = "描述")
    private String description;

    /**
     * 排序
     */
    @ApiModelProperty(value = "排序")
    private Integer seq;


    private Integer status =1;

    /**
     * 备注
     */
    @ApiModelProperty(value = "备注")
    private String remark;

    /**
     * 逻辑删除标记 (0 正常 1 删除)
     */
    @ApiModelProperty(value = "逻辑删除标记 (0 正常 1 删除)")
    private Integer delFlag;

    /**
     * 创建人
     */
    @ApiModelProperty(value = "创建人")
    private String createdBy;

    /**
     * 创建时间
     */
    @ApiModelProperty(value = "创建时间")
    private ZonedDateTime createdDate;

    /**
     * 最后一次修改人
     */
    @ApiModelProperty(value = "最后一次修改人")
    private String lastModifiedMy;

    /**
     * 最后一次修改时间
     */
    @ApiModelProperty(value = "最后一次修改时间")
    private ZonedDateTime lastModifiedDate;


    private String platformCode;
}
