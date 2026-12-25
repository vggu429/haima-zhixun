package com.ilive.train.base.enums;

/**
 *教学安排状态
 */
public enum ScheduleStatus {
    DRAFT("draft", "未发布"),
    PUBLISHED("published", "已发布"),
    RUNNING("running", "进行中"),
    COMPLETED("completed", "已结项"),
    END("end", "已归档");

    private final String code;
    private final String label;

    ScheduleStatus(String code, String label) {
        this.code = code;
        this.label = label;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }
}
