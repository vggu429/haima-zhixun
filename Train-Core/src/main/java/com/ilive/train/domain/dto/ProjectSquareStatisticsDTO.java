package com.ilive.train.domain.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
/**
 * 项目广场统计类
 * 用于统计和管理项目广场的各项数据指标
 */
@Data
@ApiModel(value = "ProjectSquareStatisticsDTO", description = "项目广场统计类")
public class ProjectSquareStatisticsDTO {
    // 全域资源数量
    @ApiModelProperty("全域资源数量")
    private int totalResourcesCnt = 0;

    // 本校资源数量
    @ApiModelProperty("本校资源数量")
    private int schoolResourcesCnt = 0 ;

    // 应用领域数量
    @ApiModelProperty("应用领域数量")
    private int applicationFieldsCnt = 0 ;

    // 项目类型数量
    @ApiModelProperty("项目类型数量")
    private int projectTypeCnt = 0;

    // 引用次数
    @ApiModelProperty("引用次数")
    private int citationCnt = 0;

    // 教学人次
    @ApiModelProperty("教学人次")
    private int teachingPersonnel = 0;
}
