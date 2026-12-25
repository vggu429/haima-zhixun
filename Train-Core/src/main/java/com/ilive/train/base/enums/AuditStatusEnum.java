package com.ilive.train.base.enums;
/**
 * 审核状态枚举
 */
public enum AuditStatusEnum {
    DRAFT("draft", "建设中"),
    DISABLE("disable", "禁用"),
    PENDING_REVIEW("review", "待审核"),
    REJECTED("reject", "审核未通过"),
    PUBLISHED("published", "公开"),
    FULLY_PUBLISHED("fully_published", "全域公开");

    private final String code;
    private final String description;

    AuditStatusEnum(String code, String description) {
        this.code = code;
        this.description = description;
    }

    public String getCode() {
        return code;
    }

    public String getDescription() {
        return description;
    }

    public static AuditStatusEnum fromCode(String code) {
        for (AuditStatusEnum status : values()) {
            if (status.code.equals(code)) {
                return status;
            }
        }
        throw new IllegalArgumentException("Unknown status code: " + code);
    }
}
