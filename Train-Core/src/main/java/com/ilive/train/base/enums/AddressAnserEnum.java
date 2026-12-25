package com.ilive.train.base.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;
import org.springframework.util.ObjectUtils;

@Getter
@AllArgsConstructor
public enum AddressAnserEnum {

    A1("A1" , "北京市"),
    A2("A2" , "天津市"),
    A3("A3" , "上海市"),
    A4("A4" , "重庆市"),
    A5("A5" , "香港特别行政区"),
    A6("A6" , "澳门特别行政区"),
    A7("A7" , "内蒙古自治区"),
    A8("A8" , "广西壮族自治区"),
    A9("A9" , "西藏自治区"),
    A10("A10" , "宁夏回族自治区"),
    A11("A11" , "新疆维吾尔自治区"),
    A12("A12" , "河北省"),
    A13("A13" , "山西省"),
    A14("A14" , "辽宁省"),
    A15("A15" , "吉林省"),
    A16("A16" , "黑龙江省"),
    A17("A17" , "江苏省"),
    A18("A18" , "浙江省"),
    A19("A19" , "安徽省"),
    A20("A20" , "福建省"),
    A21("A21" , "江西省"),
    A22("A22" , "山东省"),
    A23("A23" , "河南省"),
    A24("A24" , "湖北省"),
    A25("A25" , "湖南省"),
    A26("A26" , "广东省"),
    A27("A27" , "海南省"),
    A28("A28" , "四川省"),
    A29("A29" , "贵州省"),
    A30("A30" , "云南省"),
    A31("A31" , "陕西省"),
    A32("A32" , "甘肃省"),
    A33("A33" , "青海省"),
    A34("A34" , "台湾省"),

    ;

    /**
     * 编码
     */
    private String code;

    /**
     * 描述
     */
    private String addressName;

    public static String getAddressName(String code) {
        if (ObjectUtils.isEmpty(code)) return null;
        for (AddressAnserEnum anserEnum : AddressAnserEnum.values()) {
            if (code.equals(anserEnum.getCode())) {
                return anserEnum.getAddressName();
            }
        }
        return null;
    }
}
