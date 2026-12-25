package com.ilive.train.domain.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.*;
import java.io.Serializable;


/**
 * 课程信息表（精简）
 * @author group3
 * @since 2026/11/19
 */
@Data
@ApiModel(value = "CourseInfo数据对象", description = "课程信息表（精简）")
public class CourseInfoDO implements Serializable {

    private  static final long serialVersionUID = 1L;

    /**
     * 课程编码
     */
    @ApiModelProperty("课程编码")
    private String courseCode;
    /**
     * 课程名称
     */
    @ApiModelProperty("课程名称")
    private String courseName;

}
