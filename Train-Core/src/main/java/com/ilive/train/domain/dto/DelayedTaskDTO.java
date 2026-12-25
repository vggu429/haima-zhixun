package com.ilive.train.domain.dto;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@ApiModel(description = "延期任务信息DTO")
public class DelayedTaskDTO {

    @ApiModelProperty(value = "任务ID", example = "1")
    private Long id;

    @ApiModelProperty(value = "学生姓名", example = "张三")
    private String studentName;

    @ApiModelProperty(value = "任务名称", example = "需求分析")
    private String taskName;

    @ApiModelProperty(value = "标记", example = "已延期")
    private String mark;

    @ApiModelProperty(value = "任务类型", example = "group", allowableValues = "group,routing")
    private String type;

    @ApiModelProperty(value = "截止日期")
    private LocalDateTime endDate;

    @ApiModelProperty(value = "班级信息ID", example = "101")
    private String classInfoId;
}
