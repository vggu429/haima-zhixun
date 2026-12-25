package com.ilive.train.domain.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel(description = "学生小组阶段统计信息")
public class StudentGroupPhaseDTO {

    @ApiModelProperty(value = "学生ID")
    private Long studentId;

    @ApiModelProperty(value = "学生用户ID")
    private Long studentUserId;

    @ApiModelProperty(value = "学生姓名")
    private String studentName;

    @ApiModelProperty(value = "学号")
    private String studyNumber;

    @ApiModelProperty(value = "头像URL")
    private String headUrl;

    @ApiModelProperty(value = "1是组长，0不是")
    private String leaderFlag="0";

    @ApiModelProperty(value = "学院名称")
    private String collegeName;

    @ApiModelProperty(value = "专业名称")
    private String majorName;

    @ApiModelProperty(value = "班级名称")
    private String className;

    @ApiModelProperty(value = "任务数量")
    private Integer taskCount;

    @ApiModelProperty(value = "工作总时长")
    private Double sumWorkHours;
}
