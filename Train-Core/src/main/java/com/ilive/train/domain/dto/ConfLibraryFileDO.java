package com.ilive.train.domain.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.*;
import java.io.Serializable;

/**
 * 资料库文件表
 * @author zhachang
 * @since 2025/09/19
 */
@Data
@ApiModel(value = "ConfLibraryFile数据对象", description = "资料库文件表")
public class ConfLibraryFileDO implements Serializable {

    private  static final long serialVersionUID = 1L;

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
     * 数据权限名称
     */
    @ApiModelProperty("数据权限名称")
    private String orgName;
    /**
     * 数据权限名称
     */
    @ApiModelProperty("数据权限名称")
    private String orgCode;

}
