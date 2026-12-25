package com.ilive.train.controller;

import javax.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import com.ilive.common.core.domain.OutVo;
import com.ilive.common.core.domain.ResultPage;
import com.ilive.train.domain.dto.ProjectCourseRelDTO;
import com.ilive.train.domain.req.ProjectCourseRelReq;
import com.ilive.train.domain.req.ProjectCourseRelPageReq;
import com.ilive.train.domain.req.ProjectCourseRelQueryReq;
import com.ilive.train.service.ProjectCourseRelService;

import java.util.List;

/**
 * 项目课程关联表控制器
 * @author group3
 * @since 2026/11/19
 */
@Slf4j
@RestController
@RequiredArgsConstructor
@Api(tags = "项目课程关联表控制器")
@RequestMapping("/api/projectCourseRel")
public class ProjectCourseRelController {

    private final ProjectCourseRelService projectCourseRelService;

    @ApiOperation("项目课程关联表新增")
    @PostMapping("/add")
    public OutVo<ProjectCourseRelDTO> addProjectCourseRel(@RequestBody ProjectCourseRelReq req) {
        return OutVo.ok(projectCourseRelService.createProjectCourseRel(req));
    }

    @ApiOperation("项目课程关联表更新")
    @PutMapping("/update")
    public OutVo<ProjectCourseRelDTO> update(@RequestBody ProjectCourseRelReq req) {
        return OutVo.ok(projectCourseRelService.updateProjectCourseRel(req));
    }

    @ApiOperation("项目课程关联表删除")
    @DeleteMapping("/del")
    public OutVo<Boolean> delete(ProjectCourseRelQueryReq req) {
        return OutVo.ok(projectCourseRelService.delete(req));
    }

    @ApiOperation("项目课程关联表查询单个")
    @GetMapping("/getById")
    public OutVo<ProjectCourseRelDTO> get(ProjectCourseRelQueryReq req) {
        return OutVo.ok(projectCourseRelService.getProjectCourseRelById(req));
    }

    @ApiOperation("项目课程关联表分页查询")
    @GetMapping("/page")
    public OutVo<ResultPage<ProjectCourseRelDTO>> page(@Valid ProjectCourseRelPageReq req) {
        return OutVo.ok(projectCourseRelService.pageProjectCourseRel(req));
    }

    @ApiOperation("项目课程关联表条件查询")
    @GetMapping("/list")
    public OutVo<List<ProjectCourseRelDTO>> list(ProjectCourseRelQueryReq req) {
        return OutVo.ok(projectCourseRelService.listProjectCourseRel(req));
    }

}
