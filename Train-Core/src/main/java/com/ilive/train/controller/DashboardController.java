package com.ilive.train.controller;

import com.ilive.common.core.domain.OutVo;
import com.ilive.common.core.domain.ResultPage;
import com.ilive.train.domain.dto.dashboard.DashboardStatusStatDTO;
import com.ilive.train.domain.dto.dashboard.DashboardTodoDTO;
import com.ilive.train.domain.dto.dashboard.DashboardTrendPointDTO;
import com.ilive.train.service.DashboardService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * 首页看板控制器：状态统计 / 提交趋势 / 待办事项
 *
 * @author group3
 * @since 2026/12/09
 */
@Slf4j
@RestController
@RequiredArgsConstructor
@Api(tags = "实验四-首页看板")
@RequestMapping("/api/dashboard")
public class DashboardController {

    private final DashboardService dashboardService;

    @ApiOperation("1. 各项目状态当前数量统计")
    @GetMapping("/status-stats")
    public OutVo<List<DashboardStatusStatDTO>> statusStats() {
        return OutVo.ok(dashboardService.statusStats());
    }

    @ApiOperation("2. 近 N 天项目提交趋势")
    @GetMapping("/trend")
    public OutVo<List<DashboardTrendPointDTO>> trend(@RequestParam(required = false) Integer days) {
        return OutVo.ok(dashboardService.trend(days));
    }

    @ApiOperation("3. 待办事项分页（待审核项目）")
    @GetMapping("/todos")
    public OutVo<ResultPage<DashboardTodoDTO>> todos(@RequestParam(required = false) Integer page,
                                                     @RequestParam(required = false) Integer size,
                                                     @RequestParam(required = false) String categoryId) {
        return OutVo.ok(dashboardService.todoPage(page, size, categoryId));
    }
}
