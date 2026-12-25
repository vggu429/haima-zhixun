package com.ilive.train.domain.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.*;
import java.io.Serializable;
import java.math.BigDecimal;

/**
 * 报表-学生实战成绩周明细表
 * @author somnuscy
 * @since 2026/06/15
 */
@Data
@ApiModel(value = "ReportStudentPracticeWeekScore数据对象", description = "报表-学生实战成绩周明细表")
public class ReportStudentPracticeWeekScoreDO implements Serializable {

    private  static final long serialVersionUID = 1L;

    /**
     * 关联主表ID
     */
    @ApiModelProperty("关联主表ID")
    private Long practiceScoreId;
    /**
     * 周次，如：1,2,3...
     */
    @ApiModelProperty("周次，如：1,2,3...")
    private Integer weekNumber;
    /**
     * 周分数
     */
    @ApiModelProperty("周分数")
    private BigDecimal weekScore;
    /**
     * 周定阶
     */
    @ApiModelProperty("周定阶")
    private String weekLevel;
    /**
     * 组织编码
     */
    @ApiModelProperty("组织编码")
    private String orgCode;
    /**
     * 组织名称
     */
    @ApiModelProperty("组织名称")
    private String orgName;
    /**
     * 租户ID
     */
    @ApiModelProperty("租户ID")
    private Long saasId;
    /**
     * 平台编码
     */
    @ApiModelProperty("平台编码")
    private String platformCode;

}
