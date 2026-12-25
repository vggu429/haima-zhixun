package com.ilive.train.domain.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.*;
import java.io.Serializable;

/**
 * 班级项目顶部阶段表
 * @author zhachang
 * @since 2025/10/23
 */
@Data
@ApiModel(value = "ProcClassModule数据对象", description = "班级项目顶部阶段表")
public class ProcClassModuleDO implements Serializable {

    private  static final long serialVersionUID = 1L;

    /**
     * 项目id
     */
    @ApiModelProperty("项目id")
    private String classInfoId;
    /**
     * 项目安排关联id
     */
    @ApiModelProperty("项目安排关联id")
    private String arrInfoId;
    /**
     * 阶段id
     */
    @ApiModelProperty("阶段id")
    private String topId;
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
