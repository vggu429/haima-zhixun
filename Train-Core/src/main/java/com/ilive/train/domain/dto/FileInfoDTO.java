package com.ilive.train.domain.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import java.io.Serializable;

/**
 * 文件信息DTO
 */
@Data
@ApiModel(value = "FileInfoDTO", description = "文件信息数据传输对象")
public class FileInfoDTO implements Serializable {

    private static final long serialVersionUID = 1L;

    @ApiModelProperty(value = "文件ID")
    private String id;

    @ApiModelProperty(value = "文件URL")
    private String fileUrl;

    @ApiModelProperty(value = "文件名称")
    private String fileName;

    @ApiModelProperty(value = "阶段名称")
    private String phaseName;

    @ApiModelProperty(value = "类型")
    private String type;

    @ApiModelProperty(value = "节点名称")
    private String jd;

    @ApiModelProperty(value = "组名")
    private String groupName;

    @ApiModelProperty(value = "学生名")
    private String studentName;

    @ApiModelProperty(value = "班级信息ID")
    private String classInfoId;
}
