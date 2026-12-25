package com.ilive.train.enums;


import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 项目过程状态枚举
 *
 * @author zhachang
 * @since 2025/09/10
 */
@Getter
@AllArgsConstructor
public enum ProjectProcessStatusEnum {

    /**
     * 实施中
     */
    IN_PROGRESS("0", "实施中"),

    /**
     * 实施完成
     */
    IMPLEMENTATION_COMPLETED("1", "实施完成"),

    /**
     * 待结项
     */
    PENDING_CLOSURE("2", "待结项"),

    /**
     * 结项中
     */
    CLOSING("3", "结项中"),

    /**
     * 已结项
     */
    CLOSED("4", "已结项"),
    /**
     * 已驳回
     */
    REJECTED("5", "已驳回");
    /**
     * 状态编码
     */
    private final String code;

    /**
     * 状态描述
     */
    private final String description;

    /**
     * 根据编码获取枚举
     *
     * @param code 状态编码
     * @return 枚举对象
     */
    public static ProjectProcessStatusEnum getByCode(String code) {
        if (code == null) {
            return null;
        }
        for (ProjectProcessStatusEnum status : values()) {
            if (status.getCode().equals(code)) {
                return status;
            }
        }
        return null;
    }

    /**
     * 判断编码是否有效
     *
     * @param code 状态编码
     * @return 是否有效
     */
    public static boolean isValid(String code) {
        return getByCode(code) != null;
    }
}
