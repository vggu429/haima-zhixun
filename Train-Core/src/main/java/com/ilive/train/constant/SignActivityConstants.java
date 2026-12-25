package com.ilive.train.constant;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/**
 * 签到业务常量。
 */
public final class SignActivityConstants {

    private SignActivityConstants() {
    }

    public static final Integer ACTIVITY_TYPE_SIGN = 1;

    public static final Integer ACTIVITY_STATUS_NOT_STARTED = 0;
    public static final Integer ACTIVITY_STATUS_FINISHED = 1;
    public static final Integer ACTIVITY_STATUS_IN_PROGRESS = 100;

    public static final Integer DETAIL_STATUS_SIGNED = 0;
    public static final Integer DETAIL_STATUS_LATE = 2;
    public static final Integer DETAIL_STATUS_ABSENT = 3;
    public static final Integer DETAIL_STATUS_SICK_LEAVE = 4;
    public static final Integer DETAIL_STATUS_PERSONAL_LEAVE = 5;
    public static final Integer DETAIL_STATUS_LEAVE_EARLY = 6;
    public static final Integer DETAIL_STATUS_OFFICIAL_LEAVE = 7;
    public static final Integer DETAIL_STATUS_TEACHER_SIGN = 8;
    public static final Integer DETAIL_STATUS_UNSIGNED = 100;

    public static final Integer SIGN_TYPE_NORMAL = 1;
    public static final Integer SIGN_TYPE_GESTURE = 2;
    public static final Integer SIGN_TYPE_QRCODE = 3;

    public static final Integer SIGN_SOURCE_NORMAL = 1;
    public static final Integer SIGN_SOURCE_GESTURE = 2;
    public static final Integer SIGN_SOURCE_QRCODE = 3;
    public static final Integer SIGN_SOURCE_TEACHER = 4;

    public static final Byte FLAG_NO = 0;
    public static final Byte FLAG_YES = 1;

    public static final long AGGREGATE_CACHE_TTL_SECONDS = 60L;
    public static final int DEFAULT_QRCODE_REFRESH_SECONDS = 60;

    public static final String AGGREGATE_CACHE_KEY = "train:sign:activity:%s:aggregate";
    public static final String QRCODE_CACHE_KEY = "train:sign:qrcode:%s:%s";
    public static final String ACTIVITY_LOCK_KEY = "train:sign:lock:activity:%s";
    public static final String STUDENT_LOCK_KEY = "train:sign:lock:student:%s:%s";
    public static final String QRCODE_LOCK_KEY = "train:sign:lock:qrcode:%s";
    public static final String SCHEDULER_LOCK_KEY = "train:sign:lock:scheduler:%s";

    private static final Map<Integer, String> DETAIL_STATUS_TEXT;

    static {
        Map<Integer, String> mapping = new HashMap<>();
        mapping.put(DETAIL_STATUS_SIGNED, "已签到");
        mapping.put(DETAIL_STATUS_UNSIGNED, "未签");
        mapping.put(DETAIL_STATUS_LATE, "迟到");
        mapping.put(DETAIL_STATUS_ABSENT, "缺勤");
        mapping.put(DETAIL_STATUS_SICK_LEAVE, "病假");
        mapping.put(DETAIL_STATUS_PERSONAL_LEAVE, "事假");
        mapping.put(DETAIL_STATUS_LEAVE_EARLY, "早退");
        mapping.put(DETAIL_STATUS_OFFICIAL_LEAVE, "公假");
        mapping.put(DETAIL_STATUS_TEACHER_SIGN, "老师代签");
        DETAIL_STATUS_TEXT = Collections.unmodifiableMap(mapping);
    }

    public static String getDetailStatusText(Integer status) {
        return DETAIL_STATUS_TEXT.getOrDefault(status, "未知");
    }
}
