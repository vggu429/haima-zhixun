package com.ilive.train.base.enums;

import java.util.Arrays;
import java.util.List;
import java.util.Objects;

/**
 * 教学项目流程模块枚举
 */
public enum ProcModuleEnum {

    CLZZ("clzz", "实训班级", 1),
    PLAN("plan", "任务计划", 2),
    SCORE("score", "项目评分", 3),
    END("end", "结项", 4);

    private final String code;
    private final String name;
    private final int sort;

    ProcModuleEnum(String code, String name, int sort) {
        this.code = code;
        this.name = name;
        this.sort = sort;
    }

    // getter 方法
    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public int getSort() {
        return sort;
    }

    /**
     * 根据 code 获取枚举值
     */
    public static ProcModuleEnum getByCode(String code) {
        return Arrays.stream(values())
            .filter(e -> Objects.equals(e.code, code))
            .findFirst()
            .orElse(null);
    }

    /**
     * 前端下拉框选项内部类（可选）
     */
    public static class Option {
        private String value;
        private String label;
        private Integer sort;

        public Option(String value, String label, Integer sort) {
            this.value = value;
            this.label = label;
            this.sort = sort;
        }

        // Getters and Setters
        public String getValue() { return value; }
        public void setValue(String value) { this.value = value; }
        public String getLabel() { return label; }
        public void setLabel(String label) { this.label = label; }
        public Integer getSort() { return sort; }
        public void setSort(Integer sort) { this.sort = sort; }
    }
}
