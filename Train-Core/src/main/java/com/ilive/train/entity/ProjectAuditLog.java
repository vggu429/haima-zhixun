package com.ilive.train.entity;

import lombok.*;
import lombok.experimental.SuperBuilder;
import com.baomidou.mybatisplus.annotation.*;
import com.ilive.common.core.domain.BaseEntity;


/**
 * 项目审核记录表实体
 * @author group3
 * @since 2026/11/19
 */
@Data
@EqualsAndHashCode(callSuper = true)
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
@TableName("t_project_audit_log")
public class ProjectAuditLog extends BaseEntity {

    private static final long serialVersionUID = 1L;

    /**
     * 主键ID
     */
    @TableId("id")
    private String id;
    /**
     * 关联项目ID（t_project_resource.id）
     */
    @TableField("project_id")
    private String projectId;
    /**
     * 操作标识：SUBMIT 提交审核 / APPROVE 通过 / REJECT 驳回
     */
    @TableField("audit_action")
    private String auditAction;
    /**
     * 审核结果：APPROVED 通过 / REJECTED 不通过（提交时为空）
     */
    @TableField("audit_result")
    private String auditResult;
    /**
     * 审核意见 / 驳回原因
     */
    @TableField("audit_comment")
    private String auditComment;
    /**
     * 操作人ID
     */
    @TableField("operator_id")
    private String operatorId;
    /**
     * 操作人姓名
     */
    @TableField("operator_name")
    private String operatorName;
    /**
     * 操作人所属学院编码（预留）
     */
    @TableField("operator_org_code")
    private String operatorOrgCode;
    /**
     * 数据权限编码（预留）
     */
    @TableField("org_code")
    private String orgCode;
    /**
     * 租户ID
     */
    @TableField(value = "saas_id", fill = FieldFill.INSERT)
    private Long saasId;
    /**
     * 逻辑平台编码
     */
    @TableField(value = "platform_code", fill = FieldFill.INSERT)
    private String platformCode;

}
