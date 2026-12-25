package com.ilive.train.base.enums;

/**
 * 学生人员变更类型枚举
 * @author somnuscy
 * @since 2026/08/31
 */
public enum StudentChangeTypeEnum {

    /**
     * 入项
     */
    ENTER("1", "入项"),

    /**
     * 离项
     */
    LEAVE("0", "离项");

    private final String code;
    private final String description;

    StudentChangeTypeEnum(String code, String description) {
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
    public static StudentChangeTypeEnum fromCode(String code) {
        if (code == null) {
            return null;
        }
        for (StudentChangeTypeEnum type : StudentChangeTypeEnum.values()) {
            if (type.getCode().equals(code)) {
                return type;
            }
        }
        return null;
    }
}
