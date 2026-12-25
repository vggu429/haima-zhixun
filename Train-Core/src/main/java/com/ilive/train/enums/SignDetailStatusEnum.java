package com.ilive.train.enums;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 签到明细状态枚举
 * 用于管理 proc_activity_sign_detail 表中的 detail_status 字段值
 */
public enum SignDetailStatusEnum {

    /**
     * 已签到
     */
    SIGNED(0, "已签到"),

    /**
     * 未签
     */
    UNSIGNED(100, "未签"),

    /**
     * 迟到
     */
    LATE(2, "迟到"),

    /**
     * 缺勤
     */
    ABSENT(3, "缺勤"),

    /**
     * 病假
     */
    SICK_LEAVE(4, "病假"),

    /**
     * 事假
     */
    PERSONAL_LEAVE(5, "事假"),

    /**
     * 早退
     */
    LEAVE_EARLY(6, "早退"),

    /**
     * 公假
     */
    OFFICIAL_LEAVE(7, "公假"),

    /**
     * 老师代签
     */
    TEACHER_SIGN(8, "老师代签");

    private final Integer code;
    private final String description;

    SignDetailStatusEnum(Integer code, String description) {
        this.code = code;
        this.description = description;
    }

    public Integer getCode() {
        return code;
    }

    public String getDescription() {
        return description;
    }

    /**
     * 根据code获取枚举
     */
    public static SignDetailStatusEnum fromCode(Integer code) {
        if (code == null) {
            return null;
        }
        for (SignDetailStatusEnum status : SignDetailStatusEnum.values()) {
            if (status.getCode().equals(code)) {
                return status;
            }
        }
        return null;
    }

    /**
     * 获取需要排除的状态码列表（用于统计时过滤）
     * 排除：未签(100)、缺勤(3)
     *
     * @return 需要排除的状态码列表
     */
    public static List<Integer> getExcludedStatusCodes() {
        return Arrays.asList(UNSIGNED.getCode(), ABSENT.getCode(),TEACHER_SIGN.getCode());
    }

    /**
     * 判断是否为需要排除的状态
     *
     * @param statusCode 状态码
     * @return true-需要排除，false-不需要排除
     */
    public static boolean isExcluded(Integer statusCode) {
        return getExcludedStatusCodes().contains(statusCode);
    }

    @Override
    public String toString() {
        return "SignDetailStatusEnum{" +
            "code=" + code +
            ", description='" + description + '\'' +
            '}';
    }
}
