package com.ilive.train.domain.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.*;
import java.io.Serializable;
import java.math.BigDecimal;

/**
 * 级别配置表
 * @author zhachang
 * @since 2026/04/29
 */
@Data
@ApiModel(value = "ConfPhaseConfig数据对象", description = "级别配置表")
public class ConfPhaseConfigDO implements Serializable {

    private  static final long serialVersionUID = 1L;

    /**
     * 级别名称，如：见习、协助、独立、帮带、不合格
     */
    @ApiModelProperty("级别名称，如：见习、协助、独立、帮带、不合格")
    private String levelName;
    /**
     * 最小分数，支持2位小数
     */
    @ApiModelProperty("最小分数，支持2位小数")
    private BigDecimal minScore;
    /**
     * 最大分数，支持2位小数
     */
    @ApiModelProperty("最大分数，支持2位小数")
    private BigDecimal maxScore;
    /**
     * 说明，描述该级别的具体要求和标准
     */
    @ApiModelProperty("说明，描述该级别的具体要求和标准")
    private String description;
    /**
     * 排序号
     */
    @ApiModelProperty("排序号")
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
    /**
     * 状态
     */
    @ApiModelProperty("状态")
    private String status;

}
