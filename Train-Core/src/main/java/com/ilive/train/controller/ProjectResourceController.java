package com.ilive.train.controller;

import com.ilive.common.core.domain.OutVo;
import com.ilive.common.core.domain.ResultPage;
import com.ilive.train.domain.dto.ProjectAuditLogDTO;
import com.ilive.train.domain.dto.ProjectResourceDTO;
import com.ilive.train.domain.req.ProjectAuditLogPageReq;
import com.ilive.train.domain.req.ProjectAuditReq;
import com.ilive.train.domain.req.ProjectCopyReq;
import com.ilive.train.domain.req.ProjectResourcePageReq;
import com.ilive.train.domain.req.ProjectResourceQueryReq;
import com.ilive.train.domain.req.ProjectResourceReq;
import com.ilive.train.service.ProjectResourceService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.validation.Valid;

/**
 * 项目资源（个人项目 / 项目广场 / 审核）控制器
 *
 * @author group3
 * @since 2026/11/19
 */
@Slf4j
@RestController
@RequiredArgsConstructor
@Api(tags = "实验一-项目资源（个人项目/项目广场/审核）")
@RequestMapping("/api/projectResource")
public class ProjectResourceController {

    private final ProjectResourceService projectResourceService;

    @ApiOperation("1. 我的项目分页列表")
    @GetMapping("/myPage")
    public OutVo<ResultPage<ProjectResourceDTO>> myPage(@Valid ProjectResourcePageReq req) {
        return OutVo.ok(projectResourceService.myPage(req));
    }

    @ApiOperation("2. 项目详情（含涉及课程）")
    @GetMapping("/getById")
    public OutVo<ProjectResourceDTO> getById(ProjectResourceQueryReq req) {
        return OutVo.ok(projectResourceService.getById(req));
    }

    @ApiOperation("3. 新增 / 编辑项目（保存为建设中）")
    @PostMapping("/saveOrUpdate")
    public OutVo<ProjectResourceDTO> saveOrUpdate(@Valid @RequestBody ProjectResourceReq req) {
        return OutVo.ok(projectResourceService.saveOrUpdate(req));
    }

    @ApiOperation("4. 提交审核")
    @PostMapping("/submitAudit")
    public OutVo<Void> submitAudit(@Valid @RequestBody ProjectAuditReq req) {
        projectResourceService.submitAudit(req);
        return OutVo.ok();
    }

    @ApiOperation("5. 项目审核记录分页")
    @GetMapping("/auditLogPage")
    public OutVo<ResultPage<ProjectAuditLogDTO>> auditLogPage(@Valid ProjectAuditLogPageReq req) {
        return OutVo.ok(projectResourceService.auditLogPage(req));
    }

    @ApiOperation("6. 项目广场（审核通过）")
    @GetMapping("/squarePage")
    public OutVo<ResultPage<ProjectResourceDTO>> squarePage(@Valid ProjectResourcePageReq req) {
        return OutVo.ok(projectResourceService.squarePage(req));
    }

    @ApiOperation("7. 待审核列表")
    @GetMapping("/auditPage")
    public OutVo<ResultPage<ProjectResourceDTO>> auditPage(@Valid ProjectResourcePageReq req) {
        return OutVo.ok(projectResourceService.auditPage(req));
    }

    @ApiOperation("8. 审核操作（通过 / 不通过）")
    @PostMapping("/audit")
    public OutVo<Void> audit(@Valid @RequestBody ProjectAuditReq req) {
        projectResourceService.audit(req);
        return OutVo.ok();
    }

    @ApiOperation("9. 逻辑删除项目")
    @PostMapping("/remove")
    public OutVo<Void> remove(@Valid @RequestBody ProjectAuditReq req) {
        projectResourceService.remove(req.getId());
        return OutVo.ok();
    }

    @ApiOperation("10. 复制项目（拷贝主表 + 课程 + 附件 + 阶段，生成建设中新项目）")
    @PostMapping("/copy")
    public OutVo<ProjectResourceDTO> copy(@Valid @RequestBody ProjectCopyReq req) {
        return OutVo.ok(projectResourceService.copyProject(req));
    }

    @ApiOperation("11. 禁用已公开项目（下架）")
    @PostMapping("/disable")
    public OutVo<Void> disable(@Valid @RequestBody ProjectAuditReq req) {
        projectResourceService.changeVisible(req.getId(), true);
        return OutVo.ok();
    }

    @ApiOperation("12. 恢复启用已禁用项目（恢复本校公开）")
    @PostMapping("/enable")
    public OutVo<Void> enable(@Valid @RequestBody ProjectAuditReq req) {
        projectResourceService.changeVisible(req.getId(), false);
        return OutVo.ok();
    }

}
