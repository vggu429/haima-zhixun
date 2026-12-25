package com.ilive.train.domain.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.*;
import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 任务审核操作历史表
 * @author zhachang
 * @since 2025/09/17
 */
@Data
@ApiModel(value = "ResProjectOperation数据对象", description = "任务审核操作历史表")
public class ResProjectOperationDO implements Serializable {

    private  static final long serialVersionUID = 1L;

    /**
     * 业务ID
     */
    @ApiModelProperty("业务ID")
    private String bizId;
    /**
     * 审核意见
     */
    @ApiModelProperty("审核意见")
    private String opinion;
    /**
     * 操作标识（start=发起流程；draft=暂存；agree=同意；return=驳回；）
     */
    @ApiModelProperty("操作标识（start=发起流程；draft=暂存；agree=同意；return=驳回；）")
    private String operatorStatus;
    /**
     * 处理截至时间
     */
    @ApiModelProperty("处理截至时间")
    private LocalDateTime overdueTime;
    /**
     * 审核人
     */
    @ApiModelProperty("审核人")
    private String createdName;

}
