package com.ilive.train.base.enums;
public enum PhaseTypeEnum {

    PHASE(1, "阶段"),
    DELIVERABLE(2, "成果物");

    private final Integer code;
    private final String name;

    PhaseTypeEnum(Integer code, String name) {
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
    public static PhaseTypeEnum fromCode(Integer code) {
        for (PhaseTypeEnum type : PhaseTypeEnum.values()) {
            if (type.getCode().equals(code)) {
                return type;
            }
        }
        return null;
    }
}
