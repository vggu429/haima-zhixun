package com.ilive.train.base.utils;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * TaskStatusConvertUtil 单元测试类
 */
class TaskStatusConvertUtilTest {

    @Test
    void testConvertToProcessStatus_NullInput() {
        assertNull(TaskStatusConvertUtil.convertToProcessStatus(null));
    }

    @Test
    void testConvertToProcessStatus_EmptyInput() {
        assertNull(TaskStatusConvertUtil.convertToProcessStatus(""));
    }

    @Test
    void testConvertToProcessStatus_NotStarted() {
        // "0" (未开始) -> "NOT_CLOSED"
        assertEquals("NOT_CLOSED", TaskStatusConvertUtil.convertToProcessStatus("0"));
    }

    @Test
    void testConvertToProcessStatus_InProgress() {
        // "1" (进行中) -> "4" (已结项)
        assertEquals("4", TaskStatusConvertUtil.convertToProcessStatus("1"));
    }

    @Test
    void testConvertToProcessStatus_Ended() {
        // "2" (已结束) -> "4" (已结项)
        assertEquals("4", TaskStatusConvertUtil.convertToProcessStatus("2"));
    }

    @Test
    void testConvertToProcessStatus_UnknownValue() {
        // 未知状态直接返回原值
        assertEquals("99", TaskStatusConvertUtil.convertToProcessStatus("99"));
    }

    @Test
    void testIsNotClosedStatus() {
        assertTrue(TaskStatusConvertUtil.isNotClosedStatus("0"));
        assertFalse(TaskStatusConvertUtil.isNotClosedStatus("1"));
        assertFalse(TaskStatusConvertUtil.isNotClosedStatus("2"));
        assertFalse(TaskStatusConvertUtil.isNotClosedStatus(null));
    }

    @Test
    void testIsClosedStatus() {
        assertFalse(TaskStatusConvertUtil.isClosedStatus("0"));
        assertTrue(TaskStatusConvertUtil.isClosedStatus("1"));
        assertTrue(TaskStatusConvertUtil.isClosedStatus("2"));
        assertFalse(TaskStatusConvertUtil.isClosedStatus(null));
    }
}
