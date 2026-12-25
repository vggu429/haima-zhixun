package com.ilive.train.entity;

import lombok.*;
import lombok.experimental.SuperBuilder;
import com.baomidou.mybatisplus.annotation.*;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import com.ilive.common.core.domain.BaseEntity;

import java.math.BigDecimal;

/**
 * 导师教学质量评价主表(教评系统对接)实体
 * @author somnuscy
 * @since 2026/07/06
 */
@Data
@EqualsAndHashCode(callSuper = true)
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
@TableName("conf_material_mentor_evaluation")
@ApiModel(value = "ConfMaterialMentorEvaluation实体对象", description = "导师教学质量评价主表(教评系统对接)")
public class ConfMaterialMentorEvaluation extends BaseEntity {

    private static final long serialVersionUID = 1L;

    /**
    * 主键ID
    */
    @ApiModelProperty("主键ID")
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;
    /**
    * 项目素材ID
    */
    @ApiModelProperty("项目素材ID")
    @TableField("material_id")
    private Long materialId;
    /**
    * 导师ID
    */
    @ApiModelProperty("导师ID")
    @TableField("mentor_id")
    private Long mentorId;
    /**
    * 导师工号
    */
    @ApiModelProperty("导师工号")
    @TableField("mentor_worknum")
    private String mentorWorknum;
    /**
    * 导师姓名
    */
    @ApiModelProperty("导师姓名")
    @TableField("mentor_name")
    private String mentorName;
    /**
    * 导师类型：校内导师、企业导师
    */
    @ApiModelProperty("导师类型：校内导师、企业导师")
    @TableField("mentor_type")
    private String mentorType;
    /**
    * 督导ID
    */
    @ApiModelProperty("督导ID")
    @TableField("supervisor_id")
    private Long supervisorId;
    /**
    * 督导工号
    */
    @ApiModelProperty("督导工号")
    @TableField("supervisor_worknum")
    private String supervisorWorknum;
    /**
    * 督导姓名
    */
    @ApiModelProperty("督导姓名")
    @TableField("supervisor_name")
    private String supervisorName;
    /**
    * 督导账号
    */
    @ApiModelProperty("督导账号")
    @TableField("supervisor_account")
    private String supervisorAccount;
    /**
    * 总分
    */
    @ApiModelProperty("总分")
    @TableField("total_score")
    private BigDecimal totalScore;
    /**
    * 总体评价与建议
    */
    @ApiModelProperty("总体评价与建议")
    @TableField("overall_comment")
    private String overallComment;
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
    * 逻辑平台编码
    */
    @ApiModelProperty("逻辑平台编码")
    @TableField(value = "platform_code", fill = FieldFill.INSERT)
    private String platformCode;
    /**
    * 课程id
    */
    @ApiModelProperty("课程id")
    @TableField("course_id")
    private Long courseId;
    /**
    * 课程code
    */
    @ApiModelProperty("课程code")
    @TableField("course_code")
    private String courseCode;
    /**
    * 课程名字
    */
    @ApiModelProperty("课程名字")
    @TableField("course_name")
    private String courseName;
    /**
    * 学期
    */
    @ApiModelProperty("学期")
    @TableField("semester_name")
    private String semesterName;
    /**
    * 学年
    */
    @ApiModelProperty("学年")
    @TableField("semester_year")
    private String semesterYear;

}
