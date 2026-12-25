package com.ilive.train.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 导师类型枚举
 * @author somnuscy
 * @since 2026/07/09
 */
@Getter
@AllArgsConstructor
public enum MentorTypeEnum {

    /**
     * 双师型教师
     */
    DUAL_TEACHER("0", "双师型教师"),

    /**
     * 企业导师
     */
    ENTERPRISE_MENTOR("1", "企业导师"),

    /**
     * 校聘共用导师
     */
    SHARED_MENTOR("2", "校聘共用导师"),

    /**
     * 双师型项目导师
     */
    DUAL_PROJECT_MENTOR("3", "双师型项目导师");

    /**
     * 类型编码
     */
    private final String code;

    /**
     * 类型名称
     */
    private final String name;

    /**
     * 根据编码获取枚举
     * @param code 类型编码
     * @return 枚举对象
     */
    public static MentorTypeEnum getByCode(String code) {
        if (code == null) {
            return null;
        }
        for (MentorTypeEnum typeEnum : values()) {
            if (typeEnum.getCode().equals(code)) {
                return typeEnum;
            }
        }
        return null;
    }
}
