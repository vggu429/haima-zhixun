package com.ilive.train.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import com.ilive.train.entity.ProjectAuditLog;

/**
 * 项目审核记录表Mapper接口
 * @author group3
 * @since 2026/11/19
 */
@Mapper
public interface ProjectAuditLogMapper extends BaseMapper<ProjectAuditLog> {

}
