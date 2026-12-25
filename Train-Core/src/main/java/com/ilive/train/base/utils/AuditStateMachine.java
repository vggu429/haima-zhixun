package com.ilive.train.base.utils;

import com.ilive.train.base.context.AuditContext;
import com.ilive.train.base.enums.AuditEventEnum;
import com.ilive.train.base.enums.AuditStatusEnum;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 状态机核心类
 */
public class AuditStateMachine {
    private AuditStatusEnum currentStatus;
    private List<String> auditLog;

    public AuditStateMachine() {
        this.currentStatus = AuditStatusEnum.DRAFT;
        this.auditLog = new ArrayList<>();
    }

    /**
     * 状态转换规则
     */
    private static final Map<AuditStatusEnum, Map<AuditEventEnum, AuditStatusEnum>> TRANSITIONS = new HashMap<>();

    static {
        Map<AuditEventEnum, AuditStatusEnum> draftTransitions = new HashMap<>();
        draftTransitions.put(AuditEventEnum.SUBMIT_FOR_REVIEW, AuditStatusEnum.PENDING_REVIEW);
        TRANSITIONS.put(AuditStatusEnum.DRAFT, draftTransitions);

        Map<AuditEventEnum, AuditStatusEnum> pendingTransitions = new HashMap<>();
        pendingTransitions.put(AuditEventEnum.REJECT, AuditStatusEnum.PUBLISHED); // 审核通过即发布
        pendingTransitions.put(AuditEventEnum.REJECT, AuditStatusEnum.REJECTED);
        TRANSITIONS.put(AuditStatusEnum.PENDING_REVIEW, pendingTransitions);

        Map<AuditEventEnum, AuditStatusEnum> rejectedTransitions = new HashMap<>();
        rejectedTransitions.put(AuditEventEnum.REVERT_TO_DRAFT, AuditStatusEnum.DRAFT);
        rejectedTransitions.put(AuditEventEnum.SUBMIT_FOR_REVIEW, AuditStatusEnum.PENDING_REVIEW);
        TRANSITIONS.put(AuditStatusEnum.REJECTED, rejectedTransitions);

        Map<AuditEventEnum, AuditStatusEnum> publishedTransitions = new HashMap<>();
        publishedTransitions.put(AuditEventEnum.FULLY_PUBLISH, AuditStatusEnum.FULLY_PUBLISHED);
        publishedTransitions.put(AuditEventEnum.REVERT_TO_DRAFT, AuditStatusEnum.DRAFT);
        TRANSITIONS.put(AuditStatusEnum.PUBLISHED, publishedTransitions);

        Map<AuditEventEnum, AuditStatusEnum> fullyPublishedTransitions = new HashMap<>();
        fullyPublishedTransitions.put(AuditEventEnum.REVERT_TO_DRAFT, AuditStatusEnum.DRAFT);
        TRANSITIONS.put(AuditStatusEnum.FULLY_PUBLISHED, fullyPublishedTransitions);
    }

    /**
     * 执行状态转换
     */
    public boolean execute(AuditEventEnum event, AuditContext context) {
        Map<AuditEventEnum, AuditStatusEnum> availableTransitions = TRANSITIONS.get(this.currentStatus);

        if (availableTransitions != null && availableTransitions.containsKey(event)) {
            AuditStatusEnum previousStatus = this.currentStatus;
            AuditStatusEnum newStatus = availableTransitions.get(event);
            this.currentStatus = newStatus;

            String logEntry = String.format("流程[%s]状态从[%s]转换为[%s]，操作人[%s]，事件[%s]",
                context.getProcessId(),
                previousStatus.getDescription(),
                currentStatus.getDescription(),
                context.getOperator(),
                event.getDescription());

            if (context.getComment() != null && !context.getComment().isEmpty()) {
                logEntry += "，备注：" + context.getComment();
            }

            auditLog.add(logEntry);
            System.out.println(logEntry);

            return true;
        } else {
            String errorMsg = String.format("流程[%s]当前状态[%s]无法执行事件[%s]",
                context.getProcessId(),
                currentStatus.getDescription(),
                event.getDescription());

            System.out.println("状态转换失败: " + errorMsg);
            return false;
        }
    }

    /**
     * 获取可执行的事件列表
     */
    public List<AuditEventEnum> getAvailableEvents() {
        Map<AuditEventEnum, AuditStatusEnum> availableTransitions = TRANSITIONS.get(this.currentStatus);
        if (availableTransitions != null) {
            return new ArrayList<>(availableTransitions.keySet());
        }
        return new ArrayList<>();
    }

    /**
     * 获取当前状态
     */
    public AuditStatusEnum getCurrentStatus() {
        return currentStatus;
    }

    /**
     * 设置当前状态（用于初始化）
     */
    public void setCurrentStatus(AuditStatusEnum status) {
        this.currentStatus = status;
    }

    /**
     * 获取审核日志
     */
    public List<String> getAuditLog() {
        return new ArrayList<>(auditLog);
    }

    /**
     * 判断是否可以发布（已发布或全域发布）
     */
    public boolean isPublished() {
        return currentStatus == AuditStatusEnum.PUBLISHED || currentStatus == AuditStatusEnum.FULLY_PUBLISHED;
    }

    /**
     * 判断是否在审核中
     */
    public boolean isUnderReview() {
        return currentStatus == AuditStatusEnum.PENDING_REVIEW;
    }

    /**
     * 判断是否可以编辑
     */
    public boolean canEdit() {
        return currentStatus == AuditStatusEnum.DRAFT || currentStatus == AuditStatusEnum.REJECTED;
    }

    /**
     * 判断是否是最终状态
     */
    public boolean isFinalStatus() {
        return currentStatus == AuditStatusEnum.PUBLISHED || currentStatus == AuditStatusEnum.FULLY_PUBLISHED;
    }
}
