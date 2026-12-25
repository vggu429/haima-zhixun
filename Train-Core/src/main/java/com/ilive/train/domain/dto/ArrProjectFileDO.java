package com.ilive.train.domain.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.*;
import java.io.Serializable;

/**
 * 教学安排-项目附件表
 * @author zhachang
 * @since 2025/10/10
 */
@Data
@ApiModel(value = "ArrProjectFile数据对象", description = "教学安排-项目附件表")
public class ArrProjectFileDO implements Serializable {

    private  static final long serialVersionUID = 1L;

    /**
     * 项目主表ID
     */
    @ApiModelProperty("项目主表ID")
    private String infoId;
    /**
     * 资源项目附件id
     */
    @ApiModelProperty("资源项目附件id")
    private String refFileId;
    /**
     * 文件名
     */
    @ApiModelProperty("文件名")
    private String fileName;
    /**
     * 文件说明
     */
    @ApiModelProperty("文件说明")
    private String fileDescription;
    /**
     * 文件大小（字节）
     */
    @ApiModelProperty("文件大小（字节）")
    private Long fileSize;
    /**
     * 文件类型
     */
    @ApiModelProperty("文件类型")
    private String fileType;
    /**
     * 文件后缀（不含点号）
     */
    @ApiModelProperty("文件后缀（不含点号）")
    private String fileExtension;
    /**
     * 文件访问URL
     */
    @ApiModelProperty("文件访问URL")
    private String fileUrl;
    /**
     * 附件标记（project_material：项目资料）
     */
    @ApiModelProperty("附件标记（project_material：项目资料）")
    private String fileTag;
    /**
     * 数据权限编码
     */
    @ApiModelProperty("数据权限编码")
    private String orgCode;
    /**
     * 租户ID
     */
    @ApiModelProperty("租户ID")
    private Long saasId;
    /**
     * 逻辑平台编码
     */
    @ApiModelProperty("逻辑平台编码")
    private String platformCode;

}
