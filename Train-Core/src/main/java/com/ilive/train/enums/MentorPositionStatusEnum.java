package com.ilive.train.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 导师岗位状态枚举（在岗/离岗）
 * @author somnuscy
 * @since 2026/08/03
 */
@Getter
@AllArgsConstructor
public enum MentorPositionStatusEnum {

    /**
     * 离岗
     */
    DEPARTED("0", "离岗"),

    /**
     * 在岗
     */
    ON_DUTY("1", "在岗");

    private final String code;
    private final String description;

    /**
     * 根据code获取枚举
     * @param code 状态编码
     * @return 枚举对象
     */
    public static MentorPositionStatusEnum fromCode(String code) {
        if (code == null) {
            return null;
        }
        for (MentorPositionStatusEnum status : MentorPositionStatusEnum.values()) {
            if (status.getCode().equals(code)) {
                return status;
            }
        }
        return null;
    }

    /**
     * 判断是否为在岗状态
     * @return true-在岗，false-非在岗
     */
    public boolean isOnDuty() {
        return this == ON_DUTY;
    }

    /**
     * 判断是否为离岗状态
     * @return true-离岗，false-非离岗
     */
    public boolean isDeparted() {
        return this == DEPARTED;
    }
}
