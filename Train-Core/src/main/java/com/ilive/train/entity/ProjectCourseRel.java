package com.ilive.train.entity;

import lombok.*;
import lombok.experimental.SuperBuilder;
import com.baomidou.mybatisplus.annotation.*;
import com.ilive.common.core.domain.BaseEntity;


/**
 * 项目课程关联表实体
 * @author group3
 * @since 2026/11/19
 */
@Data
@EqualsAndHashCode(callSuper = true)
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
@TableName("t_project_course_rel")
public class ProjectCourseRel extends BaseEntity {

    private static final long serialVersionUID = 1L;

    /**
     * 主键ID
     */
    @TableId("id")
    private String id;
    /**
     * 关联项目ID（t_project_resource.id）
     */
    @TableField("project_id")
    private String projectId;
    /**
     * 课程ID（t_course_info.id）
     */
    @TableField("course_id")
    private String courseId;
    /**
     * 课程名称（冗余快照）
     */
    @TableField("course_name")
    private String courseName;
    /**
     * 数据权限编码（预留）
     */
    @TableField("org_code")
    private String orgCode;
    /**
     * 租户ID
     */
    @TableField(value = "saas_id", fill = FieldFill.INSERT)
    private Long saasId;
    /**
     * 逻辑平台编码
     */
    @TableField(value = "platform_code", fill = FieldFill.INSERT)
    private String platformCode;

}
