package com.ilive.train.domain.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

/**
 * 校历周详细信息DTO（用于接收basic服务的校历周数据）
 * @author somnuscy
 * @since 2026/06/16
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = true)
@ApiModel(value = "EduCalendarWeekDetailDTO", description = "校历周详细信息")
public class EduCalendarWeekDetailDTO extends WeekInfo {

    @ApiModelProperty("学年")
    private String schoolYear;

    @ApiModelProperty("学期")
    private String schoolTerm;

}
