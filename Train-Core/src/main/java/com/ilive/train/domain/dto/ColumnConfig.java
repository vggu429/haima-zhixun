package com.ilive.train.domain.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;
import java.util.List;

/**
 * 表格列配置
 */
@Data
@ApiModel(value = "ColumnConfig", description = "表格列配置")
public class ColumnConfig implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 列的key,对应dataSource中的字段名
     */
    @ApiModelProperty("列的key")
    private String key;

    /**
     * 列标题
     */
    @ApiModelProperty("列标题")
    private String title;

    /**
     * 副标题(用于显示日期范围等)
     */
    @ApiModelProperty("副标题")
    private String subTitle;

    /**
     * 列宽度
     */
    @ApiModelProperty("列宽度")
    private Integer width;

    /**
     * 是否固定列: left/right
     */
    @ApiModelProperty("是否固定列")
    private String fixed;

    /**
     * 对齐方式: left/center/right
     */
    @ApiModelProperty("对齐方式")
    private String align;

    /**
     * 列类型: text/score/custom
     */
    @ApiModelProperty("列类型")
    private String type;

    /**
     * 子列配置（用于树形表头）
     */
    @ApiModelProperty("子列配置")
    private List<ColumnConfig> children;
}
