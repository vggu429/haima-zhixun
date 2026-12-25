package com.ilive.train.domain.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.math.BigDecimal;

@Data
@ApiModel(description = "项目班级信息DTO")
public class ProjectClassDTO extends ArrProjectClassDTO{


    @ApiModelProperty(value = "小组数量")
    private Integer groupCnt;

    @ApiModelProperty(value = "学习时长")
    private BigDecimal studyHours;

    @ApiModelProperty(value = "完成百分比")
    private BigDecimal percentage;
}
