package com.ilive.train.entity;

import lombok.*;
import lombok.experimental.SuperBuilder;
import com.baomidou.mybatisplus.annotation.*;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import com.ilive.common.core.domain.BaseEntity;

/**
 * 报表-学生实战成绩主表实体
 * @author somnuscy
 * @since 2026/06/15
 */
@Data
@EqualsAndHashCode(callSuper = true)
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
@TableName("report_student_practice_score")
@ApiModel(value = "ReportStudentPracticeScore实体对象", description = "报表-学生实战成绩主表")
public class ReportStudentPracticeScore extends BaseEntity {

    private static final long serialVersionUID = 1L;

    /**
    * 主键
    */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;
    /**
    * 项目ID
    */
    @ApiModelProperty("项目ID")
    @TableField("project_id")
    private Long projectId;
    /**
    * 项目名称
    */
    @ApiModelProperty("项目名称")
    @TableField("project_name")
    private String projectName;
    /**
    * 学年，如：2025-2026
    */
    @ApiModelProperty("学年，如：2025-2026")
    @TableField("academic_year")
    private String academicYear;
    /**
    * 学期，如：第1学期/第2学期
    */
    @ApiModelProperty("学期，如：第1学期/第2学期")
    @TableField("semester")
    private String semester;
    /**
    * 完整学年学期，如：2025-2026学年 第1学期
    */
    @ApiModelProperty("完整学年学期，如：2025-2026学年 第1学期")
    @TableField("academic_semester")
    private String academicSemester;
    /**
    * 学生ID
    */
    @ApiModelProperty("学生ID")
    @TableField("student_id")
    private Long studentId;
    /**
    * 学号
    */
    @ApiModelProperty("学号")
    @TableField("student_no")
    private String studentNo;
    /**
    * 学生姓名
    */
    @ApiModelProperty("学生姓名")
    @TableField("student_name")
    private String studentName;
    /**
    * 导师ID
    */
    @ApiModelProperty("导师ID")
    @TableField("teacher_id")
    private Long teacherId;
    /**
    * 导师姓名
    */
    @ApiModelProperty("导师姓名")
    @TableField("teacher_name")
    private String teacherName;
    /**
    * 导师类型：校内导师/企业导师
    */
    @ApiModelProperty("导师类型：校内导师/企业导师")
    @TableField("teacher_type")
    private String teacherType;
    /**
    * 导师工号
    */
    @ApiModelProperty("导师工号")
    @TableField("teacher_work_no")
    private String teacherWorkNo;
    /**
    * 组织编码
    */
    @ApiModelProperty("组织编码")
    @TableField("org_code")
    private String orgCode;
    /**
    * 组织名称
    */
    @ApiModelProperty("组织名称")
    @TableField("org_name")
    private String orgName;
    /**
    * 租户ID
    */
    @ApiModelProperty("租户ID")
    @TableField(value = "saas_id", fill = FieldFill.INSERT)
    private Long saasId;
    /**
    * 平台编码
    */
    @ApiModelProperty("平台编码")
    @TableField(value = "platform_code", fill = FieldFill.INSERT)
    private String platformCode;

}
