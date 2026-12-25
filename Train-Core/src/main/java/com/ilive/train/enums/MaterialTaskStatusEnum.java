package com.ilive.train.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum MaterialTaskStatusEnum {

    NOT_STARTED(0, "未开始"),

    IN_PROGRESS(1, "进行中"),

    COMPLETED(2, "已结束");

    private final Integer code;

    private final String name;

    public static MaterialTaskStatusEnum getByCode(Integer code) {
        if (code == null) {
            return null;
        }
        for (MaterialTaskStatusEnum status : values()) {
            if (status.getCode().equals(code)) {
                return status;
            }
        }
        return null;
    }

    public static boolean isValid(Integer code) {
        return getByCode(code) != null;
    }
}
