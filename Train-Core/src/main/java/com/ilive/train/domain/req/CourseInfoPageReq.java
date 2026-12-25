package com.ilive.train.domain.req;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.*;
import com.ilive.common.core.domain.BaseQueryPage;

/**
 * 课程信息表（精简）分页查询请求入参
 * @author group3
 * @since 2026/11/19
 */
@Data
@ApiModel(value = "CourseInfo分页查询对象", description = "课程信息表（精简）")
public class CourseInfoPageReq extends BaseQueryPage {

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
