package com.ilive.train.domain.dto;

import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;

import java.io.Serializable;

/**
 * 学生实战成绩周报表导出DTO
 * @author somnuscy
 * @since 2026/06/16
 */
@Data
public class StudentPracticeWeekReportExportDTO implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 序号
     */
    @ExcelProperty(value = "序号", index = 0)
    private Integer serialNumber;

    /**
     * 学号
     */
    @ExcelProperty(value = "学号", index = 1)
    private String studentNo;

    /**
     * 姓名
     */
    @ExcelProperty(value = "姓名", index = 2)
    private String studentName;

    /**
     * 导师工号
     */
    @ExcelProperty(value = "导师工号", index = 3)
    private String teacherWorkNo;

    /**
     * 导师姓名
     */
    @ExcelProperty(value = "导师姓名", index = 4)
    private String teacherName;

    // 动态周数列会在运行时通过反射添加
}
