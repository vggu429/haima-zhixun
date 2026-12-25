package com.ilive.train.entity;

import lombok.*;
import lombok.experimental.SuperBuilder;
import com.baomidou.mybatisplus.annotation.*;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import com.ilive.common.core.domain.BaseEntity;

import java.math.BigDecimal;

/**
 * 报表-学生实战成绩周明细表实体
 * @author somnuscy
 * @since 2026/06/15
 */
@Data
@EqualsAndHashCode(callSuper = true)
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
@TableName("report_student_practice_week_score")
@ApiModel(value = "ReportStudentPracticeWeekScore实体对象", description = "报表-学生实战成绩周明细表")
public class ReportStudentPracticeWeekScore extends BaseEntity {

    private static final long serialVersionUID = 1L;

    /**
    * 主键
    */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;
    /**
    * 关联主表ID
    */
    @ApiModelProperty("关联主表ID")
    @TableField("practice_score_id")
    private Long practiceScoreId;
    /**
    * 周次，如：1,2,3...
    */
    @ApiModelProperty("周次，如：1,2,3...")
    @TableField("week_number")
    private Long weekNumber;
    /**
    * 周分数
    */
    @ApiModelProperty("周分数")
    @TableField("week_score")
    private BigDecimal weekScore;
    /**
    * 周定阶
    */
    @ApiModelProperty("周定阶")
    @TableField("week_level")
    private String weekLevel;
    /**
    * 组织编码
    */
    @ApiModelProperty("组织编码")
    @TableField("org_code")
    private String orgCode;
    /**
    * 组织名称
    */
    @ApiModelProperty("组织名称")
    @TableField("org_name")
    private String orgName;
    /**
    * 租户ID
    */
    @ApiModelProperty("租户ID")
    @TableField(value = "saas_id", fill = FieldFill.INSERT)
    private Long saasId;
    /**
    * 平台编码
    */
    @ApiModelProperty("平台编码")
    @TableField(value = "platform_code", fill = FieldFill.INSERT)
    private String platformCode;

}
