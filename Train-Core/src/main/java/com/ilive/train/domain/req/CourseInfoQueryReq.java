package com.ilive.train.domain.req;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.*;
import com.ilive.common.core.domain.BaseQuery;

/**
 * 课程信息表（精简）查询请求入参
 * @author group3
 * @since 2026/11/19
 */
@Data
@ApiModel(value = "CourseInfo查询对象", description = "课程信息表（精简）")
public class CourseInfoQueryReq extends BaseQuery {

    private static final long serialVersionUID = 1L;

    /**
     * 主键ID
     */
    @ApiModelProperty("主键ID")
    private String id;

    /**
     * 课程名称（模糊检索）
     */
    @ApiModelProperty("课程名称（模糊检索）")
    private String courseName;

}
