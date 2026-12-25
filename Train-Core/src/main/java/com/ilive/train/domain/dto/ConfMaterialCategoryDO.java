package com.ilive.train.domain.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.*;
import java.io.Serializable;

/**
 * 项目类别信息表
 * @author zhachang
 * @since 2026/03/12
 */
@Data
@ApiModel(value = "ConfMaterialCategory数据对象", description = "项目类别信息表")
public class ConfMaterialCategoryDO implements Serializable {

    private  static final long serialVersionUID = 1L;

    /**
     * 类别名称，如：软件开发、建筑设计、产品营销
     */
    @ApiModelProperty("类别名称，如：软件开发、建筑设计、产品营销")
    private String categoryName;
    /**
     * 包含文件清单数
     */
    @ApiModelProperty("包含文件清单数")
    private Integer fileListCount;
    /**
     * 必要文件数
     */
    @ApiModelProperty("必要文件数")
    private Integer requiredFileCount;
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
