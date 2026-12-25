package com.ilive.train.domain.converter;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;
import com.ilive.train.domain.dto.ProjectAuditLogDTO;
import com.ilive.train.entity.ProjectAuditLog;
import com.ilive.train.domain.req.ProjectAuditLogReq;
import com.ilive.common.core.mapper.EntityMapper;

/**
 * 项目审核记录表
 * @author group3
 * @since 2026/11/19
 */
@Mapper
@ApiModel(value = "项目审核记录表数据转换对象", description = "项目审核记录表")
public interface ProjectAuditLogConvert extends EntityMapper<ProjectAuditLogDTO, ProjectAuditLog> {

    ProjectAuditLogConvert INSTANCE = Mappers.getMapper(ProjectAuditLogConvert.class);

    ProjectAuditLog toEntity(ProjectAuditLogReq req);

}
