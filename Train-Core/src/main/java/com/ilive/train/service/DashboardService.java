package com.ilive.train.service;

import com.ilive.common.core.domain.ResultPage;
import com.ilive.train.domain.dto.dashboard.DashboardDictItemDTO;
import com.ilive.train.domain.dto.dashboard.DashboardStatusStatDTO;
import com.ilive.train.domain.dto.dashboard.DashboardTodoDTO;
import com.ilive.train.domain.dto.dashboard.DashboardTrendPointDTO;

import java.util.List;

/**
 * 首页看板服务：状态统计 / 提交趋势 / 待办事项 / 字典项
 *
 * @author group3
 * @since 2026/12/09
 */
public interface DashboardService {

    /**
     * 各项目状态当前数量统计
     */
    List<DashboardStatusStatDTO> statusStats();

    /**
     * 近 N 天项目提交趋势（按天聚合，空日期补 0）
     *
     * @param days 天数，兜底 7，上限 30
     */
    List<DashboardTrendPointDTO> trend(Integer days);

    /**
     * 待办事项分页（待审核项目）
     *
     * @param page       页码
     * @param size       每页条数
     * @param categoryId 分类筛选（本期领域为字符串字典，参数保留兼容）
     */
    ResultPage<DashboardTodoDTO> todoPage(Integer page, Integer size, String categoryId);

    /**
     * 字典项列表（按类型）
     *
     * @param type 字典类型，如 category 应用领域
     */
    List<DashboardDictItemDTO> dictItems(String type);

    /**
     * 新增一个字典项（运行期写入内存字典，重启恢复默认）
     *
     * @param item 字典项，id 由后端生成；parentId 为 0 表示根节点
     * @return 写入后的字典项（含生成的 id）
     */
    DashboardDictItemDTO addDictItem(DashboardDictItemDTO item);
}
