package com.ilive.train.controller;

import javax.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import com.ilive.common.core.domain.OutVo;
import com.ilive.common.core.domain.ResultPage;
import com.ilive.train.domain.dto.ProjectAuditLogDTO;
import com.ilive.train.domain.req.ProjectAuditLogReq;
import com.ilive.train.domain.req.ProjectAuditLogPageReq;
import com.ilive.train.domain.req.ProjectAuditLogQueryReq;
import com.ilive.train.service.ProjectAuditLogService;

import java.util.List;

/**
 * 项目审核记录表控制器
 * @author group3
 * @since 2026/11/19
 */
@Slf4j
@RestController
@RequiredArgsConstructor
@Api(tags = "项目审核记录表控制器")
@RequestMapping("/api/projectAuditLog")
public class ProjectAuditLogController {

    private final ProjectAuditLogService projectAuditLogService;

    @ApiOperation("项目审核记录表新增")
    @PostMapping("/add")
    public OutVo<ProjectAuditLogDTO> addProjectAuditLog(@RequestBody ProjectAuditLogReq req) {
        return OutVo.ok(projectAuditLogService.createProjectAuditLog(req));
    }

    @ApiOperation("项目审核记录表更新")
    @PutMapping("/update")
    public OutVo<ProjectAuditLogDTO> update(@RequestBody ProjectAuditLogReq req) {
        return OutVo.ok(projectAuditLogService.updateProjectAuditLog(req));
    }

    @ApiOperation("项目审核记录表删除")
    @DeleteMapping("/del")
    public OutVo<Boolean> delete(ProjectAuditLogQueryReq req) {
        return OutVo.ok(projectAuditLogService.delete(req));
    }

    @ApiOperation("项目审核记录表查询单个")
    @GetMapping("/getById")
    public OutVo<ProjectAuditLogDTO> get(ProjectAuditLogQueryReq req) {
        return OutVo.ok(projectAuditLogService.getProjectAuditLogById(req));
    }

    @ApiOperation("项目审核记录表分页查询")
    @GetMapping("/page")
    public OutVo<ResultPage<ProjectAuditLogDTO>> page(@Valid ProjectAuditLogPageReq req) {
        return OutVo.ok(projectAuditLogService.pageProjectAuditLog(req));
    }

    @ApiOperation("项目审核记录表条件查询")
    @GetMapping("/list")
    public OutVo<List<ProjectAuditLogDTO>> list(ProjectAuditLogQueryReq req) {
        return OutVo.ok(projectAuditLogService.listProjectAuditLog(req));
    }

}
