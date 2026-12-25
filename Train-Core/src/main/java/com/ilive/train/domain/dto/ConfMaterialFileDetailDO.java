package com.ilive.train.domain.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.*;
import java.io.Serializable;

/**
 * 项目类别上传文件明细
 * 
 * @author zhachang
 * @since 2026/03/12
 */
@Data
@ApiModel(value = "ConfMaterialFileDetail数据对象", description = "项目类别上传文件明细")
public class ConfMaterialFileDetailDO implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 所属项目类别ID
     */
    @ApiModelProperty("所属项目类别ID")
    private Long projectCategoryId;
    /**
     * 文件名称，如：可行性分析报告、需求规格说明书、用户界面设计等
     */
    @ApiModelProperty("文件名称，如：可行性分析报告、需求规格说明书、用户界面设计等")
    private String fileName;
    /**
     * 限制大小(单位：字节)，默认10MB
     */
    @ApiModelProperty("限制大小(单位：字节)，默认10MB")
    private Integer limitSize;
    /**
     * 是否必要，1-是，0-否
     */
    @ApiModelProperty("是否必要，1-是，0-否")
    private String isRequired;
    /**
     * 是否学生可见，1-是，0-否
     */
    @ApiModelProperty("是否学生可见，1-是，0-否")
    private String isStudentView;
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
