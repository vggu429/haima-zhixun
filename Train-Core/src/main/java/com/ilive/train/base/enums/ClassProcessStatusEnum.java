package com.ilive.train.base.enums;

import java.util.Arrays;
import java.util.List;

/**
 *
 * 班级任务审核状态
 */
public enum ClassProcessStatusEnum {
    DRAFT("draft", "未发布"),
    RUNNING("running", "进行中"),
    PENDING_REVIEW("pending_review", "待评分"),
    PENDING_CLOSE("pending_close", "待结项"),
    END("end", "已归档"),
    REJECT("reject", "归档退回"),
    COMPLETED("completed", "已结项");

    private String code;
    private String name;

    ClassProcessStatusEnum(String code, String name) {
        this.code = code;
        this.name = name;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    // 根据code获取枚举
    public static ClassProcessStatusEnum fromCode(String code) {
        for (ClassProcessStatusEnum status : values()) {
            if (status.code.equals(code)) {
                return status;
            }
        }
        return null;
    }

    /**
     * 获取进行中状态的code列表
     * 包括：进行中、待评分、待结项
     * @return 进行中状态的code集合
     */
    public static List<String> getOngoingStatusCodes() {
        return Arrays.asList(
            ClassProcessStatusEnum.DRAFT.getCode(),        // "running"
            ClassProcessStatusEnum.RUNNING.getCode(),        // "running"
            ClassProcessStatusEnum.PENDING_REVIEW.getCode(), // "pending_review"
            ClassProcessStatusEnum.PENDING_CLOSE.getCode()   // "pending_close"
        );
    }
}
