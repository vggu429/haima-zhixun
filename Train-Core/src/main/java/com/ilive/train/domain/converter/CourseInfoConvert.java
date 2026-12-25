package com.ilive.train.domain.converter;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;
import com.ilive.train.domain.dto.CourseInfoDTO;
import com.ilive.train.entity.CourseInfo;
import com.ilive.train.domain.req.CourseInfoReq;
import com.ilive.common.core.mapper.EntityMapper;

/**
 * 课程信息表（精简）
 * @author group3
 * @since 2026/11/19
 */
@Mapper
@ApiModel(value = "课程信息表（精简）数据转换对象", description = "课程信息表（精简）")
public interface CourseInfoConvert extends EntityMapper<CourseInfoDTO, CourseInfo> {

    CourseInfoConvert INSTANCE = Mappers.getMapper(CourseInfoConvert.class);

    CourseInfo toEntity(CourseInfoReq req);

}
