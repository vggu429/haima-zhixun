package com.ilive.train.domain.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

/**
 * 周信息DTO（用于接收basic服务的校历周数据）
 * @author somnuscy
 * @since 2026/06/16
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@ApiModel(value = "WeekInfo", description = "周信息")
public class WeekInfo {

    /**
     * 周序号（从1开始）
     */
    @ApiModelProperty("周序号")
    private Long weekNumber;

    /**
     * 周开始日期（周一）
     */
    @ApiModelProperty("周开始日期")
    private LocalDate startDate;

    /**
     * 周结束日期（周日）
     */
    @ApiModelProperty("周结束日期")
    private LocalDate endDate;

    /**
     * 周显示名称（如：第1周）
     */
    @ApiModelProperty("周显示名称")
    private String weekName;

    public WeekInfo(Long weekNumber, LocalDate startDate, LocalDate endDate) {
        this.weekNumber = weekNumber;
        this.startDate = startDate;
        this.endDate = endDate;
        this.weekName = "第" + weekNumber + "周";
    }
}
