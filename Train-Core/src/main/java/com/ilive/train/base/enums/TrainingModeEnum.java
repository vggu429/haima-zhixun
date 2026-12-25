package com.ilive.train.base.enums;

public enum TrainingModeEnum {

    TEAM(1, "团队"),
    INDIVIDUAL(2, "个人");

    private final Integer code;
    private final String name;

    TrainingModeEnum(Integer code, String name) {
        this.code = code;
        this.name = name;
    }

    public Integer getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    // 根据编码获取枚举值
    public static TrainingModeEnum fromCode(Integer code) {
        for (TrainingModeEnum mode : TrainingModeEnum.values()) {
            if (mode.getCode().equals(code)) {
                return mode;
            }
        }
        return null;
    }
}
