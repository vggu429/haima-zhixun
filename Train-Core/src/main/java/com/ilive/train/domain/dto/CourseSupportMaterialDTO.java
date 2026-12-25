package com.ilive.train.domain.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@ApiModel("课程支撑材料信息 DTO")
@Data
public class CourseSupportMaterialDTO {

    @ApiModelProperty("转码状态 (0-待转码, 1-已转码, 2-转码异常)")
    private Integer convertFlag;

    @ApiModelProperty("隶属课程ID")
    private String courseId;

    @ApiModelProperty("创建人ID")
    private String createBy;

    @ApiModelProperty("创建时间")
    private String createTime;

    @ApiModelProperty("文件大小(KB)")
    private Long fileSize;

    @ApiModelProperty("文件类型，如 PDF、DOCX、PPTX 等")
    private String fileType;

    @ApiModelProperty("文件链接地址（可访问URL）")
    private String fileUrl;

    @ApiModelProperty("主键ID")
    private String id;

    @ApiModelProperty("文件名称（含扩展名）")
    private String name;

    @ApiModelProperty("最后修改人ID")
    private String updateBy;

    @ApiModelProperty("最后修改时间")
    private String updateTime;

    // Getters and Setters（建议 IDE 自动生成）
}
