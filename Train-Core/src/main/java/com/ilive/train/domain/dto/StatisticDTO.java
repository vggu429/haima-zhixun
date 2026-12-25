package com.ilive.train.domain.dto;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel(description = "统计")
public class StatisticDTO {

    @ApiModelProperty(value = "数量", example = "10", required = true)
    private Integer cnt=0;

    @ApiModelProperty(value = "名称", example = "5", required = true)
    private String name;

    @ApiModelProperty(value = "编码", example = "5", required = true)
    private String code;

}
