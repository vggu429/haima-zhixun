package com.ilive.train.domain.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

@Data
@ApiModel(value = "ToEndDTO", description = "ToEndDTO")
public class ToEndDTO {

    /**
     * 班级任务id
     */
    @ApiModelProperty("班级任务id")
    private String id;

}
