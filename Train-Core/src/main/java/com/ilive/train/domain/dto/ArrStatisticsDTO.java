package com.ilive.train.domain.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * 项目广场统计类
 * 用于统计和管理项目广场的各项数据指标
 */
@Data
@ApiModel(value = "ArrStatisticsDTO", description = "教学安排统计类")
public class ArrStatisticsDTO {
    /**
     * 实训项目数量
     */
    @ApiModelProperty("实训项目数量")
    private Integer projectCnt = 0;

    /**
     *
     */
    @ApiModelProperty("项目类型数量")
    private Integer projectTypeCnt = 0;

    /**
     * 实训教师数量
     */
    @ApiModelProperty("实训教师数量")
    private Integer teacherCnt = 0;

    /**
     * 实训班级数量
     */
    @ApiModelProperty("实训班级数量")
    private Integer clazzCnt = 0;

    /**
     * 进行中数量
     */
    @ApiModelProperty("进行中数量")
    private Integer runningCnt = 0 ;

    /**
     * 已归档数量
     */
    @ApiModelProperty("已归档数量")
    private Integer applicationFieldsCnt = 0 ;

}
