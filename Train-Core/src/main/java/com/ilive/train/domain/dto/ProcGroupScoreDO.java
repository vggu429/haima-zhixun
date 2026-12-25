package com.ilive.train.domain.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.*;
import java.io.Serializable;
import java.math.BigDecimal;

/**
 * 分组维度评分信息表
 * @author zhachang
 * @since 2025/10/29
 */
@Data
@ApiModel(value = "ProcGroupScore数据对象", description = "分组维度评分信息表")
public class ProcGroupScoreDO implements Serializable {

    private  static final long serialVersionUID = 1L;

    /**
     * parent_id
     */
    @ApiModelProperty("parent_id")
    private Long parentId;
    /**
     * 分组ID
     */
    @ApiModelProperty("分组ID")
    private Long groupInfoId;
    /**
     * 关联phaseid
     */
    @ApiModelProperty("关联phaseid")
    private Long groupPhaseId;
    /**
     * 班级ID
     */
    @ApiModelProperty("班级ID")
    private Long classInfoId;
    /**
     * 评分阶段/维度id
     */
    @ApiModelProperty("评分阶段/维度id")
    private String arrScoreItemId;
    /**
     * 评分阶段/维度名称
     */
    @ApiModelProperty("评分阶段/维度名称")
    private String arrScoreItemName;
    /**
     * 占比/总分
     */
    @ApiModelProperty("占比/总分")
    private String arrWeigh;
    /**
     * 分数（0-100分）
     */
    @ApiModelProperty("分数（0-100分）")
    private BigDecimal score;
    /**
     * 数据权限编码
     */
    @ApiModelProperty("数据权限编码")
    private String orgCode;
    /**
     * 租户ID
     */
    @ApiModelProperty("租户ID")
    private Long saasId;
    /**
     * 逻辑平台编码
     */
    @ApiModelProperty("逻辑平台编码")
    private String platformCode;
    /**
     * 排序序号
     */
    @ApiModelProperty("排序序号")
    private Integer sortOrder;

}
