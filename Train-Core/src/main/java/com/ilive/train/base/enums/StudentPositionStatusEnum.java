package com.ilive.train.base.enums;

/**
 * 学生岗位状态枚举（在岗/离岗）
 */
public enum StudentPositionStatusEnum {

    /**
     * 离岗
     */
    DEPARTED("0", "离岗"),

    /**
     * 在岗
     */
    ON_DUTY("1", "在岗"),

    /**
     * 结项
     */
    COMPLETED("2", "结项");

    private final String code;
    private final String description;

    StudentPositionStatusEnum(String code, String description) {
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
    public static StudentPositionStatusEnum fromCode(String code) {
        if (code == null) {
            return null;
        }
        for (StudentPositionStatusEnum status : StudentPositionStatusEnum.values()) {
            if (status.getCode().equals(code)) {
                return status;
            }
        }
        return null;
    }

    /**
     * 判断是否为在岗状态
     */
    public boolean isOnDuty() {
        return this == ON_DUTY;
    }

    /**
     * 判断是否为离岗状态
     */
    public boolean isDeparted() {
        return this == DEPARTED;
    }

    /**
     * 判断是否为结项状态
     */
    public boolean isCompleted() {
        return this == COMPLETED;
    }

    @Override
    public String toString() {
        return "StudentPositionStatusEnum{" +
            "code='" + code + '\'' +
            ", description='" + description + '\'' +
            '}';
    }
}
