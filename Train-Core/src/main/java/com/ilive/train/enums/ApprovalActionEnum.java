package com.ilive.train.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * @desc: 审批操作类型枚举
 * @author: system
 * @date：2026/4/20
 */
@Getter
@AllArgsConstructor
public enum ApprovalActionEnum {

    /**
     * 同意
     */
    APPROVE(1, "同意", "1"),

    /**
     * 驳回
     */
    REJECT(2, "驳回", "2");


    /**
     * 操作类型编码
     */
    private Integer code;

    /**
     * 操作类型名称
     */
    private String name;

    /**
     * 审批状态值
     */
    private String status;

    /**
     * 根据操作类型编码获取枚举
     *
     * @param code 操作类型编码
     * @return 枚举对象
     */
    public static ApprovalActionEnum getByCode(Integer code) {
        if (code == null) {
            return null;
        }
        for (ApprovalActionEnum enumItem : values()) {
            if (enumItem.getCode().equals(code)) {
                return enumItem;
            }
        }
        return null;
    }
}
