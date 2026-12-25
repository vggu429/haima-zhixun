package com.ilive.train.domain.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

@Data
@ApiModel(value = "ColDTO", description = "ColDTO")
public class ColDTO {

    @ApiModelProperty("显示")
    private String label;

    @ApiModelProperty("填入值")
    private String prop;

    @ApiModelProperty("权重")
    private String weight;

    @ApiModelProperty("维度分数")
    private List<ProcStudentScoreDTO> scores;

}
