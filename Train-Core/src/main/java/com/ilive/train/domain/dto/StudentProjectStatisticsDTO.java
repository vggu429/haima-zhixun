package com.ilive.train.domain.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import java.math.BigDecimal;

@Data
@ApiModel(description = "学生项目统计信息")
public class StudentProjectStatisticsDTO {

    @ApiModelProperty(value = "学生ID", example = "1")
    private Long studentId;

    @ApiModelProperty(value = "学生姓名", example = "张三")
    private String studentName;

    @ApiModelProperty(value = "学生用户ID", example = "1001")
    private Long studentUserId;

    @ApiModelProperty(value = "负责的阶段数量", example = "5")
    private Integer cnt;

    @ApiModelProperty(value = "已完成阶段数量", example = "3")
    private Integer completedPhaseCount;

    @ApiModelProperty(value = "总工时", example = "25.5")
    private BigDecimal totalHours;
}
