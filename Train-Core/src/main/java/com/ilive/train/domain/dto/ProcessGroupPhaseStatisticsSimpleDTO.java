package com.ilive.train.domain.dto;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel(description = "流程组阶段统计DTO")
public class ProcessGroupPhaseStatisticsSimpleDTO {

    @ApiModelProperty(value = "已完成数量(process_status为4或-1)", example = "10", required = true)
    private Integer completedCount=0;

    @ApiModelProperty(value = "未完成数量(process_status不为4或-1)", example = "5", required = true)
    private Integer unfinishedCount=0;

    @ApiModelProperty(value = "延期数量(delay_status为1)", example = "3", required = true)
    private Integer delayedCount=0;
}
