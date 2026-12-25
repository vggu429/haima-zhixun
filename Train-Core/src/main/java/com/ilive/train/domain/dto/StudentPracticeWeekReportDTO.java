package com.ilive.train.domain.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;
import java.util.List;
import java.util.Map;

/**
 * 学生实战成绩周报表响应对象
 */
@Data
@ApiModel(value = "StudentPracticeWeekReportDTO", description = "学生实战成绩周报表响应")
public class StudentPracticeWeekReportDTO implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主表ID
     */
    @ApiModelProperty("主表ID")
    private Long id;

    /**
     * 项目ID
     */
    @ApiModelProperty("项目ID")
    private Long projectId;

    /**
     * 项目名称
     */
    @ApiModelProperty("项目名称")
    private String projectName;

    /**
     * 学年，如：2025-2026
     */
    @ApiModelProperty("学年")
    private String academicYear;

    /**
     * 学期，如：第1学期/第2学期
     */
    @ApiModelProperty("学期")
    private String semester;

    /**
     * 完整学年学期，如：2025-2026学年 第1学期
     */
    @ApiModelProperty("完整学年学期")
    private String academicSemester;

    /**
     * 学生ID
     */
    @ApiModelProperty("学生ID")
    private Long studentId;

    /**
     * 学号
     */
    @ApiModelProperty("学号")
    private String studentNo;

    /**
     * 学生姓名
     */
    @ApiModelProperty("学生姓名")
    private String studentName;

    /**
     * 导师ID
     */
    @ApiModelProperty("导师ID")
    private Long teacherId;

    /**
     * 导师姓名
     */
    @ApiModelProperty("导师姓名")
    private String teacherName;

    /**
     * 导师类型：校内导师/企业导师
     */
    @ApiModelProperty("导师类型")
    private String teacherType;

    /**
     * 导师工号
     */
    @ApiModelProperty("导师工号")
    private String teacherWorkNo;

    /**
     * 实施开始时间
     */
    @ApiModelProperty("实施开始时间")
    private String implementationStartDate;

    /**
     * 实施结束时间
     */
    @ApiModelProperty("实施结束时间")
    private String implementationEndDate;

    /**
     * 总周数
     */
    @ApiModelProperty("总周数")
    private Integer totalWeeks;

    /**
     * 周成绩明细列表（用于列表展示）
     */
    @ApiModelProperty("周成绩明细列表")
    private List<WeekScoreDetail> weekScores;

    /**
     * 周成绩Map（用于动态表格，key为周次，value为周成绩对象）
     * 例如: {"1": {"weekScore": "85.5", "weekLevel": "良好"}, "2": {...}}
     */
    @ApiModelProperty("周成绩Map，key为周次字符串")
    private Map<String, WeekScoreDetail> weekScoreMap;
}
