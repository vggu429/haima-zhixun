package com.ilive.train.entity;

import lombok.*;
import lombok.experimental.SuperBuilder;
import com.baomidou.mybatisplus.annotation.*;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import com.ilive.common.core.domain.BaseEntity;

import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * 定阶任务学生关系表实体
 * @author zhachang
 * @since 2026/04/29
 */
@Data
@EqualsAndHashCode(callSuper = true)
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
@TableName("proc_material_task_student_relation")
@ApiModel(value = "ProcMaterialTaskStudentRelation实体对象", description = "定阶任务学生关系表")
public class ProcMaterialTaskStudentRelation extends BaseEntity {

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
    * 实战项目子流程ID
    */
    @ApiModelProperty("实战项目子流程ID")
    @TableField("material_process_id")
    private Long materialProcessId;
    /**
    * 定阶任务id
    */
    @ApiModelProperty("定阶任务id")
    @TableField("task_id")
    private Long taskId;
    /**
    * 定阶任务名称
    */
    @ApiModelProperty("定阶任务名称")
    @TableField("task_name")
    private String taskName;
    /**
    * 所属学生ID
    */
    @ApiModelProperty("所属学生ID")
    @TableField("student_id")
    private Long studentId;
    /**
    * 所属岗位ID
    */
    @ApiModelProperty("所属岗位ID")
    @TableField("position_id")
    private Long positionId;
    /**
    * 项目名称，如：海浪智学系统研发
    */
    @ApiModelProperty("项目名称，如：海浪智学系统研发")
    @TableField("project_name")
    private String projectName;
    /**
    * 学生学号，如：2023000001
    */
    @ApiModelProperty("学生学号，如：2023000001")
    @TableField("student_no")
    private String studentNo;
    /**
    * 学生名称，如：李明
    */
    @ApiModelProperty("学生名称，如：李明")
    @TableField("student_name")
    private String studentName;
    /**
    * 学生头像URL
    */
    @ApiModelProperty("学生头像URL")
    @TableField("avatar")
    private String avatar;
    /**
    * 专业id
    */
    @ApiModelProperty("专业id")
    @TableField("major_id")
    private Long majorId;
    /**
    * 学生专业名称，如：软件工程
    */
    @ApiModelProperty("学生专业名称，如：软件工程")
    @TableField("student_major")
    private String studentMajor;
    /**
    * 学院id
    */
    @ApiModelProperty("学院id")
    @TableField("department_id")
    private Long departmentId;
    /**
    * 院系名称，如：数字孪生产业学院
    */
    @ApiModelProperty("院系名称，如：数字孪生产业学院")
    @TableField("department")
    private String department;
    /**
    * 班级id
    */
    @ApiModelProperty("班级id")
    @TableField("class_id")
    private Long classId;
    /**
    * 班级名称，如：23数媒技1班
    */
    @ApiModelProperty("班级名称，如：23数媒技1班")
    @TableField("class_name")
    private String className;
    /**
    * 班级编号
    */
    @ApiModelProperty("班级编号")
    @TableField("class_code")
    private String classCode;
    /**
    * 岗位名称，如：软件工程师
    */
    @ApiModelProperty("岗位名称，如：软件工程师")
    @TableField("position_name")
    private String positionName;
    /**
    * 入项时间，格式：年-月-日
    */
    @ApiModelProperty("入项时间，格式：年-月-日")
    @TableField("entry_date")
    private LocalDate entryDate;
    /**
    * 离项时间，格式：年-月-日
    */
    @ApiModelProperty("离项时间，格式：年-月-日")
    @TableField("departure_date")
    private LocalDate departureDate;
    /**
    * 状态，字典：在岗、离岗
    */
    @ApiModelProperty("状态，字典：在岗、离岗")
    @TableField("status_char")
    private String statusChar;
    /**
    * 阶段名称
    */
    @ApiModelProperty("阶段名称")
    @TableField("phase_name")
    private String phaseName;
    /**
    * 阶段id
    */
    @ApiModelProperty("阶段id")
    @TableField("phase_id")
    private Long phaseId;
    /**
    * 成绩，如：90
    */
    @ApiModelProperty("成绩，如：90")
    @TableField("score")
    private BigDecimal score;
    /**
    * 导师评价，导师对该生评语内容
    */
    @ApiModelProperty("导师评价，导师对该生评语内容")
    @TableField("mentor_comment")
    private String mentorComment;
    /**
    * 企业评价，企业对该生的评语内容
    */
    @ApiModelProperty("企业评价，企业对该生的评语内容")
    @TableField("enterprise_comment")
    private String enterpriseComment;
    /**
     * 提交状态（0未提交，1已提交）
     */
    @ApiModelProperty("提交状态（0未提交，1已提交）")
    @TableField("submission_status")
    private String submissionStatus;
    /**
     * 定阶状态（0未定阶，1已定阶）
     */
    @ApiModelProperty("定阶状态（0未定阶，1已定阶）")
    @TableField("grading_status")
    private String gradingStatus;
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
    * 租户编码，用于多租户数据隔离
    */
    @ApiModelProperty("租户编码，用于多租户数据隔离")
    @TableField("tenant_code")
    private String tenantCode;
    /**
    * 逻辑平台编码
    */
    @ApiModelProperty("逻辑平台编码")
    @TableField(value = "platform_code", fill = FieldFill.INSERT)
    private String platformCode;
    /**
    * 排序号
    */
    @ApiModelProperty("排序号")
    @TableField("sort")
    private Integer sort;
    /**
    * 是否最新记录（1是，0否）
    */
    @ApiModelProperty("是否最新记录（1是，0否）")
    @TableField("is_latest_flag")
    private String isLatestFlag;
    /**
    * 备注信息
    */
    @ApiModelProperty("备注信息")
    @TableField("remark")
    private String remark;
    /**
     * 定阶评语
     */
    @ApiModelProperty("定阶评语")
    @TableField("grading_comment")
    private String gradingComment;
    /**
     * 任务成果-内容
     */
    @ApiModelProperty("任务成果-内容")
    @TableField("comment")
    private String comment;
    /**
     * 提交时间
     */
    @ApiModelProperty("提交时间")
    @TableField("submission_date")
    private java.time.LocalDateTime submissionDate;
    /**
     * 定阶时间
     */
    @ApiModelProperty("定阶时间")
    @TableField("grading_date")
    private java.time.LocalDateTime gradingDate;
    /**
     * 分组名称
     */
    @ApiModelProperty("分组名称")
    @TableField("group_name")
    private String groupName;
    /**
     * 指导教师teacherId
     */
    @ApiModelProperty("指导教师teacherId")
    @TableField("mentor_id")
    private Long mentorId;
    /**
     * 指导教师名字
     */
    @ApiModelProperty("指导教师名字")
    @TableField("mentor_name")
    private String mentorName;

}
