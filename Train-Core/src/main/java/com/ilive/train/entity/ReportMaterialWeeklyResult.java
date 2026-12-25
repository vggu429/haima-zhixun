package com.ilive.train.entity;

import lombok.*;
import lombok.experimental.SuperBuilder;
import com.baomidou.mybatisplus.annotation.*;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import com.ilive.common.core.domain.BaseEntity;

import java.math.BigDecimal;
import java.time.LocalDate;


/**
 * 结果报表统计表实体
 * @author somnuscy
 * @since 2026/07/14
 */
@Data
@EqualsAndHashCode(callSuper = true)
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
@TableName("report_material_weekly_result")
@ApiModel(value = "ReportMaterialWeeklyResult实体对象", description = "结果报表统计表")
public class ReportMaterialWeeklyResult extends BaseEntity {

    private static final long serialVersionUID = 1L;

    /**
    * 主键ID
    */
    @ApiModelProperty("主键ID")
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;
    /**
    * 学院名称
    */
    @ApiModelProperty("学院名称")
    @TableField("college_name")
    private String collegeName;
    /**
    * 年级（如：2023级）
    */
    @ApiModelProperty("年级（如：2023级）")
    @TableField("grade")
    private String grade;
    /**
    * 岗位制教学机构名称
    */
    @ApiModelProperty("岗位制教学机构名称")
    @TableField("teaching_institution_name")
    private String teachingInstitutionName;
    /**
    * 项目id，conf_project_material的id
    */
    @ApiModelProperty("项目id，conf_project_material的id")
    @TableField("material_id")
    private Long materialId;
    /**
    * 项目名称
    */
    @ApiModelProperty("项目名称")
    @TableField("project_name")
    private String projectName;
    /**
    * 项目类型
    */
    @ApiModelProperty("项目类型")
    @TableField("project_type")
    private String projectType;
    /**
    * 学分
    */
    @ApiModelProperty("学分")
    @TableField("credit")
    private BigDecimal credit;
    /**
    * 双师型导师
    */
    @ApiModelProperty("双师型导师")
    @TableField("dual_teacher_count")
    private Integer dualTeacherCount;
    /**
    * 双师型项目导师
    */
    @ApiModelProperty("双师型项目导师")
    @TableField("dual_project_teacher_count")
    private Integer dualProjectTeacherCount;
    /**
    * 校聘共用项目导师
    */
    @ApiModelProperty("校聘共用项目导师")
    @TableField("shared_teacher_count")
    private Integer sharedTeacherCount;
    /**
    * 企业导师
    */
    @ApiModelProperty("企业导师")
    @TableField("enterprise_teacher_count")
    private Integer enterpriseTeacherCount;
    /**
    * 项目开始学生数
    */
    @ApiModelProperty("项目开始学生数")
    @TableField("project_start_student_count")
    private Integer projectStartStudentCount;
    /**
    * 项目结束时学生数
    */
    @ApiModelProperty("项目结束时学生数")
    @TableField("project_end_student_count")
    private Integer projectEndStudentCount;
    /**
    * 折算学生数
    */
    @ApiModelProperty("折算学生数")
    @TableField("converted_student_count")
    private BigDecimal convertedStudentCount;
    /**
    * 备注
    */
    @ApiModelProperty("备注")
    @TableField("remark")
    private String remark;
    /**
    * 统计时段-开始日期
    */
    @ApiModelProperty("统计时段-开始日期")
    @TableField("statistic_period_start")
    private LocalDate statisticPeriodStart;
    /**
    * 统计时段-结束日期
    */
    @ApiModelProperty("统计时段-结束日期")
    @TableField("statistic_period_end")
    private LocalDate statisticPeriodEnd;
    /**
    * 统计周数
    */
    @ApiModelProperty("统计周数")
    @TableField("statistic_week")
    private Long statisticWeek;
    /**
    * 学年学期ID
    */
    @ApiModelProperty("学年学期ID")
    @TableField("semester_id")
    private Long semesterId;
    /**
    * 学期名称
    */
    @ApiModelProperty("学期名称")
    @TableField("semester_name")
    private String semesterName;
    /**
    * 数据权限编码
    */
    @ApiModelProperty("数据权限编码")
    @TableField("org_code")
    private String orgCode;
    /**
    * 数据权限名称
    */
    @ApiModelProperty("数据权限名称")
    @TableField("org_name")
    private String orgName;
    /**
    * 租户ID
    */
    @ApiModelProperty("租户ID")
    @TableField(value = "saas_id", fill = FieldFill.INSERT)
    private Long saasId;
    /**
    * 逻辑平台编码
    */
    @ApiModelProperty("逻辑平台编码")
    @TableField(value = "platform_code", fill = FieldFill.INSERT)
    private String platformCode;
    /**
    * 数据状态（1:激活，0:禁用）
    */
    @ApiModelProperty("数据状态（1:激活，0:禁用）")
    @TableField("status")
    private String status;
    /**
    * 逻辑删除标记 (0:正常 1:删除)
    */
    @ApiModelProperty("逻辑删除标记 (0:正常 1:删除)")
    @TableField("del_flag")
    private String delFlag;

}
