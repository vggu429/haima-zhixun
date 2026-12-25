package com.ilive.train.service.impl;

import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;
import com.ilive.train.entity.ProjectCourseRel;
import com.ilive.train.mapper.ProjectCourseRelMapper;
import com.ilive.train.service.ProjectCourseRelService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import lombok.RequiredArgsConstructor;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.transaction.annotation.Transactional;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.ilive.train.domain.dto.ProjectCourseRelDTO;
import com.ilive.train.domain.req.ProjectCourseRelReq;
import com.ilive.train.domain.req.ProjectCourseRelPageReq;
import com.ilive.train.domain.req.ProjectCourseRelQueryReq;
import com.ilive.train.domain.converter.ProjectCourseRelConvert;
import com.ilive.common.core.domain.ResultPage;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import cn.hutool.core.collection.CollUtil;

/**
 * 项目课程关联表 服务实现类
 * @author group3
 * @since 2026/11/19
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class ProjectCourseRelServiceImpl extends ServiceImpl<ProjectCourseRelMapper, ProjectCourseRel> implements ProjectCourseRelService {

    @Override
    @Transactional(rollbackFor = Exception.class)
    public ProjectCourseRelDTO createProjectCourseRel(ProjectCourseRelReq req) {
        ProjectCourseRel projectCourseRel = ProjectCourseRelConvert.INSTANCE.toEntity(req);
        baseMapper.insert(projectCourseRel);
        return ProjectCourseRelConvert.INSTANCE.toDto(projectCourseRel);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public ProjectCourseRelDTO updateProjectCourseRel(ProjectCourseRelReq req) {
        ProjectCourseRel projectCourseRel = ProjectCourseRelConvert.INSTANCE.toEntity(req);
        baseMapper.updateById(projectCourseRel);
        return ProjectCourseRelConvert.INSTANCE.toDto(projectCourseRel);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean delete(ProjectCourseRelQueryReq req) {
        baseMapper.deleteById(req.getId());
        return true;
    }

    @Override
    public ProjectCourseRelDTO getProjectCourseRelById(ProjectCourseRelQueryReq req) {
        ProjectCourseRel entity = baseMapper.selectById(req.getId());
        if(entity == null) return null;
        return ProjectCourseRelConvert.INSTANCE.toDto(entity);
    }

    @Override
    public ResultPage<ProjectCourseRelDTO> pageProjectCourseRel(ProjectCourseRelPageReq req) {
        LambdaQueryWrapper<ProjectCourseRel> wrapper = new LambdaQueryWrapper<>();
        Page<ProjectCourseRel> page = baseMapper.selectPage(new Page<>(req.getPage(), req.getPageSize()), wrapper);
        List<ProjectCourseRel> records = page.getRecords();
        if(CollUtil.isNotEmpty(records)){
           List<ProjectCourseRelDTO> collect = records.stream().map(ProjectCourseRelConvert.INSTANCE::toDto).collect(Collectors.toList());
           return new ResultPage<>(page.getCurrent(), page.getSize(), page.getPages(), page.getTotal(), collect);
        }
        return new ResultPage<>(page.getCurrent(), page.getSize(), page.getPages(), page.getTotal(), null);
    }

    @Override
    public List<ProjectCourseRelDTO> listProjectCourseRel(ProjectCourseRelQueryReq req) {
        LambdaQueryWrapper<ProjectCourseRel> wrapper = new LambdaQueryWrapper<>();
        List<ProjectCourseRel> records = baseMapper.selectList(wrapper);
        if(CollUtil.isNotEmpty(records)){
           return records.stream().map(ProjectCourseRelConvert.INSTANCE::toDto).collect(Collectors.toList());
        }
        return Collections.emptyList();
    }

}
