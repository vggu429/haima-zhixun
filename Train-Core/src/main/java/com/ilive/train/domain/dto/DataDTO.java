package com.ilive.train.domain.dto;

import com.ilive.train.entity.ProcStudentScore;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

@Data
@ApiModel(value = "ColDTO", description = "ColDTO")
public class DataDTO {

    @ApiModelProperty("主键")
    private Long id;

    @ApiModelProperty("插入值")
    private String value;

    @ApiModelProperty("学生记录id")
    private Long studentInfoId;

    @ApiModelProperty("分组任务id")
    private Long groupInfoId;

    @ApiModelProperty("name 学生姓名 phase 阶段 score 学生项目得分")
    private String type;

    @ApiModelProperty("维度得分")
    private List<ProcStudentScore> procStudentScoreList;

}
