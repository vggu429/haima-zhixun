package com.ilive.train.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.ilive.train.domain.dto.ProjectAuditLogDTO;
import com.ilive.train.entity.ProjectAuditLog;
import com.ilive.train.domain.req.ProjectAuditLogReq;
import com.ilive.train.domain.req.ProjectAuditLogPageReq;
import com.ilive.train.domain.req.ProjectAuditLogQueryReq;
import com.ilive.common.core.domain.ResultPage;

import java.util.List;

/**
 * 项目审核记录表 服务类
 * @author group3
 * @since 2026/11/19
 */
public interface ProjectAuditLogService extends IService<ProjectAuditLog>  {

    /**
     * 新建
     * @param req 新增Req
     * @return ProjectAuditLogDTO
     */
     ProjectAuditLogDTO createProjectAuditLog(ProjectAuditLogReq req);

    /**
     * 更新
     * @param req 更新Req
     * @return ProjectAuditLogDTO
     */
     ProjectAuditLogDTO updateProjectAuditLog(ProjectAuditLogReq req);

    /**
     * 删除
     * @param req 查询Req
     * @return Boolean
     */
    Boolean delete(ProjectAuditLogQueryReq req);

    /**
     * 查询单个
     * @param req 查询Req
     * @return ProjectAuditLogDTO
     */
    ProjectAuditLogDTO getProjectAuditLogById(ProjectAuditLogQueryReq req);

    /**
     * 分页查询
     * @param req 分页Req
     * @return ResultPage<ProjectAuditLogDTO>
     */
    ResultPage<ProjectAuditLogDTO> pageProjectAuditLog(ProjectAuditLogPageReq req);

    /**
     * 条件查询
     * @param req 查询Req
     * @return List<ProjectAuditLogDTO>
     */
    List<ProjectAuditLogDTO> listProjectAuditLog(ProjectAuditLogQueryReq req);

}
