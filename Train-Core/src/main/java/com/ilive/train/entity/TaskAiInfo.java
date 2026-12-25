package com.ilive.train.entity;

import lombok.*;
import lombok.experimental.SuperBuilder;
import com.baomidou.mybatisplus.annotation.*;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import com.ilive.common.core.domain.BaseEntity;

/**
 * AI任务基础信息表实体
 * @author zhachang
 * @since 2025/11/26
 */
@Data
@EqualsAndHashCode(callSuper = true)
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
@TableName("task_ai_info")
@ApiModel(value = "TaskAiInfo实体对象", description = "AI任务基础信息表")
public class TaskAiInfo extends BaseEntity {

    private static final long serialVersionUID = 1L;

    /**
    * 主键ID
    */
    @ApiModelProperty("主键ID")
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;
    /**
    * 任务编码
    */
    @ApiModelProperty("任务编码")
    @TableField("task_code")
    private String taskCode;
    /**
    * 任务名称
    */
    @ApiModelProperty("任务名称")
    @TableField("task_name")
    private String taskName;
    /**
    * 业务ID
    */
    @ApiModelProperty("业务ID")
    @TableField("business_id")
    private String businessId;
    /**
    * 业务类型
    */
    @ApiModelProperty("业务类型")
    @TableField("business_type")
    private String businessType;
    /**
    * 任务描述
    */
    @ApiModelProperty("任务描述")
    @TableField("task_desc")
    private String taskDesc;
    /**
    * 输入参数配置
    */
    @ApiModelProperty("输入参数配置")
    @TableField("input_params")
    private String inputParams;
    /**
    * 输出格式定义
    */
    @ApiModelProperty("输出格式定义")
    @TableField("output_format")
    private String outputFormat;
    /**
    * 重试次数
    */
    @ApiModelProperty("重试次数")
    @TableField("retry_count")
    private Byte retryCount;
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
    @TableField(value = "saas_id", fill = FieldFill.INSERT)
    private Long saasId;
    /**
    * 逻辑平台编码
    */
    @ApiModelProperty("逻辑平台编码")
    @TableField(value = "platform_code", fill = FieldFill.INSERT)
    private String platformCode;
    /**
    * 操作人
    */
    @ApiModelProperty("操作人")
    @TableField("created_name")
    private String createdName;

}
