package com.ilive.train.domain.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

@Data
@ApiModel(value = "SaveDataDTO", description = "SaveDataDTO")
public class SaveDataDTO {

    private List<DataDTO> dataDTOS;

    @ApiModelProperty("班级任务id")
    private String classInfoId;

    @ApiModelProperty("分组任务id")
    private Long groupInfoId;

}
