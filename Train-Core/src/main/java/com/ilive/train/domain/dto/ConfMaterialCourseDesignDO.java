package com.ilive.train.domain.dto;

import com.baomidou.mybatisplus.annotation.TableField;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.*;
import org.hibernate.validator.constraints.Length;

import javax.validation.constraints.DecimalMin;
import javax.validation.constraints.Min;
import javax.validation.constraints.NotNull;
import java.io.Serializable;

/**
 * 项目课程化设计表
 * @author zhachang
 * @since 2026/04/20
 */
@Data
@ApiModel(value = "ConfMaterialCourseDesign数据对象", description = "项目课程化设计表")
public class ConfMaterialCourseDesignDO implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 所属项目ID
     */
    @ApiModelProperty("所属项目ID")
    private Long materialId;
    /**
     * 课程编号，与教务系统课程关联
     */
    @ApiModelProperty("课程编号，与教务系统课程关联")
    @NotNull(message = "课程编号不能为空")
    private String courseCode;
    /**
     * 课程名称
     */
    @ApiModelProperty("课程名称")
    @NotNull(message = "课程名称不能为空")
    private String courseName;
    /**
     * 交付标准，描述这个项目验收通过的条件，功能、界面、性能等
     */
    @ApiModelProperty("交付标准，描述这个项目验收通过的条件，功能、界面、性能等")
    @NotNull(message = "交付标准不能为空")
    @Length(max = 500, message = "交付标准不能超过500个字符")
    private String deliveryStandard;
    /**
     * 实施周期，如：90天
     */
    @ApiModelProperty("实施周期，如：90天")
    @NotNull(message = "实施周期不能为空")//不能为空
    private String implementationPeriod;
    /**
     * 教师配备（单位：个），如：3
     */
    @ApiModelProperty("教师配备（单位：个），如：3")
    @NotNull(message = "教师配备不能为空")
    @Min(value = 1, message = "教师配备不能小于1")
    private String teacherAllocation;
    /**
     * 入项学生数（单位：个），如：50
     */
    @ApiModelProperty("入项学生数（单位：个），如：50")
    @NotNull(message = "入项学生数不能为空")
    @Min(value = 1, message = "入项学生数不能小于1")
    private Integer studentEnrollment;
    /**
     * 学生准入标准，描述对准入学生的要求，比如学生的专业等
     */
    @ApiModelProperty("学生准入标准，描述对准入学生的要求，比如学生的专业等")
    @Length(max = 500, message = "学生准入标准不能超过500个字符")
    private String studentAdmissionCriteria;
    /**
     * 项目训练目标，掌握XX技能和方法，了解XX知识点
     */
    @ApiModelProperty("项目训练目标，掌握XX技能和方法，了解XX知识点")
//    项目训练目标：文本域500字以内
//    @NotNull(message = "项目训练目标不能为空")
    @Length(max = 500, message = "项目训练目标不能超过500个字符")
    private String trainingObjectives;
    /**
     * 学分，如：3
     */
    @ApiModelProperty("学分，如：3")
    @NotNull(message = "学分不能为空")
//    学分：数字输入，>0
    @DecimalMin(value = "0.0", inclusive = false, message = "学分必须大于0")
    private Integer creditHours;
    /**
     * 场地需求，设备场地的类型、数量
     */
    @ApiModelProperty("场地需求，设备场地的类型、数量")
    @Length(max = 200, message = "场地需求不能超过200个字符")
    private String siteRequirements;
    /**
     * 预计成效，如：完成项目上线交付，实现项目收入100万
     */
    @ApiModelProperty("预计成效，如：完成项目上线交付，实现项目收入100万")
    @Length(max = 500, message = "预计成效不能超过500个字符")
    private String expectedOutcomes;
    /**
     * 预计风险，描述项目在教学执行、环境条件、合作关系、技术门槛时间安排等方面可能存在的风险
     */
    @ApiModelProperty("预计风险，描述项目在教学执行、环境条件、合作关系、技术门槛时间安排等方面可能存在的风险")
    @Length(max = 500, message = "预计风险不能超过500个字符")
    private String expectedRisks;
    /**
     * 审核状态，字典：未提交、审批中、审批通过、审批拒绝
     */
    @ApiModelProperty("审核状态，字典：未提交、审批中、审批通过、审批拒绝")
    private String reviewStatus;
    /**
     * 过程记录
     */
    @ApiModelProperty("过程记录")
    private String processRecords;
    /**
     * 备注
     */
    @ApiModelProperty("备注")
    @Length(max = 200, message = "备注不能超过200个字符")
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

    /**
     * 教学班id
     */
    @ApiModelProperty("教学班id")
    private Integer clazzId;
    /**
     * 教学班名称
     */
    @ApiModelProperty("教学班名称")
    private String clazzName;
    /**
     * 实施开始时间
     */
    @ApiModelProperty("实施开始时间")
    @NotNull(message = "实施开始时间不能为空")
    private java.time.LocalDate implementationStartDate;

    /**
     * 实施结束时间
     */
    @ApiModelProperty("实施结束时间")
    @NotNull(message = "实施结束时间不能为空")
    private java.time.LocalDate implementationEndDate;



    /**
     * 参与专业名称，如：软件工程、数字媒体
     */
    @ApiModelProperty("参与专业名称，如：软件工程、数字媒体")
    private String participatingMajorName;

    /**
     * 参与学院名称，如：软件学院
     */
    @ApiModelProperty("参与学院名称，如：软件学院")
    private String participatingCollegeName;

    /**
     * 参与专业id
     */
    @ApiModelProperty("参与专业id")
    private Long participatingMajorId;

    /**
     * 参与学院id
     */
    @ApiModelProperty("参与学院id")
    private Long participatingCollegeId;

    /**
     * 项目周数
     */
    @ApiModelProperty("项目周数")
    private Integer projectWeek;

    /**
     * 交付成果物
     */
    @ApiModelProperty("交付成果物")
    @Length(max = 1000, message = "交付成果物不能超过1000个字符")
    private String deliveryRemark;

}
