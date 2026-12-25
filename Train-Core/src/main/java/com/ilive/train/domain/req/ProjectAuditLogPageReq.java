package com.ilive.train.domain.req;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.*;
import com.ilive.common.core.domain.BaseQueryPage;

/**
 * 项目审核记录表分页查询请求入参
 * @author group3
 * @since 2026/11/19
 */
@Data
@ApiModel(value = "ProjectAuditLog分页查询对象", description = "项目审核记录表")
public class ProjectAuditLogPageReq extends BaseQueryPage {

    private static final long serialVersionUID = 1L;

    /**
     * 关联项目ID
     */
    @ApiModelProperty("关联项目ID")
    private String projectId;

}
