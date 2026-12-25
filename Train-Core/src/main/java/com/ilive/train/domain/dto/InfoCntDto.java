package com.ilive.train.domain.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * 教学安排-班级统计传输对象
 * @author zhachang
 * @since 2025/10/09
 */
@Data
@ApiModel(value = "班级统计传输对象", description = "教学安排-班级统计传输对象")

public class InfoCntDto {

    @ApiModelProperty("班级数量")
    private Integer clazzCnt=0;

    @ApiModelProperty("学生数量")
    private Integer studentCnt=0;

    /**
     * 主键ID
     */
    @ApiModelProperty("主键ID")
    private String id;
}
