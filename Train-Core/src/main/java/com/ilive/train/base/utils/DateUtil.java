package com.ilive.train.base.utils;
import java.time.*;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.Date;

/**
 * 日期时间工具类 (基于Java 8+ time API)
 */
public class DateUtil {

    // 常用日期格式
    public static final String YYYY_MM_DD = "yyyy-MM-dd";
    public static final String YYYY_MM_DD_HH_MM_SS = "yyyy-MM-dd HH:mm:ss";
    public static final String YYYYMMDD = "yyyyMMdd";
    public static final String YYYYMMDDHHMMSS = "yyyyMMddHHmmss";

    // 线程安全的格式化器
    private static final DateTimeFormatter FORMATTER_YMD = DateTimeFormatter.ofPattern(YYYY_MM_DD);
    private static final DateTimeFormatter FORMATTER_YMD_HMS = DateTimeFormatter.ofPattern(YYYY_MM_DD_HH_MM_SS);
    private static final DateTimeFormatter FORMATTER_YMD_COMPACT = DateTimeFormatter.ofPattern(YYYYMMDD);
    private static final DateTimeFormatter FORMATTER_YMD_HMS_COMPACT = DateTimeFormatter.ofPattern(YYYYMMDDHHMMSS);

    /**
     * 获取当前日期时间
     */
    public static LocalDateTime now() {
        return LocalDateTime.now();
    }

    /**
     * 获取当前日期
     */
    public static LocalDate today() {
        return LocalDate.now();
    }

    /**
     * LocalDateTime 转换为指定格式字符串
     */
    public static String format(LocalDateTime dateTime, String pattern) {
        if (dateTime == null) return null;
        return dateTime.format(DateTimeFormatter.ofPattern(pattern));
    }

    /**
     * LocalDateTime 转换为 yyyy-MM-dd 格式字符串
     */
    public static String formatYMD(LocalDateTime dateTime) {
        if (dateTime == null) return null;
        return dateTime.format(FORMATTER_YMD);
    }

    /**
     * LocalDateTime 转换为 yyyy-MM-dd HH:mm:ss 格式字符串
     */
    public static String formatYMDHMS(LocalDateTime dateTime) {
        if (dateTime == null) return null;
        return dateTime.format(FORMATTER_YMD_HMS);
    }

    /**
     * 字符串转换为 LocalDateTime
     */
    public static LocalDateTime parse(String dateStr, String pattern) {
        if (dateStr == null || dateStr.isEmpty()) return null;
        return LocalDateTime.parse(dateStr, DateTimeFormatter.ofPattern(pattern));
    }

    /**
     * yyyy-MM-dd 格式字符串转换为 LocalDateTime
     */
    public static LocalDateTime parseYMD(String dateStr) {
        if (dateStr == null || dateStr.isEmpty()) return null;
        return LocalDate.parse(dateStr, FORMATTER_YMD).atStartOfDay();
    }

    /**
     * yyyy-MM-dd HH:mm:ss 格式字符串转换为 LocalDateTime
     */
    public static LocalDateTime parseYMDHMS(String dateStr) {
        if (dateStr == null || dateStr.isEmpty()) return null;
        return LocalDateTime.parse(dateStr, FORMATTER_YMD_HMS);
    }

    /**
     * Date 转换为 LocalDateTime
     */
    public static LocalDateTime dateToLocalDateTime(Date date) {
        if (date == null) return null;
        return date.toInstant().atZone(ZoneId.systemDefault()).toLocalDateTime();
    }

    /**
     * LocalDateTime 转换为 Date
     */
    public static Date localDateTimeToDate(LocalDateTime localDateTime) {
        if (localDateTime == null) return null;
        return Date.from(localDateTime.atZone(ZoneId.systemDefault()).toInstant());
    }

    /**
     * 获取两个日期之间的天数差
     */
    public static long daysBetween(LocalDate startDate, LocalDate endDate) {
        return ChronoUnit.DAYS.between(startDate, endDate);
    }

    /**
     * 获取两个日期时间之间的小时差
     */
    public static long hoursBetween(LocalDateTime startDateTime, LocalDateTime endDateTime) {
        return ChronoUnit.HOURS.between(startDateTime, endDateTime);
    }

    /**
     * 添加天数
     */
    public static LocalDateTime plusDays(LocalDateTime dateTime, long days) {
        if (dateTime == null) return null;
        return dateTime.plusDays(days);
    }

    /**
     * 添加小时
     */
    public static LocalDateTime plusHours(LocalDateTime dateTime, long hours) {
        if (dateTime == null) return null;
        return dateTime.plusHours(hours);
    }

    /**
     * 添加分钟
     */
    public static LocalDateTime plusMinutes(LocalDateTime dateTime, long minutes) {
        if (dateTime == null) return null;
        return dateTime.plusMinutes(minutes);
    }

    /**
     * 判断是否为同一天
     */
    public static boolean isSameDay(LocalDateTime dateTime1, LocalDateTime dateTime2) {
        if (dateTime1 == null || dateTime2 == null) return false;
        return dateTime1.toLocalDate().equals(dateTime2.toLocalDate());
    }

    /**
     * 获取当天开始时间 (00:00:00)
     */
    public static LocalDateTime getStartOfDay(LocalDateTime dateTime) {
        if (dateTime == null) return null;
        return dateTime.toLocalDate().atStartOfDay();
    }

    /**
     * 获取当天结束时间 (23:59:59)
     */
    public static LocalDateTime getEndOfDay(LocalDateTime dateTime) {
        if (dateTime == null) return null;
        return dateTime.toLocalDate().atTime(23, 59, 59);
    }

    /**
     * 比较两个日期时间的大小
     * @return -1: dateTime1 < dateTime2, 0: 相等, 1: dateTime1 > dateTime2
     */
    public static int compare(LocalDateTime dateTime1, LocalDateTime dateTime2) {
        if (dateTime1 == null && dateTime2 == null) return 0;
        if (dateTime1 == null) return -1;
        if (dateTime2 == null) return 1;
        return dateTime1.compareTo(dateTime2);
    }

    /**
     * 判断日期是否在指定范围内
     */
    public static boolean isBetween(LocalDateTime dateTime, LocalDateTime start, LocalDateTime end) {
        if (dateTime == null || start == null || end == null) return false;
        return !dateTime.isBefore(start) && !dateTime.isAfter(end);
    }

    // 测试示例
    public static void main(String[] args) {
        LocalDateTime now = now();
        System.out.println("当前时间: " + formatYMDHMS(now));
        System.out.println("当前日期: " + formatYMD(now));

        // 字符串转换
        String dateStr = "2024-01-15 14:30:25";
        LocalDateTime parsed = parseYMDHMS(dateStr);
        System.out.println("解析结果: " + parsed);

        // 日期计算
        LocalDateTime future = plusDays(now, 7);
        System.out.println("7天后: " + formatYMD(future));

        // 天数差
        long daysDiff = daysBetween(today(), parsed.toLocalDate());
        System.out.println("相差天数: " + daysDiff);
    }
}
