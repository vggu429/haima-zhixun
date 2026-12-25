package com.ilive.train.entity;

import lombok.*;
import lombok.experimental.SuperBuilder;
import com.baomidou.mybatisplus.annotation.*;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import com.ilive.common.core.domain.BaseEntity;

import java.math.BigDecimal;

/**
 * 实战工作量月报表实体
 * @author somnuscy
 * @since 2026/06/15
 */
@Data
@EqualsAndHashCode(callSuper = true)
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
@TableName("report_teacher_workload_monthly")
@ApiModel(value = "ReportTeacherWorkloadMonthly实体对象", description = "实战工作量月报表")
public class ReportTeacherWorkloadMonthly extends BaseEntity {

    private static final long serialVersionUID = 1L;

    /**
    * 主键ID
    */
    @ApiModelProperty("主键ID")
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;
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
    * 所属学院ID
    */
    @ApiModelProperty("所属学院ID")
    @TableField("college_id")
    private Long collegeId;
    /**
    * 所属学院名称
    */
    @ApiModelProperty("所属学院名称")
    @TableField("college_name")
    private String collegeName;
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
    * 月份（格式：YYYY-MM，如：2026-04）
    */
    @ApiModelProperty("月份（格式：YYYY-MM，如：2026-04）")
    @TableField("work_month")
    private String workMonth;
    /**
    * 所带学生总数
    */
    @ApiModelProperty("所带学生总数")
    @TableField("total_students")
    private Integer totalStudents;
    /**
    * 月签到总人次
    */
    @ApiModelProperty("月签到总人次")
    @TableField("monthly_signin_count")
    private Integer monthlySigninCount;
    /**
    * 导师月工作量（人天）
    */
    @ApiModelProperty("导师月工作量（人天）")
    @TableField("workload_days")
    private BigDecimal workloadDays;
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

}
