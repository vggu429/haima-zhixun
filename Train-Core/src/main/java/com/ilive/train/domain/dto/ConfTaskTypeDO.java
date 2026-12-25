package com.ilive.train.domain.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.*;
import java.io.Serializable;

/**
 * 任务类型配置表
 * @author zhachang
 * @since 2025/09/15
 */
@Data
@ApiModel(value = "ConfTaskType数据对象", description = "任务类型配置表")
public class ConfTaskTypeDO implements Serializable {

    private  static final long serialVersionUID = 1L;
    @ApiModelProperty("任务类型名称")
    private String name;
    @ApiModelProperty("任务分类")
    private String type;
    @ApiModelProperty("数据权限编码")
    private String orgCode;
    @ApiModelProperty("租户ID")
    private Long saasId;
    @ApiModelProperty("逻辑平台编码")
    private String platformCode;
    @ApiModelProperty("描述")
    private String remark;
    @ApiModelProperty("院系名称")
    private String orgName;

}
