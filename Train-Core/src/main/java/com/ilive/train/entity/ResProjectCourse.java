package com.ilive.train.entity;

import lombok.*;
import lombok.experimental.SuperBuilder;
import com.baomidou.mybatisplus.annotation.*;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import com.ilive.common.core.domain.BaseEntity;

/**
 * 项目课程表实体
 * @author zhachang
 * @since 2025/09/22
 */
@Data
@EqualsAndHashCode(callSuper = true)
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
@TableName("res_project_course")
@ApiModel(value = "ResProjectCourse实体对象", description = "项目课程表")
public class ResProjectCourse extends BaseEntity {

    private static final long serialVersionUID = 1L;

    /**
    * 主键ID
    */
    @ApiModelProperty("主键ID")
    /**
    * 主键
    */
    @TableId("id")
    private String id;
    /**
    * 课程名称
    */
    @ApiModelProperty("课程名称")
    @TableField("course_name")
    private String courseName;
    /**
    * 课程ID
    */
    @ApiModelProperty("课程ID")
    @TableField("course_id")
    private String courseId;
    /**
    * 课程链接
    */
    @ApiModelProperty("课程链接")
    @TableField("course_link")
    private String courseLink;
    /**
    * 项目关联ID
    */
    @ApiModelProperty("项目关联ID")
    @TableField("info_id")
    private String infoId;
    /**
    * 数据权限编码
    */
    @ApiModelProperty("数据权限编码")
    @TableField("org_code")
    private String orgCode;
    /**
    * 租户ID
    */
    @ApiModelProperty("租户ID")
    @TableField("saas_id")
    private Long saasId;
    /**
    * 逻辑平台编码
    */
    @ApiModelProperty("逻辑平台编码")
    @TableField("platform_code")
    private String platformCode;

}
