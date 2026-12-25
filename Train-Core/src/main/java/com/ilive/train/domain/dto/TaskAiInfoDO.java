package com.ilive.train.domain.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.*;
import java.io.Serializable;

/**
 * AI任务基础信息表
 * @author zhachang
 * @since 2025/11/26
 */
@Data
@ApiModel(value = "TaskAiInfo数据对象", description = "AI任务基础信息表")
public class TaskAiInfoDO implements Serializable {

    private  static final long serialVersionUID = 1L;

    /**
     * 任务编码
     */
    @ApiModelProperty("任务编码")
    private String taskCode;
    /**
     * 任务名称
     */
    @ApiModelProperty("任务名称")
    private String taskName;
    /**
     * 业务ID
     */
    @ApiModelProperty("业务ID")
    private String businessId;
    /**
     * 业务类型
     */
    @ApiModelProperty("业务类型")
    private String businessType;
    /**
     * 任务描述
     */
    @ApiModelProperty("任务描述")
    private String taskDesc;
    /**
     * 输入参数配置
     */
    @ApiModelProperty("输入参数配置")
    private String inputParams;
    /**
     * 输出格式定义
     */
    @ApiModelProperty("输出格式定义")
    private String outputFormat;
    /**
     * 重试次数
     */
    @ApiModelProperty("重试次数")
    private Byte retryCount;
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
     * 操作人
     */
    @ApiModelProperty("操作人")
    private String createdName;

}
