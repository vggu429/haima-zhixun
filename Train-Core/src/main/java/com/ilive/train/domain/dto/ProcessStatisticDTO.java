package com.ilive.train.domain.dto;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.Builder;
import com.fasterxml.jackson.annotation.JsonFormat;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ApiModel(description = "统计信息DTO")
public class ProcessStatisticDTO {

    @ApiModelProperty(value = "完成数量", example = "0")
    private Integer completedCount = 0;

    @ApiModelProperty(value = "未完成数量", example = "0")
    private Integer unfinishedCount = 0;

    @ApiModelProperty(value = "延期数量", example = "0")
    private Integer delayedCount = 0;

    @ApiModelProperty(value = "完成率(%)", example = "0.0")
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "0.0")
    private BigDecimal completedRate = BigDecimal.ZERO;

    @ApiModelProperty(value = "未完成率(%)", example = "0.0")
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "0.0")
    private BigDecimal unfinishedRate = BigDecimal.ZERO;

    @ApiModelProperty(value = "延期率(%)", example = "0.0")
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "0.0")
    private BigDecimal delayedRate = BigDecimal.ZERO;
}
