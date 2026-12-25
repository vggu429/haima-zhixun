package com.ilive.train.domain.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.*;
import java.io.Serializable;


/**
 * 项目审核记录表
 * @author group3
 * @since 2026/11/19
 */
@Data
@ApiModel(value = "ProjectAuditLog数据对象", description = "项目审核记录表")
public class ProjectAuditLogDO implements Serializable {

    private  static final long serialVersionUID = 1L;

    /**
     * 关联项目ID（t_project_resource.id）
     */
    @ApiModelProperty("关联项目ID（t_project_resource.id）")
    private String projectId;
    /**
     * 操作标识：SUBMIT 提交审核 / APPROVE 通过 / REJECT 驳回
     */
    @ApiModelProperty("操作标识：SUBMIT 提交审核 / APPROVE 通过 / REJECT 驳回")
    private String auditAction;
    /**
     * 审核结果：APPROVED 通过 / REJECTED 不通过（提交时为空）
     */
    @ApiModelProperty("审核结果：APPROVED 通过 / REJECTED 不通过（提交时为空）")
    private String auditResult;
    /**
     * 审核意见 / 驳回原因
     */
    @ApiModelProperty("审核意见 / 驳回原因")
    private String auditComment;
    /**
     * 操作人ID
     */
    @ApiModelProperty("操作人ID")
    private String operatorId;
    /**
     * 操作人姓名
     */
    @ApiModelProperty("操作人姓名")
    private String operatorName;
    /**
     * 操作人所属学院编码（预留）
     */
    @ApiModelProperty("操作人所属学院编码（预留）")
    private String operatorOrgCode;
    /**
     * 数据权限编码（预留）
     */
    @ApiModelProperty("数据权限编码（预留）")
    private String orgCode;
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
