package com.ilive.train.domain.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.*;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * 已离项学生记录表
 * @author somnuscy
 * @since 2026/06/22
 */
@Data
@ApiModel(value = "ReportMaterialDepartedStudent数据对象", description = "已离项学生记录表")
public class ReportMaterialDepartedStudentDO implements Serializable {

    private  static final long serialVersionUID = 1L;

    /**
     * 所属项目ID
     */
    @ApiModelProperty("所属项目ID")
    private Long materialId;
    /**
     * 所属学生ID
     */
    @ApiModelProperty("所属学生ID")
    private Long studentId;
    /**
     * 所属岗位ID
     */
    @ApiModelProperty("所属岗位ID")
    private Long positionId;
    /**
     * 项目名称
     */
    @ApiModelProperty("项目名称")
    private String materialName;
    /**
     * 学生学号
     */
    @ApiModelProperty("学生学号")
    private String studentNo;
    /**
     * 学生姓名
     */
    @ApiModelProperty("学生姓名")
    private String studentName;
    /**
     * 专业名称
     */
    @ApiModelProperty("专业名称")
    private String majorName;
    /**
     * 院系名称
     */
    @ApiModelProperty("院系名称")
    private String collegeName;
    /**
     * 班级名称
     */
    @ApiModelProperty("班级名称")
    private String clazzName;
    /**
     * 岗位名称
     */
    @ApiModelProperty("岗位名称")
    private String positionName;
    /**
     * 入项时间
     */
    @ApiModelProperty("入项时间")
    private LocalDate entryDate;
    /**
     * 离项时间
     */
    @ApiModelProperty("离项时间")
    private LocalDate departureDate;
    /**
     * 离项原因
     */
    @ApiModelProperty("离项原因")
    private String departureReason;
    /**
     * 离项周数(校历周次)
     */
    @ApiModelProperty("离项周数(校历周次)")
    private Integer departureWeekNumber;
    /**
     * 离项学期名称
     */
    @ApiModelProperty("离项学期名称")
    private String semesterName;
    /**
     * 阶段(见习/协助/独立/帮带)
     */
    @ApiModelProperty("阶段(见习/协助/独立/帮带)")
    private String phase;
    /**
     * 成绩
     */
    @ApiModelProperty("成绩")
    private BigDecimal score;
    /**
     * 导师评价
     */
    @ApiModelProperty("导师评价")
    private String mentorComment;
    /**
     * 企业评价
     */
    @ApiModelProperty("企业评价")
    private String enterpriseComment;
    /**
     * 学生头像URL
     */
    @ApiModelProperty("学生头像URL")
    private String avatar;
    /**
     * 专业ID
     */
    @ApiModelProperty("专业ID")
    private Long majorId;
    /**
     * 学院ID
     */
    @ApiModelProperty("学院ID")
    private Long departmentId;
    /**
     * 班级ID
     */
    @ApiModelProperty("班级ID")
    private Long classId;
    /**
     * 班级编号
     */
    @ApiModelProperty("班级编号")
    private String classCode;
    /**
     * 阶段ID
     */
    @ApiModelProperty("阶段ID")
    private Long phaseId;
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
     * 数据权限编码
     */
    @ApiModelProperty("数据权限编码")
    private String orgCode;
    /**
     * 权限机构名称
     */
    @ApiModelProperty("权限机构名称")
    private String orgName;

}
