package com.ilive.train.domain.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.*;
import java.io.Serializable;
import java.time.LocalDate;

/**
 * 定阶任务表
 * @author zhachang
 * @since 2026/04/29
 */
@Data
@ApiModel(value = "ProcMaterialTask数据对象", description = "定阶任务表")
public class ProcMaterialTaskDO implements Serializable {

    private  static final long serialVersionUID = 1L;

    /**
     * 任务名称（2-50字）
     */
    @ApiModelProperty("任务名称（2-50字）")
    private String taskName;
    /**
     * 任务描述（500字以内）
     */
    @ApiModelProperty("任务描述（500字以内）")
    private String taskDesc;
    /**
     * 校历周周数
     */
    @ApiModelProperty("校历周周数")
    private String weekNum;
    /**
     * 起始时间
     */
    @ApiModelProperty("起始时间")
    private LocalDate startTime;
    /**
     * 截止时间
     */
    @ApiModelProperty("截止时间")
    private LocalDate endTime;
    /**
     * 任务类型（1-定阶任务-每周一次）
     */
    @ApiModelProperty("任务类型（1-定阶任务-每周一次）")
    private Byte taskType;
    /**
     * 所属实战项目ID
     */
    @ApiModelProperty("所属实战项目ID")
    private Long materialId;
    /**
     * 实战项目子流程ID
     */
    @ApiModelProperty("实战项目子流程ID")
    private Long materialProcessId;
    /**
     * 项目状态（未发布、进行中、已结束）
     */
    @ApiModelProperty("项目状态（未发布、进行中、已结束）")
    private String taskStatus;
    /**
     * 数据权限编码
     */
    @ApiModelProperty("数据权限编码")
    private String orgCode;
    /**
     * 权限机构名称
     */
    @ApiModelProperty("权限机构名称")
    private String orgName;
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
     * 建立任务的教师id
     */
    @ApiModelProperty("建立任务的教师id")
    private Long teacherId;
    /**
     * 建立任务的教师名字
     */
    @ApiModelProperty("建立任务的教师名字")
    private String teacherName;

}
