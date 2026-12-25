package com.ilive.train.domain.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.*;
import java.io.Serializable;

/**
 * 常用评语配置表
 * @author somnuscy
 * @since 2026/06/04
 */
@Data
@ApiModel(value = "ConfCommonPhrase数据对象", description = "常用评语配置表")
public class ConfCommonPhraseDO implements Serializable {

    private  static final long serialVersionUID = 1L;

    /**
     * 评语内容
     */
    @ApiModelProperty("评语内容")
    private String phraseContent;
    /**
     * 分类（
     */
    @ApiModelProperty("分类（")
    private String category;
    /**
     * 排序号
     */
    @ApiModelProperty("排序号")
    private Integer sortOrder;
    /**
     * 是否系统预设（1系统预设/0用户自定义）
     */
    @ApiModelProperty("是否系统预设（1系统预设/0用户自定义）")
    private String isSystem;
    /**
     * 备注
     */
    @ApiModelProperty("备注")
    private String remark;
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

}
