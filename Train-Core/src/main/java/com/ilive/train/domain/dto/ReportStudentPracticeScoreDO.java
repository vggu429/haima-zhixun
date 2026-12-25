package com.ilive.train.domain.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.*;
import java.io.Serializable;

/**
 * 报表-学生实战成绩主表
 * @author somnuscy
 * @since 2026/06/15
 */
@Data
@ApiModel(value = "ReportStudentPracticeScore数据对象", description = "报表-学生实战成绩主表")
public class ReportStudentPracticeScoreDO implements Serializable {

    private  static final long serialVersionUID = 1L;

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
    @ApiModelProperty("学年，如：2025-2026")
    private String academicYear;
    /**
     * 学期，如：第1学期/第2学期
     */
    @ApiModelProperty("学期，如：第1学期/第2学期")
    private String semester;
    /**
     * 完整学年学期，如：2025-2026学年 第1学期
     */
    @ApiModelProperty("完整学年学期，如：2025-2026学年 第1学期")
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
    @ApiModelProperty("导师类型：校内导师/企业导师")
    private String teacherType;
    /**
     * 导师工号
     */
    @ApiModelProperty("导师工号")
    private String teacherWorkNo;
    /**
     * 组织编码
     */
    @ApiModelProperty("组织编码")
    private String orgCode;
    /**
     * 组织名称
     */
    @ApiModelProperty("组织名称")
    private String orgName;
    /**
     * 租户ID
     */
    @ApiModelProperty("租户ID")
    private Long saasId;
    /**
     * 平台编码
     */
    @ApiModelProperty("平台编码")
    private String platformCode;

}
