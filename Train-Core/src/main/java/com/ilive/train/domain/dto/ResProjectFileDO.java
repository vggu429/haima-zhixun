package com.ilive.train.domain.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.*;
import java.io.Serializable;

/**
 * 项目附件表
 * @author zhachang
 * @since 2025/09/15
 */
@Data
@ApiModel(value = "ResProjectFile数据对象", description = "项目附件表")
public class ResProjectFileDO implements Serializable {

    private  static final long serialVersionUID = 1L;

    @ApiModelProperty("项目主表ID")
    private String infoId;
    @ApiModelProperty("文件名")
    private String fileName;
    @ApiModelProperty("文件说明")
    private String fileDescription;
    @ApiModelProperty("文件大小（字节）")
    private Long fileSize;
    @ApiModelProperty("文件类型")
    private String fileType;
    @ApiModelProperty("文件后缀（不含点号）")
    private String fileExtension;
    @ApiModelProperty("文件访问URL")
    private String fileUrl;
    @ApiModelProperty("附件标记（project_material：项目资料）")
    private String fileTag;
    @ApiModelProperty("数据权限编码")
    private String orgCode;
    @ApiModelProperty("租户ID")
    private Long saasId;
    @ApiModelProperty("逻辑平台编码")
    private String platformCode;
    @ApiModelProperty("排序字段")
    private Integer sortOrder;
}
