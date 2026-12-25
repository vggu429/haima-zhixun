package com.ilive.train.domain.dto;

import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;

/**
 * 导师工作量月报表导出DTO
 * @author somnuscy
 * @since 2026/06/15
 */
@Data
public class ReportTeacherWorkloadMonthlyExportDTO implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 导师姓名
     */
    @ExcelProperty(value = "导师姓名", index = 0)
    private String teacherName;

    /**
     * 所属学院名称
     */
    @ExcelProperty(value = "所属学院", index = 1)
    private String collegeName;

    /**
     * 项目名称
     */
    @ExcelProperty(value = "项目名称", index = 2)
    private String projectName;

    /**
     * 月份（格式：YYYY-MM，如：2026-04）
     */
    @ExcelProperty(value = "月份", index = 3)
    private String workMonth;

    /**
     * 所带学生总数
     */
    @ExcelProperty(value = "所带学生数", index = 4)
    private Integer totalStudents;

    /**
     * 月签到总人次
     */
    @ExcelProperty(value = "签周签到总人次", index = 5)
    private Integer monthlySigninCount;

    /**
     * 导师工作量（人天）
     */
    @ExcelProperty(value = "导师工作量（人天）", index = 6)
    private BigDecimal workloadDays;

}
