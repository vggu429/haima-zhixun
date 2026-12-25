package com.ilive.train.entity;

import lombok.*;
import lombok.experimental.SuperBuilder;
import com.baomidou.mybatisplus.annotation.*;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import com.ilive.common.core.domain.BaseEntity;

import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * 项目实施周报统计实体
 * @author somnuscy
 * @since 2026/07/09
 */
@Data
@EqualsAndHashCode(callSuper = true)
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
@TableName("report_material_weekly_workload")
@ApiModel(value = "ReportMaterialWeeklyWorkload实体对象", description = "项目实施周报统计")
public class ReportMaterialWeeklyWorkload extends BaseEntity {

    private static final long serialVersionUID = 1L;

    /**
    * 主键ID
    */
    @ApiModelProperty("主键ID")
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;
    /**
    * 序号
    */
    @ApiModelProperty("序号")
    @TableField("serial_number")
    private Integer serialNumber;
    /**
    * 场地安排
    */
    @ApiModelProperty("场地安排")
    @TableField("room")
    private String room;
    /**
    * 岗位制教学机构
    */
    @ApiModelProperty("岗位制教学机构")
    @TableField("teaching_institution")
    private String teachingInstitution;
    /**
    * 实战项目名称
    */
    @ApiModelProperty("实战项目名称")
    @TableField("material_name")
    private String materialName;
    /**
    * 所属实战项目ID
    */
    @ApiModelProperty("所属实战项目ID")
    @TableField("material_id")
    private Long materialId;
    /**
    * 项目方向id(对应material表的industry_id)
    */
    @ApiModelProperty("项目方向id(对应material表的industry_id)")
    @TableField("industry_id")
    private Long industryId;
    /**
    * 项目方向名称
    */
    @ApiModelProperty("项目方向名称")
    @TableField("industry_name")
    private String industryName;
    /**
    * 合作企业
    */
    @ApiModelProperty("合作企业")
    @TableField("enterprise_name")
    private String enterpriseName;
    /**
    * 项目开始日
    */
    @ApiModelProperty("项目开始日")
    @TableField("project_start_date")
    private LocalDate projectStartDate;
    /**
    * 对接学院
    */
    @ApiModelProperty("对接学院")
    @TableField("supervisor_college")
    private String supervisorCollege;
    /**
    * 本周学生数
    */
    @ApiModelProperty("本周学生数")
    @TableField("student_count")
    private Integer studentCount;
    /**
    * 本周教师数
    */
    @ApiModelProperty("本周教师数")
    @TableField("teacher_count")
    private Integer teacherCount;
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
    * 统计时段-开始日期
    */
    @ApiModelProperty("统计时段-开始日期")
    @TableField("statistic_period_start")
    private LocalDate statisticPeriodStart;
    /**
    * 统计时段-周数
    */
    @ApiModelProperty("统计时段-周数")
    @TableField("statistic_week")
    private Long statisticWeek;
    /**
    * 数据截止时间
    */
    @ApiModelProperty("数据截止时间")
    @TableField("data_cutoff_time")
    private LocalDateTime dataCutoffTime;
    /**
    * 数据权限编码
    */
    @ApiModelProperty("数据权限编码")
    @TableField("org_code")
    private String orgCode;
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
    * 学期名称
    */
    @ApiModelProperty("学期名称")
    @TableField("semester_name")
    private String semesterName;
    /**
    * 学年学期id
    */
    @ApiModelProperty("学年学期id")
    @TableField("semester_id")
    private Long semesterId;
    /**
    * 学生变动说明
    */
    @ApiModelProperty("学生变动说明")
    @TableField("student_change_remark")
    private String studentChangeRemark;
    /**
    * 导师变动说明
    */
    @ApiModelProperty("导师变动说明")
    @TableField("teacher_change_remark")
    private String teacherChangeRemark;
    /**
    * 项目状态，与conf_project_material的project_status保持一致
    */
    @ApiModelProperty("项目状态，与conf_project_material的project_status保持一致")
    @TableField("project_status")
    private String projectStatus;

}
