package com.ilive.train.service.impl;

import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;
import com.ilive.train.entity.ProjectAuditLog;
import com.ilive.train.mapper.ProjectAuditLogMapper;
import com.ilive.train.service.ProjectAuditLogService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import lombok.RequiredArgsConstructor;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.transaction.annotation.Transactional;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.ilive.train.domain.dto.ProjectAuditLogDTO;
import com.ilive.train.domain.req.ProjectAuditLogReq;
import com.ilive.train.domain.req.ProjectAuditLogPageReq;
import com.ilive.train.domain.req.ProjectAuditLogQueryReq;
import com.ilive.train.domain.converter.ProjectAuditLogConvert;
import com.ilive.common.core.domain.ResultPage;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import cn.hutool.core.collection.CollUtil;

/**
 * 项目审核记录表 服务实现类
 * @author group3
 * @since 2026/11/19
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class ProjectAuditLogServiceImpl extends ServiceImpl<ProjectAuditLogMapper, ProjectAuditLog> implements ProjectAuditLogService {

    @Override
    @Transactional(rollbackFor = Exception.class)
    public ProjectAuditLogDTO createProjectAuditLog(ProjectAuditLogReq req) {
        ProjectAuditLog projectAuditLog = ProjectAuditLogConvert.INSTANCE.toEntity(req);
        baseMapper.insert(projectAuditLog);
        return ProjectAuditLogConvert.INSTANCE.toDto(projectAuditLog);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public ProjectAuditLogDTO updateProjectAuditLog(ProjectAuditLogReq req) {
        ProjectAuditLog projectAuditLog = ProjectAuditLogConvert.INSTANCE.toEntity(req);
        baseMapper.updateById(projectAuditLog);
        return ProjectAuditLogConvert.INSTANCE.toDto(projectAuditLog);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean delete(ProjectAuditLogQueryReq req) {
        baseMapper.deleteById(req.getId());
        return true;
    }

    @Override
    public ProjectAuditLogDTO getProjectAuditLogById(ProjectAuditLogQueryReq req) {
        ProjectAuditLog entity = baseMapper.selectById(req.getId());
        if(entity == null) return null;
        return ProjectAuditLogConvert.INSTANCE.toDto(entity);
    }

    @Override
    public ResultPage<ProjectAuditLogDTO> pageProjectAuditLog(ProjectAuditLogPageReq req) {
        LambdaQueryWrapper<ProjectAuditLog> wrapper = new LambdaQueryWrapper<>();
        Page<ProjectAuditLog> page = baseMapper.selectPage(new Page<>(req.getPage(), req.getPageSize()), wrapper);
        List<ProjectAuditLog> records = page.getRecords();
        if(CollUtil.isNotEmpty(records)){
           List<ProjectAuditLogDTO> collect = records.stream().map(ProjectAuditLogConvert.INSTANCE::toDto).collect(Collectors.toList());
           return new ResultPage<>(page.getCurrent(), page.getSize(), page.getPages(), page.getTotal(), collect);
        }
        return new ResultPage<>(page.getCurrent(), page.getSize(), page.getPages(), page.getTotal(), null);
    }

    @Override
    public List<ProjectAuditLogDTO> listProjectAuditLog(ProjectAuditLogQueryReq req) {
        LambdaQueryWrapper<ProjectAuditLog> wrapper = new LambdaQueryWrapper<>();
        List<ProjectAuditLog> records = baseMapper.selectList(wrapper);
        if(CollUtil.isNotEmpty(records)){
           return records.stream().map(ProjectAuditLogConvert.INSTANCE::toDto).collect(Collectors.toList());
        }
        return Collections.emptyList();
    }

}
