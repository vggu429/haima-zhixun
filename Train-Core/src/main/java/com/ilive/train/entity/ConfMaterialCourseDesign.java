package com.ilive.train.entity;

import lombok.*;
import lombok.experimental.SuperBuilder;
import com.baomidou.mybatisplus.annotation.*;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import com.ilive.common.core.domain.BaseEntity;

import java.time.LocalDate;

/**
 * 项目课程化设计表实体
 * @author zhachang
 * @since 2026/04/20
 */
@Data
@EqualsAndHashCode(callSuper = true)
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
@TableName("conf_material_course_design")
@ApiModel(value = "ConfMaterialCourseDesign实体对象", description = "项目课程化设计表")
public class ConfMaterialCourseDesign extends BaseEntity {

    private static final long serialVersionUID = 1L;

    /**
    * 主键ID
    */
    @ApiModelProperty("主键ID")
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;
    /**
    * 所属项目ID
    */
    @ApiModelProperty("所属项目ID")
    @TableField("material_id")
    private Long materialId;
    /**
    * 课程编号，与教务系统课程关联
    */
    @ApiModelProperty("课程编号，与教务系统课程关联")
    @TableField("course_code")
    private String courseCode;
    /**
    * 课程名称
    */
    @ApiModelProperty("课程名称")
    @TableField("course_name")
    private String courseName;
    /**
    * 交付标准，描述这个项目验收通过的条件，功能、界面、性能等
    */
    @ApiModelProperty("交付标准，描述这个项目验收通过的条件，功能、界面、性能等")
    @TableField("delivery_standard")
    private String deliveryStandard;
    /**
    * 实施周期，如：90天
    */
    @ApiModelProperty("实施周期，如：90天")
    @TableField("implementation_period")
    private String implementationPeriod;
    /**
    * 教师配备（单位：个），如：3
    */
    @ApiModelProperty("教师配备（单位：个），如：3")
    @TableField("teacher_allocation")
    private String teacherAllocation;
    /**
    * 入项学生数（单位：个），如：50
    */
    @ApiModelProperty("入项学生数（单位：个），如：50")
    @TableField("student_enrollment")
    private Integer studentEnrollment;
    /**
    * 学生准入标准，描述对准入学生的要求，比如学生的专业等
    */
    @ApiModelProperty("学生准入标准，描述对准入学生的要求，比如学生的专业等")
    @TableField("student_admission_criteria")
    private String studentAdmissionCriteria;
    /**
    * 项目训练目标，掌握XX技能和方法，了解XX知识点
    */
    @ApiModelProperty("项目训练目标，掌握XX技能和方法，了解XX知识点")
    @TableField("training_objectives")
    private String trainingObjectives;
    /**
    * 学分，如：3
    */
    @ApiModelProperty("学分，如：3")
    @TableField("credit_hours")
    private Integer creditHours;
    /**
    * 场地需求，设备场地的类型、数量
    */
    @ApiModelProperty("场地需求，设备场地的类型、数量")
    @TableField("site_requirements")
    private String siteRequirements;
    /**
    * 预计成效，如：完成项目上线交付，实现项目收入100万
    */
    @ApiModelProperty("预计成效，如：完成项目上线交付，实现项目收入100万")
    @TableField("expected_outcomes")
    private String expectedOutcomes;
    /**
    * 预计风险，描述项目在教学执行、环境条件、合作关系、技术门槛时间安排等方面可能存在的风险
    */
    @ApiModelProperty("预计风险，描述项目在教学执行、环境条件、合作关系、技术门槛时间安排等方面可能存在的风险")
    @TableField("expected_risks")
    private String expectedRisks;
    /**
    * 审核状态，字典：未提交、审批中、审批通过、审批拒绝
    */
    @ApiModelProperty("审核状态，字典：未提交、审批中、审批通过、审批拒绝")
    @TableField("review_status")
    private String reviewStatus;
    /**
    * 过程记录
    */
    @ApiModelProperty("过程记录")
    @TableField("process_records")
    private String processRecords;
    /**
    * 备注
    */
    @ApiModelProperty("备注")
    @TableField("remark")
    private String remark;
    /**
    * 数据权限编码
    */
    @ApiModelProperty("数据权限编码")
    @TableField("org_code")
    private String orgCode;
    /**
    * 权限机构名称
    */
    @ApiModelProperty("权限机构名称")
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
     * 实施开始时间
     */
    @ApiModelProperty("实施开始时间")
    @TableField("implementation_start_date")
    private LocalDate implementationStartDate;

    /**
     * 实施结束时间
     */
    @ApiModelProperty("实施结束时间")
    @TableField("implementation_end_date")
    private LocalDate implementationEndDate;


    /**
     * 参与专业名称，如：软件工程、数字媒体
     */
    @ApiModelProperty("参与专业名称，如：软件工程、数字媒体")
    @TableField("participating_major_name")
    private String participatingMajorName;

    /**
     * 参与学院名称，如：软件学院
     */
    @ApiModelProperty("参与学院名称，如：软件学院")
    @TableField("participating_college_name")
    private String participatingCollegeName;

    /**
     * 参与专业id
     */
    @ApiModelProperty("参与专业id")
    @TableField("participating_major_id")
    private Long participatingMajorId;

    /**
     * 参与学院id
     */
    @ApiModelProperty("参与学院id")
    @TableField("participating_college_id")
    private Long participatingCollegeId;

    /**
     * 项目周数
     */
    @ApiModelProperty("项目周数")
    @TableField("project_week")
    private Integer projectWeek;

    /**
     * 交付成果物
     */
    @ApiModelProperty("交付成果物")
    @TableField("delivery_remark")
    private String deliveryRemark;
}
