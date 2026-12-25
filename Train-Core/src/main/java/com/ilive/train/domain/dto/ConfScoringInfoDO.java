package com.ilive.train.domain.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.*;
import java.io.Serializable;

/**
 * 评分指标基础信息表
 * @author zhachang
 * @since 2025/09/19
 */
@Data
@ApiModel(value = "ConfScoringInfo数据对象", description = "评分指标基础信息表")
public class ConfScoringInfoDO implements Serializable {

    private  static final long serialVersionUID = 1L;

    /**
     * 学院编码
     */
    @ApiModelProperty("学院编码")
    private String collegeCode;
    /**
     * 学院名称
     */
    @ApiModelProperty("学院名称")
    private String collegeName;
    /**
     * 使用类型编码
     */
    @ApiModelProperty("使用类型编码")
    private String useTypeCode;
    /**
     * 使用类型名称
     */
    @ApiModelProperty("使用类型名称")
    private String useTypeName;
    /**
     * 指标名称
     */
    @ApiModelProperty("指标名称")
    private String indicatorName;
    /**
     * 指标描述
     */
    @ApiModelProperty("指标描述")
    private String indicatorDesc;
    /**
     * 排序序号
     */
    @ApiModelProperty("排序序号")
    private Integer sortOrder;
    /**
     * 数据权限名称
     */
    @ApiModelProperty("数据权限名称")
    private String orgName;
    /**
     * 数据权限名称
     */
    @ApiModelProperty("数据权限code")
    private String orgCode;

}
