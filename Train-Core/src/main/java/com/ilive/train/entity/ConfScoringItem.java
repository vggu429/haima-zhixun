package com.ilive.train.entity;

import lombok.*;
import com.baomidou.mybatisplus.annotation.*;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import com.ilive.common.core.domain.BaseEntity;
import lombok.experimental.SuperBuilder;

/**
 * 评分指标表实体
 * @author zhachang
 * @since 2025/09/10
 */
@Data
@EqualsAndHashCode(callSuper = true)
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
@TableName("conf_scoring_item")
@ApiModel(value = "ConfScoringItem实体对象", description = "评分指标表")
public class ConfScoringItem extends BaseEntity {

    private static final long serialVersionUID = 1L;

    @ApiModelProperty("主键ID")
    @TableId(value = "id")
    private String id;
    @ApiModelProperty("关联infoID")
    @TableField("info_id")
    private Long infoId;
    @ApiModelProperty("指标名称")
    @TableField("name")
    private String name;
    @ApiModelProperty("指标编码")
    @TableField("indicator_code")
    private String indicatorCode;
    @ApiModelProperty("指标描述")
    @TableField("indicator_desc")
    private String indicatorDesc;
    @ApiModelProperty("权重")
    @TableField("weight")
    private String weight;
    @ApiModelProperty("父级ID（0表示顶级节点）")
    @TableField("parent_id")
    private String parentId;
    @ApiModelProperty("排序序号")
    @TableField("sort_order")
    private Integer sortOrder;
    @ApiModelProperty("数据权限编码")
    @TableField("org_code")
    private String orgCode;
    @ApiModelProperty("租户ID")
    @TableField("saas_id")
    private Long saasId;
    @ApiModelProperty("逻辑平台编码")
    @TableField("platform_code")
    private String platformCode;
    @ApiModelProperty("对应目标")
    @TableField("target_name")
    private String targetName;
    @ApiModelProperty("考察点")
    @TableField("assessment_point")
    private String assessmentPoint;
    @ApiModelProperty("评分标准")
    @TableField("scoring_criteria")
    private String scoringCriteria;

}
