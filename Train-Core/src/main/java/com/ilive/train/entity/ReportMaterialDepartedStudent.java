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
 * 已离项学生记录表实体
 * @author somnuscy
 * @since 2026/06/22
 */
@Data
@EqualsAndHashCode(callSuper = true)
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
@TableName("report_material_departed_student")
@ApiModel(value = "ReportMaterialDepartedStudent实体对象", description = "已离项学生记录表")
public class ReportMaterialDepartedStudent extends BaseEntity {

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
    * 项目名称
    */
    @ApiModelProperty("项目名称")
    @TableField("material_name")
    private String materialName;
    /**
    * 学生学号
    */
    @ApiModelProperty("学生学号")
    @TableField("student_no")
    private String studentNo;
    /**
    * 学生姓名
    */
    @ApiModelProperty("学生姓名")
    @TableField("student_name")
    private String studentName;
    /**
    * 专业名称
    */
    @ApiModelProperty("专业名称")
    @TableField("major_name")
    private String majorName;
    /**
    * 院系名称
    */
    @ApiModelProperty("院系名称")
    @TableField("college_name")
    private String collegeName;
    /**
    * 班级名称
    */
    @ApiModelProperty("班级名称")
    @TableField("clazz_name")
    private String clazzName;
    /**
    * 岗位名称
    */
    @ApiModelProperty("岗位名称")
    @TableField("position_name")
    private String positionName;
    /**
    * 入项时间
    */
    @ApiModelProperty("入项时间")
    @TableField("entry_date")
    private LocalDate entryDate;
    /**
    * 离项时间
    */
    @ApiModelProperty("离项时间")
    @TableField("departure_date")
    private LocalDate departureDate;
    /**
    * 离项原因
    */
    @ApiModelProperty("离项原因")
    @TableField("departure_reason")
    private String departureReason;
    /**
    * 离项周数(校历周次)
    */
    @ApiModelProperty("离项周数(校历周次)")
    @TableField("departure_week_number")
    private Integer departureWeekNumber;
    /**
    * 阶段(见习/协助/独立/帮带)
    */
    @ApiModelProperty("阶段(见习/协助/独立/帮带)")
    @TableField("phase")
    private String phase;
    /**
    * 成绩
    */
    @ApiModelProperty("成绩")
    @TableField("score")
    private BigDecimal score;
    /**
    * 导师评价
    */
    @ApiModelProperty("导师评价")
    @TableField("mentor_comment")
    private String mentorComment;
    /**
    * 企业评价
    */
    @ApiModelProperty("企业评价")
    @TableField("enterprise_comment")
    private String enterpriseComment;
    /**
    * 学生头像URL
    */
    @ApiModelProperty("学生头像URL")
    @TableField("avatar")
    private String avatar;
    /**
    * 专业ID
    */
    @ApiModelProperty("专业ID")
    @TableField("major_id")
    private Long majorId;
    /**
    * 学院ID
    */
    @ApiModelProperty("学院ID")
    @TableField("department_id")
    private Long departmentId;
    /**
    * 班级ID
    */
    @ApiModelProperty("班级ID")
    @TableField("class_id")
    private Long classId;
    /**
    * 班级编号
    */
    @ApiModelProperty("班级编号")
    @TableField("class_code")
    private String classCode;
    /**
    * 阶段ID
    */
    @ApiModelProperty("阶段ID")
    @TableField("phase_id")
    private Long phaseId;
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

}
