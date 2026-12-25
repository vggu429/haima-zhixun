package com.ilive.train.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 项目类型枚举（materialType -> 项目编号类型代码映射）
 *
 * @author zhachang
 * @since 2026/09/07
 */
@Getter
@AllArgsConstructor
public enum ProjectTypeEnum {

    /**
     * 当前项目
     */
    CURRENT("1", "DQ", "当前项目"),

    /**
     * 历史项目
     */
    HISTORY("2", "LS", "历史项目"),

    /**
     * 仿真项目
     */
    SIMULATION("3", "FZ", "仿真项目");

    /**
     * 项目类型编码（materialType字段值）
     */
    private String code;

    /**
     * 项目编号中的类型代码
     */
    private String typeCode;

    /**
     * 类型描述
     */
    private String description;

    /**
     * 根据materialType获取枚举
     *
     * @param code 项目类型编码
     * @return 枚举对象，未找到返回null
     */
    public static ProjectTypeEnum getByCode(String code) {
        if (code == null) {
            return null;
        }
        for (ProjectTypeEnum item : values()) {
            if (item.getCode().equals(code)) {
                return item;
            }
        }
        return null;
    }

    /**
     * 根据materialType获取项目编号类型代码
     *
     * @param code 项目类型编码
     * @return 类型代码（如DQ、LS、FZ），未找到返回null
     */
    public static String getTypeCodeByCode(String code) {
        ProjectTypeEnum item = getByCode(code);
        return item != null ? item.getTypeCode() : null;
    }
}
