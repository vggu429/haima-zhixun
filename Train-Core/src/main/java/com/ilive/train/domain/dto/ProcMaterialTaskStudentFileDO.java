package com.ilive.train.domain.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.*;
import java.io.Serializable;

/**
 * 定阶任务学生成果文件表
 * @author zhachang
 * @since 2026/06/03
 */
@Data
@ApiModel(value = "ProcMaterialTaskStudentFile数据对象", description = "定阶任务学生成果文件表")
public class ProcMaterialTaskStudentFileDO implements Serializable {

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
     * 定阶任务学生关系id
     */
    @ApiModelProperty("定阶任务学生关系id")
    private Long taskStudentRelationId;
    /**
     * 定阶任务id
     */
    @ApiModelProperty("定阶任务id")
    private Long taskId;
    /**
     * 学生id
     */
    @ApiModelProperty("学生id")
    private Long studentId;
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

}
