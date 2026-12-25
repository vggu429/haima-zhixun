package com.ilive.train.domain.req;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.*;
import com.ilive.common.core.domain.BaseQuery;

/**
 * 项目资源主表（个人项目 / 项目广场）查询请求入参
 * @author group3
 * @since 2026/11/19
 */
@Data
@ApiModel(value = "ProjectResource查询对象", description = "项目资源主表（个人项目 / 项目广场）")
public class ProjectResourceQueryReq extends BaseQuery {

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
