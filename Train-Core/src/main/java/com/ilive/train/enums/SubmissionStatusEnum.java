package com.ilive.train.enums;


import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum SubmissionStatusEnum {

    NOT_SUBMITTED("0", "未提交"),

    SUBMITTED("1", "已提交"),

    REJECTED("2", "已打回");

    private final String code;

    private final String name;

    public static SubmissionStatusEnum getByCode(Character code) {
        if (code == null) {
            return null;
        }
        for (SubmissionStatusEnum status : values()) {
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
