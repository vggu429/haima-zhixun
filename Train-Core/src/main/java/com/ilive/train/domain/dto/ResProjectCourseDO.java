package com.ilive.train.domain.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.*;
import java.io.Serializable;

/**
 * 项目课程表
 * @author zhachang
 * @since 2025/09/22
 */
@Data
@ApiModel(value = "ResProjectCourse数据对象", description = "项目课程表")
public class ResProjectCourseDO implements Serializable {

    private  static final long serialVersionUID = 1L;

    /**
     * 课程名称
     */
    @ApiModelProperty("课程名称")
    private String courseName;
    /**
     * 课程ID
     */
    @ApiModelProperty("课程ID")
    private String courseId;
    /**
     * 课程链接
     */
    @ApiModelProperty("课程链接")
    private String courseLink;
    /**
     * 项目关联ID
     */
    @ApiModelProperty("项目关联ID")
    private String infoId;

}
