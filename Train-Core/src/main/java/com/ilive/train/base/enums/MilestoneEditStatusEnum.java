package com.ilive.train.base.enums;
/**
 * 里程碑编辑标识枚举
 */
public enum MilestoneEditStatusEnum {

    /**
     * 未编辑
     */
    NOT_EDITED("0", "未编辑"),

    /**
     * 已编辑
     */
    EDITED("1", "已编辑"),

    /**
     * 已发布
     */
    PUBLISHED("2", "已发布");

    private final String code;
    private final String description;

    MilestoneEditStatusEnum(String code, String description) {
        this.code = code;
        this.description = description;
    }

    public String getCode() {
        return code;
    }

    public String getDescription() {
        return description;
    }

    /**
     * 根据code获取枚举
     */
    public static MilestoneEditStatusEnum fromCode(String code) {
        if (code == null) {
            return null;
        }
        for (MilestoneEditStatusEnum status : MilestoneEditStatusEnum.values()) {
            if (status.getCode().equals(code)) {
                return status;
            }
        }
        return null;
    }

    /**
     * 判断是否为未编辑状态
     */
    public boolean isNotEdited() {
        return this == NOT_EDITED;
    }

    /**
     * 判断是否为已编辑状态
     */
    public boolean isEdited() {
        return this == EDITED;
    }

    /**
     * 判断是否为已发布状态
     */
    public boolean isPublished() {
        return this == PUBLISHED;
    }

    @Override
    public String toString() {
        return "MilestoneEditStatusEnum{" +
            "code='" + code + '\'' +
            ", description='" + description + '\'' +
            '}';
    }
}

