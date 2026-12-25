package com.ilive.train.domain.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.*;
import java.io.Serializable;

import java.math.BigDecimal;
import java.time.LocalDate;


/**
 * 项目开始时项目学生关系表
 * @author somnuscy
 * @since 2026/07/14
 */
@Data
@ApiModel(value = "ConfMaterialStudentStartRelation数据对象", description = "项目开始时项目学生关系表")
public class ConfMaterialStudentStartRelationDO implements Serializable {

    private  static final long serialVersionUID = 1L;

    /**
     * 所属项目ID
     */
    @ApiModelProperty("所属项目ID")
    private Long projectId;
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
     * 项目名称，如：海浪智学系统研发
     */
    @ApiModelProperty("项目名称，如：海浪智学系统研发")
    private String projectName;
    /**
     * 学生学号，如：2023000001
     */
    @ApiModelProperty("学生学号，如：2023000001")
    private String studentNo;
    /**
     * 学生名称，如：李明
     */
    @ApiModelProperty("学生名称，如：李明")
    private String studentName;
    /**
     * 学生头像URL
     */
    @ApiModelProperty("学生头像URL")
    private String avatar;
    /**
     * 专业id
     */
    @ApiModelProperty("专业id")
    private Long majorId;
    /**
     * 学生专业名称，如：软件工程
     */
    @ApiModelProperty("学生专业名称，如：软件工程")
    private String studentMajor;
    /**
     * 学院id
     */
    @ApiModelProperty("学院id")
    private Long departmentId;
    /**
     * 院系名称，如：数字孪生产业学院
     */
    @ApiModelProperty("院系名称，如：数字孪生产业学院")
    private String department;
    /**
     * 班级id
     */
    @ApiModelProperty("班级id")
    private Long classId;
    /**
     * 班级名称，如：23数媒技1班
     */
    @ApiModelProperty("班级名称，如：23数媒技1班")
    private String className;
    /**
     * 班级编号
     */
    @ApiModelProperty("班级编号")
    private String classCode;
    /**
     * 岗位名称，如：软件工程师
     */
    @ApiModelProperty("岗位名称，如：软件工程师")
    private String positionName;
    /**
     * 进项时间，格式：年-月-日
     */
    @ApiModelProperty("进项时间，格式：年-月-日")
    private LocalDate entryDate;
    /**
     * 离项时间，格式：年-月-日
     */
    @ApiModelProperty("离项时间，格式：年-月-日")
    private LocalDate departureDate;
    /**
     * 人员状态字符,1-在岗，0-离岗，2-结项
     */
    @ApiModelProperty("人员状态字符,1-在岗，0-离岗，2-结项")
    private String statusChar;
    /**
     * 阶段，字典：见习、协助、独立、帮带
     */
    @ApiModelProperty("阶段，字典：见习、协助、独立、帮带")
    private String phase;
    /**
     * 成绩，如：90
     */
    @ApiModelProperty("成绩，如：90")
    private BigDecimal score;
    /**
     * 导师评价，导师对该生评语内容
     */
    @ApiModelProperty("导师评价，导师对该生评语内容")
    private String mentorComment;
    /**
     * 企业评价，企业对该生的评语内容
     */
    @ApiModelProperty("企业评价，企业对该生的评语内容")
    private String enterpriseComment;
    /**
     * 是否优秀学生（1:是，0:否）
     */
    @ApiModelProperty("是否优秀学生（1:是，0:否）")
    private String isExcellent;
    /**
     * 优秀学生原因说明
     */
    @ApiModelProperty("优秀学生原因说明")
    private String excellentReason;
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
    /**
     * 导师评分
     */
    @ApiModelProperty("导师评分")
    private BigDecimal mentorScore;
    /**
     * 阶段名称，字典：见习、协助、独立、帮带
     */
    @ApiModelProperty("阶段名称，字典：见习、协助、独立、帮带")
    private String phaseName;
    /**
     * 阶段id
     */
    @ApiModelProperty("阶段id")
    private Long phaseId;
    /**
     * 导师评语
     */
    @ApiModelProperty("导师评语")
    private String mentorEcaluationComment;
    /**
     * 教师评价学生状态：0-未评价，1-评价中
     */
    @ApiModelProperty("教师评价学生状态：0-未评价，1-评价中")
    private String evaluationStatus;

    /**
     * 教学班id
     */
    @ApiModelProperty("教学班id")
    private String teachingClazzId;

    /**
     * 教学班名称
     */
    @ApiModelProperty("教学班名称")
    private String teachingClazzName;

}
