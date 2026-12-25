package com.ilive.train.domain.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.*;
import java.io.Serializable;

/**
 * Dify智能体配置表
 * @author zhachang
 * @since 2025/11/26
 */
@Data
@ApiModel(value = "ConfDify数据对象", description = "Dify智能体配置表")
public class ConfDifyDO implements Serializable {

    private  static final long serialVersionUID = 1L;

    /**
     * 智能体名称
     */
    @ApiModelProperty("智能体名称")
    private String name;
    /**
     * 智能体别名
     */
    @ApiModelProperty("智能体别名")
    private String alias;
    /**
     * 智能体代码
     */
    @ApiModelProperty("智能体代码")
    private String code;
    /**
     * 智能体Key
     */
    @ApiModelProperty("智能体Key")
    private String apiKey;
    /**
     * 智能体备注
     */
    @ApiModelProperty("智能体备注")
    private String remark;
    /**
     * 智能体URL
     */
    @ApiModelProperty("智能体URL")
    private String url;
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

}
