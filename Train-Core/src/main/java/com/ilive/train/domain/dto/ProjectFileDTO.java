package com.ilive.train.domain.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;

/**
 * 项目资料文件（封面 / 说明视频 / 附件等资料项）
 *
 * @author group3
 * @since 2026/12/11
 */
@Data
@ApiModel(value = "项目资料文件", description = "项目封面、说明视频、附件等资料项")
public class ProjectFileDTO implements Serializable {

    private static final long serialVersionUID = 1L;

    @ApiModelProperty("主键ID")
    private String id;

    @ApiModelProperty("资料名称")
    private String fileName;

    @ApiModelProperty("文件说明")
    private String fileDescription;

    @ApiModelProperty("资料地址（可预览 / 下载）")
    private String fileUrl;

    @ApiModelProperty("文件大小（字节）")
    private Long fileSize;

    /** 资料类型：IMAGE 图片 / VIDEO 视频 / FILE 附件 */
    @ApiModelProperty("资料类型：IMAGE 图片 / VIDEO 视频 / FILE 附件")
    private String fileType;

    /** 文件后缀（不含点号） */
    @ApiModelProperty("文件后缀（不含点号）")
    private String fileExtension;

    @ApiModelProperty("排序号")
    private Integer sortOrder;
}
