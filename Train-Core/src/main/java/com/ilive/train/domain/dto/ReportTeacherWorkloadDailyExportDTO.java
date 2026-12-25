package com.ilive.train.domain.dto;

import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;

/**
 * 实战工作量日报表Excel导出对象
 */
@Data
public class ReportTeacherWorkloadDailyExportDTO implements Serializable {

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
     * 工作日期
     */
    @ExcelProperty(value = "日期", index = 3)
    private String workDate;

    /**
     * 所带学生总数
     */
    @ExcelProperty(value = "所带学生数", index = 4)
    private Integer totalStudents;

    /**
     * 签到学生数
     */
    @ExcelProperty(value = "签到学生数", index = 5)
    private Integer signedStudents;

    /**
     * 导师工作量（人天）
     */
    @ExcelProperty(value = "导师工作量（人天）", index = 6)
    private BigDecimal workloadDays;

}
