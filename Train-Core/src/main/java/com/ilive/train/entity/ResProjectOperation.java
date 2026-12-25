package com.ilive.train.entity;

import lombok.*;
import lombok.experimental.SuperBuilder;
import com.baomidou.mybatisplus.annotation.*;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import com.ilive.common.core.domain.BaseEntity;

import java.time.LocalDateTime;

/**
 * 任务审核操作历史表实体
 * @author zhachang
 * @since 2025/09/17
 */
@Data
@EqualsAndHashCode(callSuper = true)
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
@TableName("res_project_operation")
@ApiModel(value = "ResProjectOperation实体对象", description = "任务审核操作历史表")
public class ResProjectOperation extends BaseEntity {

    private static final long serialVersionUID = 1L;

    /**
    * 主键ID
    */
    @ApiModelProperty("主键ID")
    /**
    * 主键
    */
    @TableId("id")
    private String id;
    /**
    * 业务ID
    */
    @ApiModelProperty("业务ID")
    @TableField("biz_id")
    private String bizId;
    /**
    * 审核意见
    */
    @ApiModelProperty("审核意见")
    @TableField("opinion")
    private String opinion;
    /**
    * 操作标识（start=发起流程；draft=暂存；agree=同意；return=驳回；）
    */
    @ApiModelProperty("操作标识（start=发起流程；draft=暂存；agree=同意；return=驳回；）")
    @TableField("operator_status")
    private String operatorStatus;
    /**
    * 处理截至时间
    */
    @ApiModelProperty("处理截至时间")
    @TableField("overdue_time")
    private LocalDateTime overdueTime;
    /**
    * 数据权限编码
    */
    @ApiModelProperty("数据权限编码")
    @TableField("org_code")
    private String orgCode;
    /**
    * 租户ID
    */
    @ApiModelProperty("租户ID")
    @TableField("saas_id")
    private Long saasId;
    /**
    * 逻辑平台编码
    */
    @ApiModelProperty("逻辑平台编码")
    @TableField("platform_code")
    private String platformCode;
    /**
    * 审核人
    */
    @ApiModelProperty("审核人")
    @TableField("created_name")
    private String createdName;

}
