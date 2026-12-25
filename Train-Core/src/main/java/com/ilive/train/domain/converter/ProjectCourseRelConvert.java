package com.ilive.train.domain.converter;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;
import com.ilive.train.domain.dto.ProjectCourseRelDTO;
import com.ilive.train.entity.ProjectCourseRel;
import com.ilive.train.domain.req.ProjectCourseRelReq;
import com.ilive.common.core.mapper.EntityMapper;

/**
 * 项目课程关联表
 * @author group3
 * @since 2026/11/19
 */
@Mapper
@ApiModel(value = "项目课程关联表数据转换对象", description = "项目课程关联表")
public interface ProjectCourseRelConvert extends EntityMapper<ProjectCourseRelDTO, ProjectCourseRel> {

    ProjectCourseRelConvert INSTANCE = Mappers.getMapper(ProjectCourseRelConvert.class);

    ProjectCourseRel toEntity(ProjectCourseRelReq req);

}
