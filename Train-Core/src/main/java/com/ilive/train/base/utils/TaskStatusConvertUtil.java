package com.ilive.train.base.utils;

import com.ilive.train.enums.ProjectProcessStatusEnum;

/**
 * 任务状态转换工具类
 * <p>
 * 提供 taskStatus 到 processStatus 的转换功能
 * </p>
 *
 * @author System
 * @since 1.0.0
 */
public class TaskStatusConvertUtil {

    /**
     * 将 taskStatus 转换为 processStatus
     * <p>
     * 转换规则：
     * - "0" (未开始) -> "NOT_CLOSED" (除了已结项之外的所有状态)
     * - "1" (进行中) -> "4" (已结项)
     * - "2" (已结束) -> "4" (已结项)
     * </p>
     *
     * @param taskStatus 任务状态码 ("0":未开始, "1":进行中, "2":已结束)
     * @return processStatus 流程状态码，如果 taskStatus 为空或无效则返回 null
     */
    public static String convertToProcessStatus(String taskStatus) {
        if (taskStatus == null || taskStatus.isEmpty()) {
            return null;
        }

        switch (taskStatus) {
            case "0":
                // 0表示除了已结项之外的所有状态，使用特殊标记
                return "NOT_CLOSED";
            case "1":
            case "2":
                // 1和2都表示已结项
                return ProjectProcessStatusEnum.CLOSED.getCode();
            default:
                // 未知状态，直接返回原值
                return taskStatus;
        }
    }

    /**
     * 判断 taskStatus 是否需要转换为特殊的 "NOT_CLOSED" 标记
     *
     * @param taskStatus 任务状态码
     * @return true 如果需要转换为 NOT_CLOSED，否则 false
     */
    public static boolean isNotClosedStatus(String taskStatus) {
        return "0".equals(taskStatus);
    }

    /**
     * 判断 taskStatus 是否表示已结项状态
     *
     * @param taskStatus 任务状态码
     * @return true 如果表示已结项，否则 false
     */
    public static boolean isClosedStatus(String taskStatus) {
        return "1".equals(taskStatus) || "2".equals(taskStatus);
    }
}
