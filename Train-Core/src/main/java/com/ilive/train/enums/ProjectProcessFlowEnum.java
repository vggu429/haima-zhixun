package com.ilive.train.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 项目流程阶段枚举
 * @author zhachang
 * @since 2026/08/10
 */
@Getter
@AllArgsConstructor
public enum ProjectProcessFlowEnum {

    /**
     * 资源建设阶段
     */
    RESOURCE_BUILD("RESOURCE", "建设中", "资源建设", 4),

    /**
     * 教学安排阶段
     */
    TEACHING_ARRANGEMENT("ARRANGE", "待安排", "教学安排", 3),

    /**
     * 项目教学阶段
     */
    PROJECT_TEACHING("TEACHING", "进行中", "项目教学", 2),

    /**
     * 项目结项阶段
     */
    PROJECT_CLOSING("CLOSING", "待结项", "项目结项", 1),

    /**
     * 任务归档阶段
     */
    TASK_ARCHIVING("ARCHIVING", "已结项", "任务归档", 0);

    /**
     * 阶段编码
     */
    private final String code;

    /**
     * 阶段名称
     */
    private final String name;

    /**
     * 阶段描述
     */
    private final String description;

    /**
     * 排序值（数值越大越靠前）
     */
    private final Integer sortOrder;

    /**
     * 根据编码获取枚举
     * @param code 阶段编码
     * @return 对应的枚举，如果不存在则返回null
     */
    public static ProjectProcessFlowEnum getByCode(String code) {
        if (code == null || code.isEmpty()) {
            return null;
        }
        for (ProjectProcessFlowEnum e : values()) {
            if (e.getCode().equals(code)) {
                return e;
            }
        }
        return null;
    }

}
