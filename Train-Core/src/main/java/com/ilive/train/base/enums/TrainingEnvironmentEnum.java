package com.ilive.train.base.enums;
public enum TrainingEnvironmentEnum {
    NO_ENVIRONMENT("1", "无环境"),
    CODE_EDITOR("2", "代码编辑器"),
    FULL_ENVIRONMENT("3", "全环境");

    private final String code;
    private final String description;

    TrainingEnvironmentEnum(String code, String description) {
        this.code = code;
        this.description = description;
    }

    public String getCode() {
        return code;
    }

    public String getDescription() {
        return description;
    }

    // 根据code获取枚举
    public static TrainingEnvironmentEnum fromCode(String code) {
        for (TrainingEnvironmentEnum env : TrainingEnvironmentEnum.values()) {
            if (env.code.equals(code)) {
                return env;
            }
        }
        throw new IllegalArgumentException("Invalid training environment code: " + code);
    }

    // 根据描述获取枚举
    public static TrainingEnvironmentEnum fromDescription(String description) {
        for (TrainingEnvironmentEnum env : TrainingEnvironmentEnum.values()) {
            if (env.description.equals(description)) {
                return env;
            }
        }
        throw new IllegalArgumentException("Invalid training environment description: " + description);
    }

    @Override
    public String toString() {
        return this.description;
    }
}
