package com.ilive.train.base.enums;
public enum TaskAiTypeEnum {

    GROUP("group", "团队任务"),
    STUDENT("student", "个人任务");

    private final String code;
    private final String name;

    TaskAiTypeEnum(String code, String name) {
        this.code = code;
        this.name = name;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    // 根据编码获取枚举值
    public static TaskAiTypeEnum fromCode(String code) {
        for (TaskAiTypeEnum type : TaskAiTypeEnum.values()) {
            if (type.getCode().equals(code)) {
                return type;
            }
        }
        return null;
    }
}
