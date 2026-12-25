package com.ilive.train.domain.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.*;
import java.io.Serializable;

/**
 * 学生任务阶段附件表
 * @author zhachang
 * @since 2025/10/28
 */
@Data
@ApiModel(value = "ProcStudentPhaseFile数据对象", description = "学生任务阶段附件表")
public class ProcStudentPhaseFileDO implements Serializable {

    private  static final long serialVersionUID = 1L;

    /**
     * 班级项目主表ID
     */
    @ApiModelProperty("班级项目主表ID")
    private Long studentInfoId;
    /**
     * 班级项目主表ID
     */
    @ApiModelProperty("班级项目主表ID")
    private String groupInfoId;
    /**
     * 教学安排项目主表ID
     */
    @ApiModelProperty("教学安排项目主表ID")
    private String classInfoId;
    /**
     * 阶段ID
     */
    @ApiModelProperty("阶段ID")
    private Long phaseId;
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
     * 附件标记（project_material：项目资料，standard_output：标准成果物，output_template：成果物模板，task ：任务资料）
     */
    @ApiModelProperty("附件标记（project_material：项目资料，standard_output：标准成果物，output_template：成果物模板，task ：任务资料）")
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
    /**
     * 排序字段
     */
    @ApiModelProperty("排序字段")
    private Integer sortOrder;

}
