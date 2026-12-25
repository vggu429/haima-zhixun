package com.ilive.train.domain.dto;

import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;

/**
 * 实战工作量周报表Excel导出对象
 */
@Data
public class ReportTeacherWorkloadWeeklyExportDTO implements Serializable {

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
     * 周次
     */
    @ExcelProperty(value = "周次", index = 3)
    private Integer weekNumber;

    /**
     * 日期范围
     */
    @ExcelProperty(value = "日期范围", index = 4)
    private String dateRange;

    /**
     * 所带学生总数
     */
    @ExcelProperty(value = "所带学生数", index = 5)
    private Integer totalStudents;

    /**
     * 签周到总人次
     */
    @ExcelProperty(value = "签周到总人次", index = 6)
    private Integer weeklySigninCount;

    /**
     * 导师工作量（人天）
     */
    @ExcelProperty(value = "导师工作量（人天）", index = 7)
    private BigDecimal workloadDays;

}
