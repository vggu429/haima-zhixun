package com.ilive.train.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.ilive.train.domain.dto.ProjectCourseRelDTO;
import com.ilive.train.entity.ProjectCourseRel;
import com.ilive.train.domain.req.ProjectCourseRelReq;
import com.ilive.train.domain.req.ProjectCourseRelPageReq;
import com.ilive.train.domain.req.ProjectCourseRelQueryReq;
import com.ilive.common.core.domain.ResultPage;

import java.util.List;

/**
 * 项目课程关联表 服务类
 * @author group3
 * @since 2026/11/19
 */
public interface ProjectCourseRelService extends IService<ProjectCourseRel>  {

    /**
     * 新建
     * @param req 新增Req
     * @return ProjectCourseRelDTO
     */
     ProjectCourseRelDTO createProjectCourseRel(ProjectCourseRelReq req);

    /**
     * 更新
     * @param req 更新Req
     * @return ProjectCourseRelDTO
     */
     ProjectCourseRelDTO updateProjectCourseRel(ProjectCourseRelReq req);

    /**
     * 删除
     * @param req 查询Req
     * @return Boolean
     */
    Boolean delete(ProjectCourseRelQueryReq req);

    /**
     * 查询单个
     * @param req 查询Req
     * @return ProjectCourseRelDTO
     */
    ProjectCourseRelDTO getProjectCourseRelById(ProjectCourseRelQueryReq req);

    /**
     * 分页查询
     * @param req 分页Req
     * @return ResultPage<ProjectCourseRelDTO>
     */
    ResultPage<ProjectCourseRelDTO> pageProjectCourseRel(ProjectCourseRelPageReq req);

    /**
     * 条件查询
     * @param req 查询Req
     * @return List<ProjectCourseRelDTO>
     */
    List<ProjectCourseRelDTO> listProjectCourseRel(ProjectCourseRelQueryReq req);

}
