package com.ilive.train.base.enums;

import lombok.Getter;

import java.util.ArrayList;
import java.util.List;

/**
 * 流程状态枚举
 * <p>
 * 定义业务流程的各个状态阶段，用于跟踪和管理流程的执行情况
 * </p>
 *
 * @author YourName
 * @since 1.0.0
 */
@Getter
public enum ProcessStatusEnum {

    /**
     * 未开始 - 流程尚未启动
     */
    NOT_STARTED("0", "未开始", "流程尚未开始执行"),

    /**
     * 进行中 - 流程正在执行过程中
     */
    IN_PROGRESS("1", "进行中", "流程正在执行中"),

    /**
     * 待评阅 - 流程已完成等待评审
     */
    PENDING_REVIEW("2", "待评阅", "流程已完成，等待评审"),

    /**
     * 未通过 - 流程评审未通过
     */
    NOT_PASSED("3", "未通过", "流程评审未通过"),

    /**
     * 已完成 - 流程成功结束
     */
    COMPLETED("4", "已完成", "流程已成功完成"),

    /**
     * 已取消 - 流程被主动取消
     */
    CANCELLED("-1", "已取消", "流程已被取消");

    /**
     * 状态码，用于数据库存储和系统间通信
     */
    private final String code;

    /**
     * 状态显示名称，用于前端界面展示
     */
    private final String displayName;

    /**
     * 状态详细描述，用于帮助用户理解状态含义
     */
    private final String description;

    /**
     * 构造函数
     */
    ProcessStatusEnum(String code, String displayName, String description) {
        this.code = code;
        this.displayName = displayName;
        this.description = description;
    }

    public String getCode() {
        return code;
    }

    public String getDisplayName() {
        return displayName;
    }

    public String getDescription() {
        return description;
    }

    /**
     * 获取完整的状态信息字符串
     *
     * @return 格式化后的状态信息：code - displayName (description)
     */
    @Override
    public String toString() {
        return String.format("%s - %s (%s)", this.code, this.displayName, this.description);
    }

    /**
     * 根据状态码获取对应的枚举实例
     *
     * @param code 状态码
     * @return 对应的ProcessStatusEnum枚举实例
     * @throws IllegalArgumentException 当找不到匹配的状态码时抛出异常
     */
    public static ProcessStatusEnum fromCode(String code) {
        for (ProcessStatusEnum status : ProcessStatusEnum.values()) {
            if (status.code.equals(code)) {
                return status;
            }
        }
        throw new IllegalArgumentException("未找到匹配的状态码: " + code);
    }

    /**
     * 获取所有流程状态的列表
     *
     * @return 包含所有ProcessStatusEnum实例的List
     */
    public static List<ProcessStatusEnum> getAllStatusList() {
        List<ProcessStatusEnum> statusList = new ArrayList<>();
        for (ProcessStatusEnum status : ProcessStatusEnum.values()) {
            statusList.add(status);
        }
        return statusList;
    }

    /**
     * 获取所有流程状态信息的列表（转换为DTO对象）
     *
     * @return 包含状态码、显示名称和描述的Map列表
     */
    public static List<ProcessStatusInfo> getAllStatusInfoList() {
        List<ProcessStatusInfo> infoList = new ArrayList<>();
        for (ProcessStatusEnum status : ProcessStatusEnum.values()) {
            infoList.add(new ProcessStatusInfo(status.code, status.displayName, status.description));
        }
        return infoList;
    }

    /**
     * 获取活跃状态列表（未开始、进行中、待评阅）
     *
     * @return 活跃状态的列表
     */
    public static List<ProcessStatusEnum> getActiveStatusList() {
        List<ProcessStatusEnum> activeList = new ArrayList<>();
        for (ProcessStatusEnum status : ProcessStatusEnum.values()) {
            if (status.isActive()) {
                activeList.add(status);
            }
        }
        return activeList;
    }

    /**
     * 获取结束状态列表（已完成、未通过、已取消）
     *
     * @return 结束状态的列表
     */
    public static List<ProcessStatusEnum> getFinishedStatusList() {
        List<ProcessStatusEnum> finishedList = new ArrayList<>();
        for (ProcessStatusEnum status : ProcessStatusEnum.values()) {
            if (status.isFinished()) {
                finishedList.add(status);
            }
        }
        return finishedList;
    }

    /**
     * 获取成功状态列表
     *
     * @return 成功状态的列表
     */
    public static List<ProcessStatusEnum> getSuccessStatusList() {
        List<ProcessStatusEnum> successList = new ArrayList<>();
        for (ProcessStatusEnum status : ProcessStatusEnum.values()) {
            if (status.isSuccess()) {
                successList.add(status);
            }
        }
        return successList;
    }

    /**
     * 获取失败状态列表（未通过、已取消）
     *
     * @return 失败状态的列表
     */
    public static List<ProcessStatusEnum> getFailedStatusList() {
        List<ProcessStatusEnum> failedList = new ArrayList<>();
        for (ProcessStatusEnum status : ProcessStatusEnum.values()) {
            if (status.isFailed()) {
                failedList.add(status);
            }
        }
        return failedList;
    }

    /**
     * 判断流程是否处于活跃状态（未开始、进行中、待评阅）
     *
     * @return true表示流程仍在进行中，false表示已结束
     */
    public boolean isActive() {
        return this == NOT_STARTED || this == IN_PROGRESS || this == PENDING_REVIEW;
    }

    /**
     * 判断流程是否已结束（已完成、未通过、已取消）
     *
     * @return true表示流程已结束，false表示仍在进行中
     */
    public boolean isFinished() {
        return this == COMPLETED || this == NOT_PASSED || this == CANCELLED;
    }

    /**
     * 判断流程是否成功完成
     *
     * @return true表示流程成功完成，false表示未完成或失败
     */
    public boolean isSuccess() {
        return this == COMPLETED;
    }

    /**
     * 判断流程是否失败（未通过或已取消）
     *
     * @return true表示流程失败，false表示成功或进行中
     */
    public boolean isFailed() {
        return this == NOT_PASSED || this == CANCELLED;
    }

    /**
     * 流程状态信息DTO类
     */
    @Getter
    public static class ProcessStatusInfo {
        private final String code;
        private final String displayName;
        private final String description;

        public ProcessStatusInfo(String code, String displayName, String description) {
            this.code = code;
            this.displayName = displayName;
            this.description = description;
        }
    }
}
