package com.ilive.train.enums;

import liquibase.pro.packaged.S;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum GradingStatusEnum {

    NOT_GRADED("0","未定阶"),

    GRADED("1", "已定阶");

    private final String code;

    private final String name;

    public static GradingStatusEnum getByCode(Character code) {
        if (code == null) {
            return null;
        }
        for (GradingStatusEnum status : values()) {
            if (status.getCode().equals(code)) {
                return status;
            }
        }
        return null;
    }

    public static boolean isValid(Character code) {
        return getByCode(code) != null;
    }
}
