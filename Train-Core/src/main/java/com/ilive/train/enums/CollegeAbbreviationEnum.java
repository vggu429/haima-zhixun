package com.ilive.train.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 学院简称枚举（orgCode -> 学院简称映射）
 *
 * @author zhachang
 * @since 2026/09/07
 */
@Getter
@AllArgsConstructor
public enum CollegeAbbreviationEnum {

    /**
     * 数字艺术与智能传媒学院
     */
    SMY("001001001016", "SMY", "数字艺术与智能传媒学院"),

    /**
     * 智能制造与智能装备学院
     */
    ZZY("001001001017", "ZZY", "智能制造与智能装备学院"),

    /**
     * 智慧城市与数字孪生学院
     */
    ZCY("001001001018", "ZCY", "智慧城市与数字孪生学院"),

    /**
     * 数字经济与新媒体学院
     */
    SJY("001001001019", "SJY", "数字经济与新媒体学院"),

    /**
     * 人工智能与计算机学院
     */
    ZJY("001001001020", "ZJY", "人工智能与计算机学院");

    /**
     * 机构编码
     */
    private String orgCode;

    /**
     * 学院简称
     */
    private String abbreviation;

    /**
     * 学院全称
     */
    private String collegeName;

    /**
     * 根据orgCode获取枚举
     *
     * @param orgCode 机构编码
     * @return 枚举对象，未找到返回null
     */
    public static CollegeAbbreviationEnum getByOrgCode(String orgCode) {
        if (orgCode == null) {
            return null;
        }
        for (CollegeAbbreviationEnum item : values()) {
            if (item.getOrgCode().equals(orgCode)) {
                return item;
            }
        }
        return null;
    }

    /**
     * 根据orgCode获取学院简称
     *
     * @param orgCode 机构编码
     * @return 学院简称，未找到返回null
     */
    public static String getAbbreviationByOrgCode(String orgCode) {
        CollegeAbbreviationEnum item = getByOrgCode(orgCode);
        return item != null ? item.getAbbreviation() : null;
    }
}
