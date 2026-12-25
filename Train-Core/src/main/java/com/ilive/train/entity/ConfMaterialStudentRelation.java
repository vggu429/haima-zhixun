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
 * 项目学生关系表实体
 * @author zhachang
 * @since 2026/03/12
 */
@Data
@EqualsAndHashCode(callSuper = true)
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
@TableName("conf_material_student_relation")
@ApiModel(value = "ConfMaterialStudentRelation实体对象", description = "项目学生关系表")
public class ConfMaterialStudentRelation extends BaseEntity {

    private static final long serialVersionUID = 1L;

    @ApiModelProperty(value = "数据状态（1:激活，0:禁用）")
    @TableField(value = "status", fill = FieldFill.INSERT)
    private String status;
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
    @TableField("project_id")
    private Long projectId;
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
    * 学生专业名称，如：软件工程
    */
    @ApiModelProperty("学生专业名称，如：软件工程")
    @TableField("student_major")
    private String majorName;
    /**
    * 岗位名称，如：软件工程师
    */
    @ApiModelProperty("岗位名称，如：软件工程师")
    @TableField("position_name")
    private String positionName;
    /**
    * 进项时间，格式：年-月-日
    */
    @ApiModelProperty("进项时间，格式：年-月-日")
    @TableField("entry_date")
    private LocalDate entryDate;
    /**
    * 离项时间，格式：年-月-日
    */
    @ApiModelProperty("离项时间，格式：年-月-日")
    @TableField("departure_date")
    private LocalDate departureDate;
    /**
    * 离项原因
    */
    @ApiModelProperty("离项原因")
    @TableField("departure_reason")
    private String departureReason;
    /**
    * 状态，字典：在岗、离岗
    */
    @ApiModelProperty("状态，1-在岗，0-离岗")
    @TableField("status_char")
    private String statusChar;
    /**
    * 阶段，字典：见习、协助、独立、帮带
    */
    @ApiModelProperty("阶段，字典：见习、协助、独立、帮带")
    @TableField("phase")
    private String phase;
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
     * 学院id
     */
    @ApiModelProperty("学院id")
    @TableField("department_id")
    private Long collegeId;
    /**
     * 院系名称，如：数字孪生产业学院
     */
    @ApiModelProperty("院系名称，如：数字孪生产业学院")
    @TableField("department")
    private String collegeName;
    /**
     * 班级id
     */
    @ApiModelProperty("班级id")
    @TableField("class_id")
    private Long clazzId;
    /**
     * 班级id
     */
    @ApiModelProperty("班级编号")
    @TableField("class_code")
    private String clazzCode;
    /**
     * 班级名称，如：23数媒技1班
     */
    @ApiModelProperty("班级名称，如：23数媒技1班")
    @TableField("class_name")
    private String clazzName;

    @ApiModelProperty("学生专业名称，如：软件工程")
    @TableField(exist = false)
    private String studentMajor;
    /**
     * 是否优秀学生（1:是，0:否）
     */
    @ApiModelProperty("是否优秀学生（1:是，0:否）")
    @TableField("is_excellent")
    private String isExcellent;
    /**
     * 优秀学生原因说明
     */
    @ApiModelProperty("优秀学生原因说明")
    @TableField("excellent_reason")
    private String excellentReason;
    /**
     * 导师评分
     */
    @ApiModelProperty("导师评分")
    @TableField("mentor_score")
    private java.math.BigDecimal mentorScore;
    /**
     * 阶段名称，字典：见习、协助、独立、帮带
     */
//    @ApiModelProperty("阶段名称，字典：见习、协助、独立、帮带")
//    @TableField("phase_name")
//    private String phaseName;
    /**
     * 阶段id
     */
    @ApiModelProperty("阶段id")
    @TableField("phase_id")
    private Long phaseId;
    /**
     * 导师评语
     */
    @ApiModelProperty("导师评语")
    @TableField("mentor_ecaluation_comment")
    private String mentorEcaluationComment;
    /**
     * 评价状态：0-未评价，1-评价中，2-已完成
     */
    @ApiModelProperty("评价状态：0-未评价，1-评价中")
    @TableField("evaluation_status")
    private String evaluationStatus;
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

    /**
     * 是否已评标记（1-已评，0-未评）
     */
    @ApiModelProperty("是否已评标记（1-已评，0-未评）")
    @TableField(exist = false)
    private String evaluatedFlag;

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
     * 教学班id
     */
    @ApiModelProperty("教学班id")
    @TableField("teaching_clazz_id")
    private String teachingClazzId;

    /**
     * 教学班名称
     */
    @ApiModelProperty("教学班名称")
    @TableField("teaching_clazz_name")
    private String teachingClazzName;


}
