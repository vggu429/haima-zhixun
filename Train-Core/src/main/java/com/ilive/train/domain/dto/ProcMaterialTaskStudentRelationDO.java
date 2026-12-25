package com.ilive.train.domain.dto;

import com.baomidou.mybatisplus.annotation.TableField;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.*;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * 定阶任务学生关系表
 * @author zhachang
 * @since 2026/04/29
 */
@Data
@ApiModel(value = "ProcMaterialTaskStudentRelation数据对象", description = "定阶任务学生关系表")
public class ProcMaterialTaskStudentRelationDO implements Serializable {

    private  static final long serialVersionUID = 1L;

    /**
     * 所属项目ID
     */
    @ApiModelProperty("所属项目ID")
    private Long materialId;
    /**
     * 实战项目子流程ID
     */
    @ApiModelProperty("实战项目子流程ID")
    private Long materialProcessId;
    /**
     * 定阶任务id
     */
    @ApiModelProperty("定阶任务id")
    private Long taskId;
    /**
     * 定阶任务名称
     */
    @ApiModelProperty("定阶任务名称")
    private String taskName;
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
     * 入项时间，格式：年-月-日
     */
    @ApiModelProperty("入项时间，格式：年-月-日")
    private LocalDate entryDate;
    /**
     * 离项时间，格式：年-月-日
     */
    @ApiModelProperty("离项时间，格式：年-月-日")
    private LocalDate departureDate;
    /**
     * 状态，字典：在岗、离岗
     */
    @ApiModelProperty("状态，字典：在岗、离岗")
    private String statusChar;
    /**
     * 阶段名称
     */
    @ApiModelProperty("阶段名称")
    private String phaseName;
    /**
     * 阶段id
     */
    @ApiModelProperty("阶段id")
    private Long phaseId;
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
     * 租户编码，用于多租户数据隔离
     */
    @ApiModelProperty("租户编码，用于多租户数据隔离")
    private String tenantCode;
    /**
     * 逻辑平台编码
     */
    @ApiModelProperty("逻辑平台编码")
    private String platformCode;
    /**
     * 排序号
     */
    @ApiModelProperty("排序号")
    private Integer sort;
    /**
     * 是否最新记录（1是，0否）
     */
    @ApiModelProperty("是否最新记录（1是，0否）")
    private String isLatestFlag;
    /**
     * 备注信息
     */
    @ApiModelProperty("备注信息")
    private String remark;
    /**
     * 提交状态（0未提交，1已提交）
     */
    @ApiModelProperty("提交状态（0未提交，1已提交）")
    private String submissionStatus;
    /**
     * 定阶状态（0未定阶，1已定阶）
     */
    @ApiModelProperty("定阶状态（0未定阶，1已定阶）")
    private String gradingStatus;

    /**
     * 定阶评语
     */
    @ApiModelProperty("定阶评语")
    private String gradingComment;

    /**
     * 任务成果-内容
     */
    @ApiModelProperty("任务成果-内容")
    private String comment;

    /**
     * 提交时间
     */
    @ApiModelProperty("提交时间")
    private LocalDateTime submissionDate;

    /**
     * 定阶时间
     */
    @ApiModelProperty("定阶时间")
    private LocalDateTime gradingDate;

    /**
     * 分组名称
     */
    @ApiModelProperty("分组名称")
    private String groupName;

    /**
     * 指导教师teacherId
     */
    @ApiModelProperty("指导教师teacherId")
    private Long mentorId;

    /**
     * 指导教师名字
     */
    @ApiModelProperty("指导教师名字")
    private String mentorName;
}
