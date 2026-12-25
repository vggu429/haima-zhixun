package com.ilive.train.controller;

import com.ilive.common.core.domain.OutVo;
import com.ilive.train.domain.dto.dashboard.DashboardDictItemDTO;
import com.ilive.train.service.DashboardService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * 字典项控制器（看板筛选用）
 *
 * @author group3
 * @since 2026/12/09
 */
@Slf4j
@RestController
@RequiredArgsConstructor
@Api(tags = "实验四-字典项")
@RequestMapping("/api/dict")
public class DictController {

    private final DashboardService dashboardService;

    @ApiOperation("按类型查询字典项")
    @GetMapping("/items")
    public OutVo<List<DashboardDictItemDTO>> items(@RequestParam(required = false) String type) {
        return OutVo.ok(dashboardService.dictItems(type));
    }

    @ApiOperation("新增字典项")
    @PostMapping("/items")
    public OutVo<DashboardDictItemDTO> add(@RequestBody DashboardDictItemDTO item) {
        return OutVo.ok(dashboardService.addDictItem(item));
    }
}
