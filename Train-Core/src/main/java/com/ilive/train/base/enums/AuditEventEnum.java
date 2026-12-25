package com.ilive.train.base.enums;

/**
 * 审核事件枚举
 */
public enum AuditEventEnum {
    SUBMIT_FOR_REVIEW("submit", "提交审核"),
    AGREE("agree", "审核通过"),
    REJECT("reject", "审核拒绝"),
    FULLY_PUBLISH("fully_publish", "全域发布"),
    REVERT_TO_DRAFT("revert_to_draft", "退回草稿");

    private final String code;
    private final String description;

    AuditEventEnum(String code, String description) {
        this.code = code;
        this.description = description;
    }

    public String getCode() {
        return code;
    }

    public String getDescription() {
        return description;
    }
}
