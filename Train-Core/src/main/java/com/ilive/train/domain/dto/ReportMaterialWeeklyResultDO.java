package com.ilive.train.domain.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.*;
import java.io.Serializable;

import java.math.BigDecimal;
import java.time.LocalDate;


/**
 * 结果报表统计表
 * @author somnuscy
 * @since 2026/07/14
 */
@Data
@ApiModel(value = "ReportMaterialWeeklyResult数据对象", description = "结果报表统计表")
public class ReportMaterialWeeklyResultDO implements Serializable {

    private  static final long serialVersionUID = 1L;

    /**
     * 学院名称
     */
    @ApiModelProperty("学院名称")
    private String collegeName;
    /**
     * 年级（如：2023级）
     */
    @ApiModelProperty("年级（如：2023级）")
    private String grade;
    /**
     * 岗位制教学机构名称
     */
    @ApiModelProperty("岗位制教学机构名称")
    private String teachingInstitutionName;
    /**
     * 项目id，conf_project_material的id
     */
    @ApiModelProperty("项目id，conf_project_material的id")
    private Long materialId;
    /**
     * 项目名称
     */
    @ApiModelProperty("项目名称")
    private String projectName;
    /**
     * 项目类型
     */
    @ApiModelProperty("项目类型")
    private String projectType;
    /**
     * 学分
     */
    @ApiModelProperty("学分")
    private BigDecimal credit;
    /**
     * 双师型导师
     */
    @ApiModelProperty("双师型导师")
    private Integer dualTeacherCount;
    /**
     * 双师型项目导师
     */
    @ApiModelProperty("双师型项目导师")
    private Integer dualProjectTeacherCount;
    /**
     * 校聘共用项目导师
     */
    @ApiModelProperty("校聘共用项目导师")
    private Integer sharedTeacherCount;
    /**
     * 企业导师
     */
    @ApiModelProperty("企业导师")
    private Integer enterpriseTeacherCount;
    /**
     * 项目开始学生数
     */
    @ApiModelProperty("项目开始学生数")
    private Integer projectStartStudentCount;
    /**
     * 项目结束时学生数
     */
    @ApiModelProperty("项目结束时学生数")
    private Integer projectEndStudentCount;
    /**
     * 折算学生数
     */
    @ApiModelProperty("折算学生数")
    private BigDecimal convertedStudentCount;
    /**
     * 备注
     */
    @ApiModelProperty("备注")
    private String remark;
    /**
     * 统计时段-开始日期
     */
    @ApiModelProperty("统计时段-开始日期")
    private LocalDate statisticPeriodStart;
    /**
     * 统计时段-结束日期
     */
    @ApiModelProperty("统计时段-结束日期")
    private LocalDate statisticPeriodEnd;
    /**
     * 统计周数
     */
    @ApiModelProperty("统计周数")
    private Long statisticWeek;
    /**
     * 学年学期ID
     */
    @ApiModelProperty("学年学期ID")
    private Long semesterId;
    /**
     * 学期名称
     */
    @ApiModelProperty("学期名称")
    private String semesterName;
    /**
     * 数据权限编码
     */
    @ApiModelProperty("数据权限编码")
    private String orgCode;
    /**
     * 数据权限名称
     */
    @ApiModelProperty("数据权限名称")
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
    /**
     * 数据状态（1:激活，0:禁用）
     */
    @ApiModelProperty("数据状态（1:激活，0:禁用）")
    private String status;
    /**
     * 逻辑删除标记 (0:正常 1:删除)
     */
    @ApiModelProperty("逻辑删除标记 (0:正常 1:删除)")
    private String delFlag;

}
