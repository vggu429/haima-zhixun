package com.ilive.train.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import com.ilive.train.entity.ProjectResource;

/**
 * 项目资源主表（个人项目 / 项目广场）Mapper接口
 * @author group3
 * @since 2026/11/19
 */
@Mapper
public interface ProjectResourceMapper extends BaseMapper<ProjectResource> {

}
