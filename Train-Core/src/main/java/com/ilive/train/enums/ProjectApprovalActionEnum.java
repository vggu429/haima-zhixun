package com.ilive.train.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * @desc: 项目立项审批操作类型枚举
 * @author: system
 * @date：2026/4/20
 */
@Getter
@AllArgsConstructor
public enum ProjectApprovalActionEnum {

    /**
     * 同意立项
     */
    APPROVE(1, "同意立项", "1"),

    /**
     * 驳回修改
     */
    REJECT_MODIFY(2, "驳回修改", "2"),

    /**
     * 拒绝立项
     */
    REJECT(3, "拒绝立项", "3");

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
    public static ProjectApprovalActionEnum getByCode(Integer code) {
        if (code == null) {
            return null;
        }
        for (ProjectApprovalActionEnum enumItem : values()) {
            if (enumItem.getCode().equals(code)) {
                return enumItem;
            }
        }
        return null;
    }
}
