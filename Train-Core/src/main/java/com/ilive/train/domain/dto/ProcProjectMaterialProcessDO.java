package com.ilive.train.domain.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.*;

import javax.validation.constraints.DecimalMax;
import javax.validation.constraints.DecimalMin;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 项目素材子流程状态流转表
 * @author zhachang
 * @since 2026/04/29
 */
@Data
@ApiModel(value = "ProcProjectMaterialProcess数据对象", description = "项目素材子流程状态流转表")
public class ProcProjectMaterialProcessDO implements Serializable {

    private  static final long serialVersionUID = 1L;

    /**
     * 项目素材ID,关联conf_project_material.id
     */
    @ApiModelProperty("项目素材ID,关联conf_project_material.id")
    private Long materialId;
    /**
     * 项目过程状态,字典:实施中、实施完成、待结项、已驳回、结项中、已结项
     */
    @ApiModelProperty("项目过程状态,字典:0实施中、1实施完成、2待结项、3已驳回、4结项中、5已结项")
    private String processStatus;
    /**
     * 项目评价评分,范围0.0-5.0,如4.0
     */
    @ApiModelProperty("项目评价评分,范围0.0-5.0,如4.0")
    @NotNull(message = "评分不能为空")
    @DecimalMin(value = "0.0", message = "评分最小为0.0")
    @DecimalMax(value = "5.0", message = "评分最大为5.0")
    private BigDecimal evaluationScore;
    /**
     * 评价与建议内容,最多500字
     */
    @Size(max = 200, message = "评价与建议内容需要在200字内")
    @ApiModelProperty("评价与建议内容,最多200字")
    private String evaluationContent;
    /**
     * 评价人用户ID
     */
    @ApiModelProperty("评价人用户ID")
    private String evaluationUserId;
    /**
     * 评价人姓名
     */
    @ApiModelProperty("评价人姓名")
    private String evaluationUserName;
    /**
     * 评价时间
     */
    @ApiModelProperty("评价时间")
    private LocalDateTime evaluationTime;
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
