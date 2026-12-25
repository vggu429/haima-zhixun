package com.ilive.train.domain.converter;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;
import com.ilive.train.domain.dto.ProjectResourceDTO;
import com.ilive.train.entity.ProjectResource;
import com.ilive.train.domain.req.ProjectResourceReq;
import com.ilive.common.core.mapper.EntityMapper;

/**
 * 项目资源主表（个人项目 / 项目广场）
 * @author group3
 * @since 2026/11/19
 */
@Mapper
@ApiModel(value = "项目资源主表（个人项目 / 项目广场）数据转换对象", description = "项目资源主表（个人项目 / 项目广场）")
public interface ProjectResourceConvert extends EntityMapper<ProjectResourceDTO, ProjectResource> {

    ProjectResourceConvert INSTANCE = Mappers.getMapper(ProjectResourceConvert.class);

    ProjectResource toEntity(ProjectResourceReq req);

}
