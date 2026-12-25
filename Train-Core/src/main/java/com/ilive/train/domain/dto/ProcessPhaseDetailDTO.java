package com.ilive.train.domain.dto;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Data
@ApiModel(description = "流程阶段详情DTO")
public class ProcessPhaseDetailDTO {

    @ApiModelProperty(value = "主键ID")
    private Long id;

    @ApiModelProperty(value = "阶段名称")
    private String phaseName;

    @ApiModelProperty(value = "学习时长")
    private Integer studyHours;

    @ApiModelProperty(value = "任务描述")
    private String taskDescription;

    @ApiModelProperty(value = "阶段描述")
    private String phaseDescripion;

    @ApiModelProperty(value = "项目类型")
    private String projectType;

    @ApiModelProperty(value = "创建人姓名")
    private String createdName;

    @ApiModelProperty(value = "意见")
    private String opinion;

    @ApiModelProperty(value = "操作员状态")
    private String operatorStatus;

    @ApiModelProperty(value = "创建日期")
    private Date createdDate;

    @ApiModelProperty(value = "文件信息")
    private String file;

    @ApiModelProperty(value = "附件")
    private List<ProcStudentPhaseFileDTO> files = new ArrayList<>();
}
