package com.ilive.train.domain.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;

/**
 * 周成绩明细
 */
@Data
@ApiModel(value = "WeekScoreDetail", description = "周成绩明细")
public class WeekScoreDetail implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 周次
     */
    @ApiModelProperty("周次")
    private Long weekNumber;

    /**
     * 周开始时间，如：2025-09-01
     */
    @ApiModelProperty("周开始时间")
    private String weekStartDate;

    /**
     * 周结束时间，如：2025-09-07
     */
    @ApiModelProperty("周结束时间")
    private String weekEndDate;

    /**
     * 周分数
     */
    @ApiModelProperty("周分数")
    private String weekScore;

    /**
     * 周定阶
     */
    @ApiModelProperty("周定阶")
    private String weekLevel;
}
