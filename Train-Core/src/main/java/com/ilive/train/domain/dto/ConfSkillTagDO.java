package com.ilive.train.domain.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.*;
import java.io.Serializable;

/**
 * 技能标签配置表
 * @author zhachang
 * @since 2025/09/15
 */
@Data
@ApiModel(value = "ConfSkillTag数据对象", description = "技能标签配置表")
public class ConfSkillTagDO implements Serializable {

    private  static final long serialVersionUID = 1L;

    @ApiModelProperty("技能标签名称")
    private String name;
    @ApiModelProperty("数据权限编码")
    private String orgCode;
    @ApiModelProperty("租户ID")
    private Long saasId;
    @ApiModelProperty("逻辑平台编码")
    private String platformCode;

}
