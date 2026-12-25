package com.ilive.train.domain.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.*;
import java.io.Serializable;

/**
 *
 * @author zhachang
 * @since 2026/04/23
 */
@Data
@ApiModel(value = "ConfMaterialParticipatingMajor数据对象", description = "")
public class ConfMaterialParticipatingMajorDO implements Serializable {

    private  static final long serialVersionUID = 1L;

    /**
     * 参与专业名称,如:软件工程、数字媒体
     */
    @ApiModelProperty("参与专业名称,如:软件工程、数字媒体")
    private String participatingMajorName;
    /**
     * 参与学院名称,如:软件学院
     */
    @ApiModelProperty("参与学院名称,如:软件学院")
    private String participatingCollegeName;
    /**
     * 参与专业id
     */
    @ApiModelProperty("参与专业id")
    private Long participatingMajorId;
    /**
     * 参与学院id
     */
    @ApiModelProperty("参与学院id")
    private Long participatingCollegeId;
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
     * 项目ID
     */
    @ApiModelProperty("项目ID")
    private Long materialId;
}
