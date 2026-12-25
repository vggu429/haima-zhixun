package com.ilive.train.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.ilive.common.core.domain.ResultPage;
import com.ilive.train.domain.dto.ProjectResourceDTO;
import com.ilive.train.domain.dto.ProjectAuditLogDTO;
import com.ilive.train.entity.ProjectResource;
import com.ilive.train.domain.req.ProjectResourceReq;
import com.ilive.train.domain.req.ProjectResourcePageReq;
import com.ilive.train.domain.req.ProjectResourceQueryReq;
import com.ilive.train.domain.req.ProjectAuditReq;
import com.ilive.train.domain.req.ProjectAuditLogPageReq;
import com.ilive.train.domain.req.ProjectCopyReq;

/**
 * 项目资源主表（个人项目 / 项目广场）服务类
 * @author group3
 * @since 2026/11/19
 */
public interface ProjectResourceService extends IService<ProjectResource> {

    /**
     * 1. 我的项目分页列表（课程建设者视角，本期不校验归属）
     */
    ResultPage<ProjectResourceDTO> myPage(ProjectResourcePageReq req);

    /**
     * 2. 项目详情（含涉及课程列表）
     */
    ProjectResourceDTO getById(ProjectResourceQueryReq req);

    /**
     * 3. 新增 / 编辑项目，保存后状态为建设中（DRAFT）
     */
    ProjectResourceDTO saveOrUpdate(ProjectResourceReq req);

    /**
     * 4. 提交审核：DRAFT / REJECT -> REVIEW，写一条 SUBMIT 审核记录
     */
    void submitAudit(ProjectAuditReq req);

    /**
     * 5. 项目审核记录分页
     */
    ResultPage<ProjectAuditLogDTO> auditLogPage(ProjectAuditLogPageReq req);

    /**
     * 6. 项目广场：只查审核通过（APPROVED）
     */
    ResultPage<ProjectResourceDTO> squarePage(ProjectResourcePageReq req);

    /**
     * 7. 待审核列表：只查待审核（REVIEW，本期暂不按学院过滤）
     */
    ResultPage<ProjectResourceDTO> auditPage(ProjectResourcePageReq req);

    /**
     * 8. 审核操作：通过 -> APPROVED，不通过 -> REJECT，写审核记录
     */
    void audit(ProjectAuditReq req);

    /**
     * 9. 逻辑删除项目（del_flag 置 1）
     */
    void remove(String id);

    /**
     * 10. 复制项目：拷贝主表字段 + 涉及课程 + 资料附件 + 阶段任务，生成建设中（DRAFT）新项目。
     *
     * @param req 源项目 ID + 新项目名称（选填）
     * @return 新项目详情
     */
    ProjectResourceDTO copyProject(ProjectCopyReq req);

    /**
     * 11. 公开项目禁用 / 恢复启用。
     * 禁用：APPROVED -> DISABLED（下架，不再进入广场）；启用：DISABLED -> APPROVED（恢复本校公开）。
     *
     * @param id     项目 ID
     * @param disable true 禁用，false 恢复启用
     */
    void changeVisible(String id, boolean disable);

}
