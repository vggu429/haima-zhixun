package com.ilive.train.domain.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.*;
import java.io.Serializable;
import java.math.BigDecimal;

/**
 * 实战项目里面的课程项目关联表
 * @author somnuscy
 * @since 2026/08/19
 */
@Data
@ApiModel(value = "ConfMaterialCourseProject数据对象", description = "实战项目里面的课程项目关联表")
public class ConfMaterialCourseProjectDO implements Serializable {

    private  static final long serialVersionUID = 1L;

    /**
     * 所属实战项目ID
     */
    @ApiModelProperty("所属实战项目ID")
    private Long materialId;
    /**
     * conf_material_course_design.id
     */
    @ApiModelProperty("conf_material_course_design.id")
    private Long designId;
    /**
     * 关联basic库的edu_course_project.id
     */
    @ApiModelProperty("关联basic库的edu_course_project.id")
    private Long courseProjectId;
    /**
     * 关联basic库的edu_course_project课程编码
     */
    @ApiModelProperty("关联basic库的edu_course_project课程编码")
    private String courseCode;
    /**
     * 关联basic库的edu_course_project项目编码
     */
    @ApiModelProperty("关联basic库的edu_course_project项目编码")
    private String projectCode;
    /**
     * 关联basic库的edu_course_project项目名称
     */
    @ApiModelProperty("关联basic库的edu_course_project项目名称")
    private String projectName;
    /**
     * 关联basic库的edu_course_project项目积分
     */
    @ApiModelProperty("关联basic库的edu_course_project项目积分")
    private BigDecimal projectPoints;
    /**
     * 关联basic库的edu_course_project项目标签（多个标签用逗号分隔）
     */
    @ApiModelProperty("关联basic库的edu_course_project项目标签（多个标签用逗号分隔）")
    private String projectTags;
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
     * 关联basic库的edu_course课程名称
     */
    @ApiModelProperty("关联basic库的edu_course课程名称")
    private String courseName;

}
