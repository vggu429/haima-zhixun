package com.ilive.train.controller;

import javax.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import com.ilive.common.core.domain.OutVo;
import com.ilive.common.core.domain.ResultPage;
import com.ilive.train.domain.dto.CourseInfoDTO;
import com.ilive.train.domain.req.CourseInfoReq;
import com.ilive.train.domain.req.CourseInfoPageReq;
import com.ilive.train.domain.req.CourseInfoQueryReq;
import com.ilive.train.service.CourseInfoService;

import java.util.List;

/**
 * 课程信息表（精简）控制器
 * @author group3
 * @since 2026/11/19
 */
@Slf4j
@RestController
@RequiredArgsConstructor
@Api(tags = "课程信息表（精简）控制器")
@RequestMapping("/api/courseInfo")
public class CourseInfoController {

    private final CourseInfoService courseInfoService;

    @ApiOperation("课程信息表（精简）新增")
    @PostMapping("/add")
    public OutVo<CourseInfoDTO> addCourseInfo(@RequestBody CourseInfoReq req) {
        return OutVo.ok(courseInfoService.createCourseInfo(req));
    }

    @ApiOperation("课程信息表（精简）更新")
    @PutMapping("/update")
    public OutVo<CourseInfoDTO> update(@RequestBody CourseInfoReq req) {
        return OutVo.ok(courseInfoService.updateCourseInfo(req));
    }

    @ApiOperation("课程信息表（精简）删除")
    @DeleteMapping("/del")
    public OutVo<Boolean> delete(CourseInfoQueryReq req) {
        return OutVo.ok(courseInfoService.delete(req));
    }

    @ApiOperation("课程信息表（精简）查询单个")
    @GetMapping("/getById")
    public OutVo<CourseInfoDTO> get(CourseInfoQueryReq req) {
        return OutVo.ok(courseInfoService.getCourseInfoById(req));
    }

    @ApiOperation("课程信息表（精简）分页查询")
    @GetMapping("/page")
    public OutVo<ResultPage<CourseInfoDTO>> page(@Valid CourseInfoPageReq req) {
        return OutVo.ok(courseInfoService.pageCourseInfo(req));
    }

    @ApiOperation("课程信息表（精简）条件查询")
    @GetMapping("/list")
    public OutVo<List<CourseInfoDTO>> list(CourseInfoQueryReq req) {
        return OutVo.ok(courseInfoService.listCourseInfo(req));
    }

}
