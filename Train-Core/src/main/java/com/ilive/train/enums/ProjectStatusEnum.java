package com.ilive.train.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * @desc: 项目状态枚举
 * @author: system
 * @date：2026/4/17
 */
@Getter
@AllArgsConstructor
public enum ProjectStatusEnum {

    /**
     * 项目申请
     */
    PROJECT_APPLICATION("APPLICATION", "项目申请", "项目申请阶段", 10, "项目申请"),

    /**
     * 课程化设计
     */
    COURSE_DESIGN("DESIGN", "项目设计", "课程化设计阶段", 9, "项目设计"),

    /**
     * 待立项
     */
    PENDING_APPROVAL("PENDING", "校级审核", "等待立项审批", 7, "校级审核"),

    /**
     * 已立项
     */
    APPROVED("APPROVED", "已立项", "项目已立项", 5, "项目安排"),

    /**
     * 实施中
     */
    IN_PROGRESS("ACTIVE", "实施中", "项目实施进行中", 4, "项目实施"),

    /**
     * 待结项
     */
    PENDING_COMPLETION("CLOSING", "结项复审", "等待提交结项申请", 2, "结项复审"),

    /**
     * 结项初审
     */
    YJ_CLOSING("YJCLOSING", "结项初审", "等待提交结项申请", 3, "结项初审"),

    /**
     * 结项中
     */
//    CLOSING("结项审批", "结项审批","结项审批"),
    /**
     * 已结项
     */
    COMPLETED("CLOSED", "已结项", "项目已完成结项", 1, "已结项"),

    /**
     * 项目初审
     */
    INITIAL_REVIEW("REVIEW", "院级审核", "项目初审阶段", 8, "院级审核"),

    /**
     * 拒绝立项
     */
    REJECTED("REJECTED", "拒绝立项", "立项申请被拒绝", 6, "拒绝立项");

    /**
     * 状态编码
     */
    private String code;

    /**
     * 状态名称
     */
    private String name;

    /**
     * 状态注释
     */
    private String remark;

    /**
     * 排序值（数值越大越靠前）
     */
    private Integer sortOrder;

    /**
     * 状态描述
     */
    private String description;

    /**
     * 根据状态编码获取枚举
     *
     * @param code 状态编码
     * @return 枚举对象
     */
    public static ProjectStatusEnum getByCode(String code) {
        if (code == null) {
            return null;
        }
        for (ProjectStatusEnum enumItem : values()) {
            if (enumItem.getCode().equals(code)) {
                return enumItem;
            }
        }
        return null;
    }

    /**
     * 根据状态编码获取状态名称（未找到时返回code本身）
     * @param code 状态编码
     * @return 状态名称
     */
    public static String getNameByCode(String code) {
        ProjectStatusEnum statusEnum = getByCode(code);
        return statusEnum != null ? statusEnum.getName() : code;
    }

}
