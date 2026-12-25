package com.ilive.train.domain.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.*;
import java.io.Serializable;

/**
 * 评分指标表
 * @author zhachang
 * @since 2025/09/10
 */
@Data
@ApiModel(value = "ConfScoringItem数据对象", description = "评分指标表")
public class ConfScoringItemDO implements Serializable {

    private  static final long serialVersionUID = 1L;

    @ApiModelProperty("关联infoID")
    private Long infoId;
    @ApiModelProperty("指标名称")
    private String name;
    @ApiModelProperty("指标编码")
    private String indicatorCode;
    @ApiModelProperty("指标描述")
    private String indicatorDesc;
    @ApiModelProperty("权重")
    private String weight;
    @ApiModelProperty("父级ID（0表示顶级节点）")
    private String parentId;
    @ApiModelProperty("排序序号")
    private Integer sortOrder;
    @ApiModelProperty("数据权限编码")
    private String orgCode;
    @ApiModelProperty("租户ID")
    private Long saasId;
    @ApiModelProperty("逻辑平台编码")
    private String platformCode;
    @ApiModelProperty("对应目标")
    private String targetName;
    @ApiModelProperty("考察点")
    private String assessmentPoint;
    @ApiModelProperty("评分标准")
    private String scoringCriteria;

}
