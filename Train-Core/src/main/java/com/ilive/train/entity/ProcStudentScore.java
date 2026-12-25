package com.ilive.train.entity;

import lombok.*;
import lombok.experimental.SuperBuilder;
import com.baomidou.mybatisplus.annotation.*;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import com.ilive.common.core.domain.BaseEntity;

import java.math.BigDecimal;

/**
 * 学生阶段/维度评分信息表实体
 * @author zhachang
 * @since 2025/10/29
 */
@Data
@EqualsAndHashCode(callSuper = true)
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
@TableName("proc_student_score")
@ApiModel(value = "ProcStudentScore实体对象", description = "学生阶段/维度评分信息表")
public class ProcStudentScore extends BaseEntity {

    private static final long serialVersionUID = 1L;

    /**
    * 主键
    */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;
    /**
    * parent_id
    */
    @ApiModelProperty("parent_id")
    @TableField("parent_id")
    private Long parentId;
    /**
    * 学生信息ID
    */
    @ApiModelProperty("学生信息ID")
    @TableField("student_info_id")
    private Long studentInfoId;
    /**
    * 班级ID
    */
    @ApiModelProperty("班级ID")
    @TableField("class_info_id")
    private String classInfoId;
    /**
    * 关联phaseid
    */
    @ApiModelProperty("关联phaseid")
    @TableField("student_phase_id")
    private Long studentPhaseId;
    /**
    * 评分阶段/维度id
    */
    @ApiModelProperty("评分阶段/维度id")
    @TableField("arr_score_item_id")
    private String arrScoreItemId;
    /**
    * 评分阶段/维度名称
    */
    @ApiModelProperty("评分阶段/维度名称")
    @TableField("arr_score_item_name")
    private String arrScoreItemName;
    /**
    * 占比/总分
    */
    @ApiModelProperty("占比/总分")
    @TableField("arr_weigh")
    private String arrWeigh;
    /**
    * 分数（0-100分）
    */
    @ApiModelProperty("分数（0-100分）")
    @TableField("score")
    private BigDecimal score;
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
    @TableField(value = "saas_id", fill = FieldFill.INSERT)
    private Long saasId;
    /**
    * 逻辑平台编码
    */
    @ApiModelProperty("逻辑平台编码")
    @TableField(value = "platform_code", fill = FieldFill.INSERT)
    private String platformCode;
    /**
    * 排序序号
    */
    @ApiModelProperty("排序序号")
    @TableField("sort_order")
    private Integer sortOrder;

}
