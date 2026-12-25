package com.ilive.train.entity;

import lombok.*;
import lombok.experimental.SuperBuilder;
import com.baomidou.mybatisplus.annotation.*;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import com.ilive.common.core.domain.BaseEntity;

/**
 * 教学安排-评分指标表实体
 * @author zhachang
 * @since 2025/10/11
 */
@Data
@EqualsAndHashCode(callSuper = true)
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
@TableName("arr_scoring_item")
@ApiModel(value = "ArrScoringItem实体对象", description = "教学安排-评分指标表")
public class ArrScoringItem extends BaseEntity {

    private static final long serialVersionUID = 1L;

    /**
    * 主键
    */
    @TableId("id")
    private String id;
    /**
    * 关联阶段id
    */
    @ApiModelProperty("关联阶段id")
    @TableField("arr_phase_id")
    private String arrPhaseId;
    /**
    * 匹配评分指标id
    */
    @ApiModelProperty("匹配评分指标id")
    @TableField("conf_score_item_id")
    private String confScoreItemId;
    /**
    * 关联infoID
    */
    @ApiModelProperty("关联infoID")
    @TableField("info_id")
    private String infoId;
    /**
    * 指标名称
    */
    @ApiModelProperty("指标名称")
    @TableField("name")
    private String name;
    /**
    * 指标编码
    */
    @ApiModelProperty("指标编码")
    @TableField("indicator_code")
    private String indicatorCode;
    /**
    * 指标描述
    */
    @ApiModelProperty("指标描述")
    @TableField("indicator_desc")
    private String indicatorDesc;
    /**
    * 权重
    */
    @ApiModelProperty("权重")
    @TableField("weight")
    private String weight;
    /**
    * 父级ID（0表示顶级节点）
    */
    @ApiModelProperty("父级ID（0表示顶级节点）")
    @TableField("parent_id")
    private String parentId;
    /**
    * 排序序号
    */
    @ApiModelProperty("排序序号")
    @TableField("sort_order")
    private Integer sortOrder;
    /**
    * 数据权限编码
    */
    @ApiModelProperty("数据权限编码")
    @TableField("org_code")
    private String orgCode;
    /**
    * 租户ID
    */
    @ApiModelProperty("租户ID")
    @TableField("saas_id")
    private Long saasId;
    /**
    * 逻辑平台编码
    */
    @ApiModelProperty("逻辑平台编码")
    @TableField("platform_code")
    private String platformCode;
    /**
    * 对应目标
    */
    @ApiModelProperty("对应目标")
    @TableField("target_name")
    private String targetName;
    /**
    * 考察点
    */
    @ApiModelProperty("考察点")
    @TableField("assessment_point")
    private String assessmentPoint;
    /**
    * 评分标准
    */
    @ApiModelProperty("评分标准")
    @TableField("scoring_criteria")
    private String scoringCriteria;

}
