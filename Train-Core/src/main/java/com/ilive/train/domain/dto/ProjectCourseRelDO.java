package com.ilive.train.domain.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.*;
import java.io.Serializable;


/**
 * 项目课程关联表
 * @author group3
 * @since 2026/11/19
 */
@Data
@ApiModel(value = "ProjectCourseRel数据对象", description = "项目课程关联表")
public class ProjectCourseRelDO implements Serializable {

    private  static final long serialVersionUID = 1L;

    /**
     * 关联项目ID（t_project_resource.id）
     */
    @ApiModelProperty("关联项目ID（t_project_resource.id）")
    private String projectId;
    /**
     * 课程ID（t_course_info.id）
     */
    @ApiModelProperty("课程ID（t_course_info.id）")
    private String courseId;
    /**
     * 课程名称（冗余快照）
     */
    @ApiModelProperty("课程名称（冗余快照）")
    private String courseName;
    /**
     * 数据权限编码（预留）
     */
    @ApiModelProperty("数据权限编码（预留）")
    private String orgCode;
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

}
