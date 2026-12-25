package com.ilive.train.service.impl;

import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;
import com.ilive.train.entity.CourseInfo;
import com.ilive.train.mapper.CourseInfoMapper;
import com.ilive.train.service.CourseInfoService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import lombok.RequiredArgsConstructor;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.transaction.annotation.Transactional;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.ilive.train.domain.dto.CourseInfoDTO;
import com.ilive.train.domain.req.CourseInfoReq;
import com.ilive.train.domain.req.CourseInfoPageReq;
import com.ilive.train.domain.req.CourseInfoQueryReq;
import com.ilive.train.domain.converter.CourseInfoConvert;
import com.ilive.common.core.domain.ResultPage;
import com.ilive.common.core.utils.StringUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import cn.hutool.core.collection.CollUtil;

/**
 * 课程信息表（精简） 服务实现类
 * @author group3
 * @since 2026/11/19
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class CourseInfoServiceImpl extends ServiceImpl<CourseInfoMapper, CourseInfo> implements CourseInfoService {

    @Override
    @Transactional(rollbackFor = Exception.class)
    public CourseInfoDTO createCourseInfo(CourseInfoReq req) {
        CourseInfo courseInfo = CourseInfoConvert.INSTANCE.toEntity(req);
        baseMapper.insert(courseInfo);
        return CourseInfoConvert.INSTANCE.toDto(courseInfo);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public CourseInfoDTO updateCourseInfo(CourseInfoReq req) {
        CourseInfo courseInfo = CourseInfoConvert.INSTANCE.toEntity(req);
        baseMapper.updateById(courseInfo);
        return CourseInfoConvert.INSTANCE.toDto(courseInfo);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean delete(CourseInfoQueryReq req) {
        baseMapper.deleteById(req.getId());
        return true;
    }

    @Override
    public CourseInfoDTO getCourseInfoById(CourseInfoQueryReq req) {
        CourseInfo entity = baseMapper.selectById(req.getId());
        if(entity == null) return null;
        return CourseInfoConvert.INSTANCE.toDto(entity);
    }

    @Override
    public ResultPage<CourseInfoDTO> pageCourseInfo(CourseInfoPageReq req) {
        LambdaQueryWrapper<CourseInfo> wrapper = new LambdaQueryWrapper<>();
        Page<CourseInfo> page = baseMapper.selectPage(new Page<>(req.getPage(), req.getPageSize()), wrapper);
        List<CourseInfo> records = page.getRecords();
        if(CollUtil.isNotEmpty(records)){
           List<CourseInfoDTO> collect = records.stream().map(CourseInfoConvert.INSTANCE::toDto).collect(Collectors.toList());
           return new ResultPage<>(page.getCurrent(), page.getSize(), page.getPages(), page.getTotal(), collect);
        }
        return new ResultPage<>(page.getCurrent(), page.getSize(), page.getPages(), page.getTotal(), null);
    }

    @Override
    public List<CourseInfoDTO> listCourseInfo(CourseInfoQueryReq req) {
        LambdaQueryWrapper<CourseInfo> wrapper = new LambdaQueryWrapper<>();
        wrapper.like(StringUtil.isNotBlank(req.getCourseName()), CourseInfo::getCourseName, req.getCourseName())
                .orderByAsc(CourseInfo::getCourseCode);
        List<CourseInfo> records = baseMapper.selectList(wrapper);
        if(CollUtil.isNotEmpty(records)){
           return records.stream().map(CourseInfoConvert.INSTANCE::toDto).collect(Collectors.toList());
        }
        return Collections.emptyList();
    }

}
