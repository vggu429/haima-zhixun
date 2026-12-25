package com.ilive.train.domain.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.*;
import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 项目过程记录表
 * @author zhachang
 * @since 2026/04/20
 */
@Data
@ApiModel(value = "ConfMaterialProcessRecord数据对象", description = "项目过程记录表")
public class ConfMaterialProcessRecordDO implements Serializable {

    private  static final long serialVersionUID = 1L;

    /**
     * 项目ID
     */
    @ApiModelProperty("项目ID")
    private Long materialId;
    /**
     * 处理时间
     */
    @ApiModelProperty("处理时间")
    private LocalDateTime handlerTime;
    /**
     * 处理阶段(项目申请/课程化设计/项目审批/项目安排)
     */
    @ApiModelProperty("处理阶段(项目申请/课程化设计/项目审批/项目安排)")
    private String processName;
    /**
     * 操作
     */
    @ApiModelProperty("操作")
    private String operationType;
    /**
     * 处理人姓名
     */
    @ApiModelProperty("处理人姓名")
    private String handlerName;
    /**
     * 处理人单位
     */
    @ApiModelProperty("处理人单位")
    private String handlerUnit;
    /**
     * 处理意见
     */
    @ApiModelProperty("处理意见")
    private String processOpinion;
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
     * 数据权限编码
     */
    @ApiModelProperty("数据权限编码")
    private String orgCode;
    /**
     * 权限机构名称
     */
    @ApiModelProperty("权限机构名称")
    private String orgName;

}
