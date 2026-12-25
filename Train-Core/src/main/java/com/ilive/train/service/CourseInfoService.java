package com.ilive.train.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.ilive.train.domain.dto.CourseInfoDTO;
import com.ilive.train.entity.CourseInfo;
import com.ilive.train.domain.req.CourseInfoReq;
import com.ilive.train.domain.req.CourseInfoPageReq;
import com.ilive.train.domain.req.CourseInfoQueryReq;
import com.ilive.common.core.domain.ResultPage;

import java.util.List;

/**
 * 课程信息表（精简） 服务类
 * @author group3
 * @since 2026/11/19
 */
public interface CourseInfoService extends IService<CourseInfo>  {

    /**
     * 新建
     * @param req 新增Req
     * @return CourseInfoDTO
     */
     CourseInfoDTO createCourseInfo(CourseInfoReq req);

    /**
     * 更新
     * @param req 更新Req
     * @return CourseInfoDTO
     */
     CourseInfoDTO updateCourseInfo(CourseInfoReq req);

    /**
     * 删除
     * @param req 查询Req
     * @return Boolean
     */
    Boolean delete(CourseInfoQueryReq req);

    /**
     * 查询单个
     * @param req 查询Req
     * @return CourseInfoDTO
     */
    CourseInfoDTO getCourseInfoById(CourseInfoQueryReq req);

    /**
     * 分页查询
     * @param req 分页Req
     * @return ResultPage<CourseInfoDTO>
     */
    ResultPage<CourseInfoDTO> pageCourseInfo(CourseInfoPageReq req);

    /**
     * 条件查询
     * @param req 查询Req
     * @return List<CourseInfoDTO>
     */
    List<CourseInfoDTO> listCourseInfo(CourseInfoQueryReq req);

}
