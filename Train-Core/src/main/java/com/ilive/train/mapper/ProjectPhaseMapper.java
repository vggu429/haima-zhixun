package com.ilive.train.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import com.ilive.train.entity.ProjectPhase;

/**
 * 阶段任务 Mapper 接口（自关联两层：阶段 → 任务）
 *
 * @author group3
 * @since 2026/12/11
 */
@Mapper
public interface ProjectPhaseMapper extends BaseMapper<ProjectPhase> {
}
