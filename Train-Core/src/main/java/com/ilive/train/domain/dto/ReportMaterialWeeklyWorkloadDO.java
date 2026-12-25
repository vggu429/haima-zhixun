package com.ilive.train.domain.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.*;
import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * 项目实施周报统计
 * @author somnuscy
 * @since 2026/07/09
 */
@Data
@ApiModel(value = "ReportMaterialWeeklyWorkload数据对象", description = "项目实施周报统计")
public class ReportMaterialWeeklyWorkloadDO implements Serializable {

    private  static final long serialVersionUID = 1L;

    /**
     * 序号
     */
    @ApiModelProperty("序号")
    private Integer serialNumber;
    /**
     * 场地安排
     */
    @ApiModelProperty("场地安排")
    private String room;
    /**
     * 岗位制教学机构
     */
    @ApiModelProperty("岗位制教学机构")
    private String teachingInstitution;
    /**
     * 实战项目名称
     */
    @ApiModelProperty("实战项目名称")
    private String materialName;
    /**
     * 所属实战项目ID
     */
    @ApiModelProperty("所属实战项目ID")
    private Long materialId;
    /**
     * 项目方向id(对应material表的industry_id)
     */
    @ApiModelProperty("项目方向id(对应material表的industry_id)")
    private Long industryId;
    /**
     * 项目方向名称
     */
    @ApiModelProperty("项目方向名称")
    private String industryName;
    /**
     * 合作企业
     */
    @ApiModelProperty("合作企业")
    private String enterpriseName;
    /**
     * 项目开始日
     */
    @ApiModelProperty("项目开始日")
    private LocalDate projectStartDate;
    /**
     * 对接学院
     */
    @ApiModelProperty("对接学院")
    private String supervisorCollege;
    /**
     * 本周学生数
     */
    @ApiModelProperty("本周学生数")
    private Integer studentCount;
    /**
     * 本周教师数
     */
    @ApiModelProperty("本周教师数")
    private Integer teacherCount;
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
     * 统计时段-开始日期
     */
    @ApiModelProperty("统计时段-开始日期")
    private LocalDate statisticPeriodStart;
    /**
     * 统计时段-周数
     */
    @ApiModelProperty("统计时段-周数")
    private Long statisticWeek;
    /**
     * 数据截止时间
     */
    @ApiModelProperty("数据截止时间")
    private LocalDateTime dataCutoffTime;
    /**
     * 数据权限编码
     */
    @ApiModelProperty("数据权限编码")
    private String orgCode;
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
     * 学期名称
     */
    @ApiModelProperty("学期名称")
    private String semesterName;
    /**
     * 学年学期id
     */
    @ApiModelProperty("学年学期id")
    private Long semesterId;
    /**
     * 学生变动说明
     */
    @ApiModelProperty("学生变动说明")
    private String studentChangeRemark;
    /**
     * 导师变动说明
     */
    @ApiModelProperty("导师变动说明")
    private String teacherChangeRemark;
    /**
     * 项目状态，与conf_project_material的project_status保持一致
     */
    @ApiModelProperty("项目状态，与conf_project_material的project_status保持一致")
    private String projectStatus;

}
