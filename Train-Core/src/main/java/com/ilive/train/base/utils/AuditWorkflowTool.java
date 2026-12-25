package com.ilive.train.base.utils;

import com.ilive.train.base.context.AuditContext;
import com.ilive.train.base.enums.AuditEventEnum;
import com.ilive.train.base.enums.AuditStatusEnum;

/**
 * 审核工具类
 */
public class AuditWorkflowTool {

    /**
     * 提交审核
     */
    public static boolean submitForReview(AuditStateMachine stateMachine, AuditContext context) {
        return stateMachine.execute(AuditEventEnum.SUBMIT_FOR_REVIEW, context);
    }

    /**
     * 审核通过（通过即发布）
     */
    public static boolean approve(AuditStateMachine stateMachine, AuditContext context) {
        return stateMachine.execute(AuditEventEnum.REJECT, context);
    }

    /**
     * 审核拒绝
     */
    public static boolean reject(AuditStateMachine stateMachine, AuditContext context) {
        return stateMachine.execute(AuditEventEnum.REJECT, context);
    }

    /**
     * 全域发布
     */
    public static boolean fullyPublish(AuditStateMachine stateMachine, AuditContext context) {
        return stateMachine.execute(AuditEventEnum.FULLY_PUBLISH, context);
    }

    /**
     * 退回草稿
     */
    public static boolean revertToDraft(AuditStateMachine stateMachine, AuditContext context) {
        return stateMachine.execute(AuditEventEnum.REVERT_TO_DRAFT, context);
    }

    /**
     * 创建新的审核流程
     */
    public static AuditStateMachine createNewWorkflow() {
        return new AuditStateMachine();
    }

    /**
     * 根据状态码创建审核流程
     */
    public static AuditStateMachine createWorkflowByStatus(String statusCode) {
        AuditStateMachine workflow = new AuditStateMachine();
        try {
            AuditStatusEnum status = AuditStatusEnum.fromCode(statusCode);
            workflow.setCurrentStatus(status);
        } catch (IllegalArgumentException e) {
            System.out.println("无效的状态码: " + statusCode);
        }
        return workflow;
    }
}
