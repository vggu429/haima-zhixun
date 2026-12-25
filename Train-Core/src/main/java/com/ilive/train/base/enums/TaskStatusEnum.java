package com.ilive.train.base.enums;

/**
 * 定阶任务状态枚举
 */
public enum TaskStatusEnum {

    /**
     * 未发布
     */
    UNPUBLISHED("0", "未发布"),

    /**
     * 进行中
     */
    IN_PROGRESS("1", "进行中"),

    /**
     * 已结束
     */
    ENDED("2", "已结束");

    private final String code;
    private final String description;

    TaskStatusEnum(String code, String description) {
        this.code = code;
        this.description = description;
    }

    public String getCode() {
        return code;
    }

    public String getDescription() {
        return description;
    }

    /**
     * 根据code获取枚举
     */
    public static TaskStatusEnum fromCode(String code) {
        if (code == null) {
            return null;
        }
        for (TaskStatusEnum status : TaskStatusEnum.values()) {
            if (status.getCode().equals(code)) {
                return status;
            }
        }
        return null;
    }

    /**
     * 判断是否为未发布状态
     */
    public boolean isUnpublished() {
        return this == UNPUBLISHED;
    }

    /**
     * 判断是否为进行中状态
     */
    public boolean isInProgress() {
        return this == IN_PROGRESS;
    }

    /**
     * 判断是否为已结束状态
     */
    public boolean isEnded() {
        return this == ENDED;
    }

    @Override
    public String toString() {
        return "TaskStatusEnum{" +
            "code='" + code + '\'' +
            ", description='" + description + '\'' +
            '}';
    }
}
