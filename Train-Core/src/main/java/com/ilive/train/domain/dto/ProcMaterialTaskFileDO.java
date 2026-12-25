package com.ilive.train.domain.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.*;
import java.io.Serializable;

/**
 * 定阶任务附件表
 * @author zhachang
 * @since 2026/05/06
 */
@Data
@ApiModel(value = "ProcMaterialTaskFile数据对象", description = "定阶任务附件表")
public class ProcMaterialTaskFileDO implements Serializable {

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
     * 项目素材基本信息关联
     */
    @ApiModelProperty("项目素材基本信息关联")
    private Long materialId;
    /**
     * 实战项目子流程ID
     */
    @ApiModelProperty("实战项目子流程ID")
    private Long materialProcessId;
    /**
     * 定阶任务id
     */
    @ApiModelProperty("定阶任务id")
    private Long taskId;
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
    /**
     * 排序字段
     */
    @ApiModelProperty("排序字段")
    private Integer sortOrder;
    /**
     * 所属项目类别明细ID
     */
    @ApiModelProperty("所属项目类别明细ID")
    private Long projectCategoryDetailId;
    /**
     * 是否必要，字典：1-是、0-否
     */
    @ApiModelProperty("是否必要，字典：1-是、0-否")
    private String isRequired;

}
