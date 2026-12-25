package com.ilive.train.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import com.ilive.train.entity.CourseInfo;

/**
 * 课程信息表（精简）Mapper接口
 * @author group3
 * @since 2026/11/19
 */
@Mapper
public interface CourseInfoMapper extends BaseMapper<CourseInfo> {

}
