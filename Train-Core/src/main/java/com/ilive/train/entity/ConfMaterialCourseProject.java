package com.ilive.train.entity;

import lombok.*;
import lombok.experimental.SuperBuilder;
import com.baomidou.mybatisplus.annotation.*;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import com.ilive.common.core.domain.BaseEntity;

import java.math.BigDecimal;

/**
 * 实战项目里面的课程项目关联表实体
 * @author somnuscy
 * @since 2026/08/19
 */
@Data
@EqualsAndHashCode(callSuper = true)
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
@TableName("conf_material_course_project")
@ApiModel(value = "ConfMaterialCourseProject实体对象", description = "实战项目里面的课程项目关联表")
public class ConfMaterialCourseProject extends BaseEntity {

    private static final long serialVersionUID = 1L;

    /**
    * 主键ID
    */
    @ApiModelProperty("主键ID")
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;
    /**
    * 所属实战项目ID
    */
    @ApiModelProperty("所属实战项目ID")
    @TableField("material_id")
    private Long materialId;
    /**
    * conf_material_course_design.id
    */
    @ApiModelProperty("conf_material_course_design.id")
    @TableField("design_id")
    private Long designId;
    /**
    * 关联basic库的edu_course_project.id
    */
    @ApiModelProperty("关联basic库的edu_course_project.id")
    @TableField("course_project_id")
    private Long courseProjectId;
    /**
    * 关联basic库的edu_course_project课程编码
    */
    @ApiModelProperty("关联basic库的edu_course_project课程编码")
    @TableField("course_code")
    private String courseCode;
    /**
    * 关联basic库的edu_course_project项目编码
    */
    @ApiModelProperty("关联basic库的edu_course_project项目编码")
    @TableField("project_code")
    private String projectCode;
    /**
    * 关联basic库的edu_course_project项目名称
    */
    @ApiModelProperty("关联basic库的edu_course_project项目名称")
    @TableField("project_name")
    private String projectName;
    /**
    * 关联basic库的edu_course_project项目积分
    */
    @ApiModelProperty("关联basic库的edu_course_project项目积分")
    @TableField("project_points")
    private BigDecimal projectPoints;
    /**
    * 关联basic库的edu_course_project项目标签（多个标签用逗号分隔）
    */
    @ApiModelProperty("关联basic库的edu_course_project项目标签（多个标签用逗号分隔）")
    @TableField("project_tags")
    private String projectTags;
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
    * 关联basic库的edu_course课程名称
    */
    @ApiModelProperty("关联basic库的edu_course课程名称")
    @TableField("course_name")
    private String courseName;

}
