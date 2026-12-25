package com.ilive.train.entity;

import lombok.*;
import lombok.experimental.SuperBuilder;
import com.baomidou.mybatisplus.annotation.*;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import com.ilive.common.core.domain.BaseEntity;

/**
 * 导师评分历史表实体
 * @author somnuscy
 * @since 2026/06/04
 */
@Data
@EqualsAndHashCode(callSuper = true)
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
@TableName("conf_material_mentor_comment")
@ApiModel(value = "ConfMaterialMentorComment实体对象", description = "导师评分历史表")
public class ConfMaterialMentorComment extends BaseEntity {

    private static final long serialVersionUID = 1L;

    /**
    * 主键ID
    */
    @ApiModelProperty("主键ID")
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;
    /**
    * 学生关联表ID
    */
    @ApiModelProperty("学生关联表ID")
    @TableField("student_relation_id")
    private Long studentRelationId;
    /**
    * 项目素材ID
    */
    @ApiModelProperty("项目素材ID")
    @TableField("material_id")
    private Long materialId;
    /**
    * 学生ID
    */
    @ApiModelProperty("学生ID")
    @TableField("student_id")
    private Long studentId;
    /**
    * 学生姓名
    */
    @ApiModelProperty("学生姓名")
    @TableField("student_name")
    private String studentName;
    /**
    * 导师ID
    */
    @ApiModelProperty("导师ID")
    @TableField("mentor_id")
    private Long mentorId;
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
    * 导师评语
    */
    @ApiModelProperty("导师评语")
    @TableField("comment")
    private String comment;
    /**
    * 版本号
    */
    @ApiModelProperty("版本号")
    @TableField("version")
    private Integer version;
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
    * conf_material_student_relation.id
    */
    @ApiModelProperty("conf_material_student_relation.id")
    @TableField("material_student_relation_id")
    private Integer materialStudentRelationId;

}
