package com.ilive.train.domain.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.*;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * 实战工作量周报表
 * @author somnuscy
 * @since 2026/06/15
 */
@Data
@ApiModel(value = "ReportTeacherWorkloadWeekly数据对象", description = "实战工作量周报表")
public class ReportTeacherWorkloadWeeklyDO implements Serializable {

    private  static final long serialVersionUID = 1L;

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
     * 所属学院ID
     */
    @ApiModelProperty("所属学院ID")
    private Long collegeId;
    /**
     * 所属学院名称
     */
    @ApiModelProperty("所属学院名称")
    private String collegeName;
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
     * 周次（如：15表示第15周）
     */
    @ApiModelProperty("周次（如：15表示第15周）")
    private Integer weekNumber;
    /**
     * 日期范围开始（如：2026-04-01）
     */
    @ApiModelProperty("日期范围开始（如：2026-04-01）")
    private LocalDate startDate;
    /**
     * 日期范围结束（如：2026-04-07）
     */
    @ApiModelProperty("日期范围结束（如：2026-04-07）")
    private LocalDate endDate;
    /**
     * 所带学生总数
     */
    @ApiModelProperty("所带学生总数")
    private Integer totalStudents;
    /**
     * 周签到总人次
     */
    @ApiModelProperty("周签到总人次")
    private Integer weeklySigninCount;
    /**
     * 导师周工作量（人天）
     */
    @ApiModelProperty("导师周工作量（人天）")
    private BigDecimal workloadDays;
    /**
     * 备注
     */
    @ApiModelProperty("备注")
    private String remark;
    /**
     * 数据权限编码
     */
    @ApiModelProperty("数据权限编码")
    private String orgCode;
    /**
     * 权限机构名称
     */
    @ApiModelProperty("权限机构名称")
    private String orgName;
    /**
     * 租户ID
     */
    @ApiModelProperty("租户ID")
    private Long saasId;
    /**
     * 逻辑平台编码
     */
    @ApiModelProperty("逻辑平台编码")
    private String platformCode;

}
