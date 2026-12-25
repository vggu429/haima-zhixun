package com.ilive.train.domain.req;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.*;
import com.ilive.train.domain.dto.CourseInfoDO;

/**
 * 课程信息表（精简）请求入参（新增、修改）
 * @author group3
 * @since 2026/11/19
 */
@Data
@ApiModel(value = "CourseInfo新增对象", description = "课程信息表（精简）")
public class CourseInfoReq extends CourseInfoDO {

    private static final long serialVersionUID = 1L;

    /**
     * 主键ID
     */
    @ApiModelProperty("主键ID")
    private String id;
    /**
     * 数据状态（1:激活，0:禁用）
     */
    @ApiModelProperty("数据状态（1:激活，0:禁用）")
    private String status;

}
