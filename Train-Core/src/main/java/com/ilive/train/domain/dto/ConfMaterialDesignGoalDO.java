package com.ilive.train.domain.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.*;
import java.io.Serializable;

/**
 * 项目训练目标表
 * @author somnuscy
 * @since 2026/09/02
 */
@Data
@ApiModel(value = "ConfMaterialDesignGoal数据对象", description = "项目训练目标表")
public class ConfMaterialDesignGoalDO implements Serializable {

    private  static final long serialVersionUID = 1L;

    /**
     * 所属项目ID
     */
    @ApiModelProperty("所属项目ID")
    private Long materialId;
    /**
     * 设计ID
     */
    @ApiModelProperty("设计ID")
    private Long designId;
    /**
     * 训练目标内容
     */
    @ApiModelProperty("训练目标内容")
    private String goalContent;
    /**
     * 排序字段
     */
    @ApiModelProperty("排序字段")
    private Integer sortOrder;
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
