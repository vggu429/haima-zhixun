package com.ilive.train.domain.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@ApiModel(description = "学生学习情况汇总DTO")
public class StudentStudySummaryDTO {

    @ApiModelProperty(value = "学生姓名", example = "张三")
    private String studentName;

    @ApiModelProperty(value = "学生ID", example = "1001")
    private Long studentId;

    @ApiModelProperty(value = "学号", example = "2021001001")
    private String studyNumber;

    @ApiModelProperty(value = "阶段数量", example = "3")
    private Integer phaseCount;

    @ApiModelProperty(value = "总学习时长(小时)", example = "24.5")
    private Double totalStudyHours;
}
