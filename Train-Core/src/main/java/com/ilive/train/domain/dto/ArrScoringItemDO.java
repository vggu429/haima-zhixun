package com.ilive.train.domain.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.*;
import java.io.Serializable;

/**
 * 教学安排-评分指标表
 * @author zhachang
 * @since 2025/10/11
 */
@Data
@ApiModel(value = "ArrScoringItem数据对象", description = "教学安排-评分指标表")
public class ArrScoringItemDO implements Serializable {

    private  static final long serialVersionUID = 1L;

    /**
     * 关联阶段id
     */
    @ApiModelProperty("关联阶段id")
    private String arrPhaseId;
    /**
     * 匹配评分指标id
     */
    @ApiModelProperty("匹配评分指标id")
    private String confScoreItemId;
    /**
     * 关联infoID
     */
    @ApiModelProperty("关联infoID")
    private String infoId;
    /**
     * 指标名称
     */
    @ApiModelProperty("指标名称")
    private String name;
    /**
     * 指标编码
     */
    @ApiModelProperty("指标编码")
    private String indicatorCode;
    /**
     * 指标描述
     */
    @ApiModelProperty("指标描述")
    private String indicatorDesc;
    /**
     * 权重
     */
    @ApiModelProperty("权重")
    private String weight;
    /**
     * 父级ID（0表示顶级节点）
     */
    @ApiModelProperty("父级ID（0表示顶级节点）")
    private String parentId;
    /**
     * 排序序号
     */
    @ApiModelProperty("排序序号")
    private Integer sortOrder;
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
     * 对应目标
     */
    @ApiModelProperty("对应目标")
    private String targetName;
    /**
     * 考察点
     */
    @ApiModelProperty("考察点")
    private String assessmentPoint;
    /**
     * 评分标准
     */
    @ApiModelProperty("评分标准")
    private String scoringCriteria;

}
