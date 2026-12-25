package com.ilive.train.service.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.ilive.common.core.domain.ResultPage;
import com.ilive.common.core.utils.StringUtil;
import com.ilive.train.base.utils.DateUtil;
import com.ilive.train.domain.dto.dashboard.DashboardDictItemDTO;
import com.ilive.train.domain.dto.dashboard.DashboardStatusStatDTO;
import com.ilive.train.domain.dto.dashboard.DashboardTodoDTO;
import com.ilive.train.domain.dto.dashboard.DashboardTrendPointDTO;
import com.ilive.train.entity.ProjectResource;
import com.ilive.train.mapper.ProjectResourceMapper;
import com.ilive.train.service.DashboardService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.stream.Collectors;

/**
 * 首页看板服务实现
 *
 * @author group3
 * @since 2026/12/09
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class DashboardServiceImpl extends ServiceImpl<ProjectResourceMapper, ProjectResource> implements DashboardService {

    // ===== 项目状态（与 ProjectResourceServiceImpl 保持一致） =====
    private static final String STATUS_DRAFT = "DRAFT";
    private static final String STATUS_REVIEW = "REVIEW";
    private static final String STATUS_REJECT = "REJECT";
    private static final String STATUS_APPROVED = "APPROVED";

    /** 趋势天数兜底值 */
    private static final int DEFAULT_DAYS = 7;
    /** 趋势天数上限 */
    private static final int MAX_DAYS = 30;
    /** 待办每页条数兜底值 */
    private static final int DEFAULT_PAGE_SIZE = 10;
    /** 待办每页条数上限 */
    private static final int MAX_PAGE_SIZE = 100;

    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern(DateUtil.YYYY_MM_DD);

    // ===== 应用领域二级字典：学院（根，parentId=null）→ 专业/方向（叶子）=====
    private static final String DICT_TYPE_CATEGORY = "category";

    /** 学院名称，顺序对应学院 id = 1..n */
    private static final String[] COLLEGE_NAMES = {"电子与信息学院", "智能制造学院", "数字商务学院"};

    /** 每个专业：{叶子专业 id, 所属学院 id}，与 MAJOR_NAMES 一一对应 */
    private static final long[][] MAJOR_IDS = {
        {101L, 1L}, {102L, 1L}, {103L, 1L}, {104L, 1L},
        {201L, 2L}, {202L, 2L},
        {301L, 3L}, {302L, 3L},
    };

    /** 专业名称；其中"电子与信息"与项目表 fieldCategory 现有值对齐，选中可回连真实项目 */
    private static final String[] MAJOR_NAMES = {
        "软件工程", "电子与信息", "人工智能", "物联网工程",
        "智能制造", "机械工程",
        "电子商务", "大数据技术",
    };

    /** 学院-专业固定字典（id 全局唯一），dictItems 直接返回它的副本 */
    private static final List<DashboardDictItemDTO> CATEGORY_TREE = buildCategoryTree();

    /** 叶子专业 id → 专业名称，待办按它把 categoryId 回连到项目 fieldCategory */
    private static final Map<Long, String> CATEGORY_LEAF_NAMES = buildLeafNames();

    private static List<DashboardDictItemDTO> buildCategoryTree() {
        List<DashboardDictItemDTO> list = new ArrayList<>();

        for (int i = 0; i < COLLEGE_NAMES.length; i++) {
            DashboardDictItemDTO college = new DashboardDictItemDTO();
            college.setId((long) (i + 1));
            college.setType(DICT_TYPE_CATEGORY);
            college.setCode(COLLEGE_NAMES[i]);
            college.setLabel(COLLEGE_NAMES[i]);
            college.setParentId(null); // 根节点
            list.add(college);
        }

        for (int i = 0; i < MAJOR_NAMES.length; i++) {
            DashboardDictItemDTO major = new DashboardDictItemDTO();
            major.setId(MAJOR_IDS[i][0]);
            major.setType(DICT_TYPE_CATEGORY);
            major.setCode(MAJOR_NAMES[i]);
            major.setLabel(MAJOR_NAMES[i]);
            major.setParentId(MAJOR_IDS[i][1]); // 挂到所属学院
            list.add(major);
        }
        return list;
    }

    private static Map<Long, String> buildLeafNames() {
        Map<Long, String> map = new HashMap<>();
        for (int i = 0; i < MAJOR_NAMES.length; i++) {
            map.put(MAJOR_IDS[i][0], MAJOR_NAMES[i]);
        }
        return map;
    }

    /**
     * 运行期可写字典：初始内容为固定 CATEGORY_TREE，新增项写进这里，GET 即可查到。
     * 用 CopyOnWriteArrayList 保证并发读多写少下的线程安全；重启后恢复默认。
     */
    private final CopyOnWriteArrayList<DashboardDictItemDTO> categoryStore =
            new CopyOnWriteArrayList<>(CATEGORY_TREE);

    @Override
    public List<DashboardStatusStatDTO> statusStats() {
        List<ProjectResource> list = baseMapper.selectList(activeWrapper());
        Map<String, Long> countByStatus = list.stream()
                .collect(Collectors.groupingBy(ProjectResource::getProjectStatus, Collectors.counting()));

        String[] statusOrder = {STATUS_DRAFT, STATUS_REVIEW, STATUS_REJECT, STATUS_APPROVED};
        List<DashboardStatusStatDTO> result = new ArrayList<>(statusOrder.length);
        for (String status : statusOrder) {
            DashboardStatusStatDTO dto = new DashboardStatusStatDTO();
            dto.setStatus(status);
            dto.setCount(countByStatus.getOrDefault(status, 0L).intValue());
            // 昨日同状态口径本期未接入，置 null，前端展示「较昨日 —」
            dto.setYesterday(null);
            result.add(dto);
        }
        return result;
    }

    @Override
    public List<DashboardTrendPointDTO> trend(Integer daysParam) {
        int days = (daysParam == null || daysParam < 1) ? DEFAULT_DAYS : Math.min(daysParam, MAX_DAYS);
        LocalDate today = LocalDate.now();
        LocalDate start = today.minusDays(days - 1);

        List<ProjectResource> list = baseMapper.selectList(activeWrapper());
        Map<String, Long> countByDate = new LinkedHashMap<>();
        for (ProjectResource resource : list) {
            String createdDate = resource.getCreatedDate();
            if (StringUtil.isBlank(createdDate) || createdDate.length() < 10) {
                continue;
            }
            String dateKey = createdDate.substring(0, 10);
            countByDate.merge(dateKey, 1L, Long::sum);
        }

        List<DashboardTrendPointDTO> result = new ArrayList<>(days);
        for (LocalDate date = start; !date.isAfter(today); date = date.plusDays(1)) {
            String dateKey = date.format(DATE_FORMATTER);
            DashboardTrendPointDTO point = new DashboardTrendPointDTO();
            point.setDate(dateKey);
            point.setCount(countByDate.getOrDefault(dateKey, 0L).intValue());
            result.add(point);
        }
        return result;
    }

    @Override
    public ResultPage<DashboardTodoDTO> todoPage(Integer pageParam, Integer sizeParam, String categoryId) {
        long current = (pageParam == null || pageParam < 1) ? 1 : pageParam;
        long size = (sizeParam == null || sizeParam < 1) ? DEFAULT_PAGE_SIZE : Math.min(sizeParam, MAX_PAGE_SIZE);

        LambdaQueryWrapper<ProjectResource> wrapper = activeWrapper()
                .eq(ProjectResource::getProjectStatus, STATUS_REVIEW)
                .orderByDesc(ProjectResource::getCreatedDate)
                .orderByDesc(ProjectResource::getId);

        // 级联回传的是叶子专业 id（前端 check-strategy=child），映射回应用领域名称再过滤
        String majorName = resolveMajorName(categoryId);
        if (majorName != null) {
            wrapper.eq(ProjectResource::getFieldCategory, majorName);
        }

        List<ProjectResource> all = baseMapper.selectList(wrapper);

        long total = all.size();
        int from = (int) Math.min((current - 1) * size, total);
        int to = (int) Math.min(from + size, total);
        List<ProjectResource> records = CollUtil.isEmpty(all) ? Collections.emptyList() : all.subList(from, to);

        List<DashboardTodoDTO> data = records.stream().map(resource -> {
            DashboardTodoDTO dto = new DashboardTodoDTO();
            dto.setId(resource.getId());
            dto.setTitle(resource.getProjectTitle());
            dto.setCategoryName(resource.getFieldCategory());
            dto.setSubmitter(resource.getCreatorName());
            dto.setCreatedAt(resource.getCreatedDate());
            return dto;
        }).collect(Collectors.toList());

        long pageCount = size == 0 ? 0 : (total + size - 1) / size;
        return new ResultPage<>(current, size, pageCount, total, data);
    }

    @Override
    public List<DashboardDictItemDTO> dictItems(String type) {
        // 仅提供应用领域（category）二级字典；其他类型返回空列表，避免前端拿不到选项时报错
        if (!DICT_TYPE_CATEGORY.equalsIgnoreCase(StringUtil.trim(type))) {
            return Collections.emptyList();
        }
        // 返回运行期字典副本，外部修改不影响内部 store
        return new ArrayList<>(categoryStore);
    }

    @Override
    public DashboardDictItemDTO addDictItem(DashboardDictItemDTO item) {
        if (item == null) {
            throw new IllegalArgumentException("字典项不能为空");
        }
        if (!DICT_TYPE_CATEGORY.equalsIgnoreCase(StringUtil.trim(item.getType()))) {
            // 当前仅维护应用领域字典，其他类型暂不支持
            throw new IllegalArgumentException("当前仅支持 category 应用领域字典");
        }
        String code = StringUtil.trim(item.getCode());
        String label = StringUtil.trim(item.getLabel());
        if (StringUtil.isBlank(code) || StringUtil.isBlank(label)) {
            throw new IllegalArgumentException("代码与显示文案不能为空");
        }

        // 生成全局唯一新 id：取当前最大 id + 1，避免与现有学院/专业冲突
        long maxId = 0L;
        for (DashboardDictItemDTO dto : categoryStore) {
            if (dto.getId() != null && dto.getId() > maxId) {
                maxId = dto.getId();
            }
        }

        DashboardDictItemDTO saved = new DashboardDictItemDTO();
        saved.setId(maxId + 1);
        saved.setType(DICT_TYPE_CATEGORY);
        saved.setCode(code);
        saved.setLabel(label);
        // 父级为空或 0 表示根节点（存 null），其余保留父级 id
        Long parentId = item.getParentId();
        saved.setParentId((parentId == null || parentId == 0L) ? null : parentId);

        categoryStore.add(saved);
        return saved;
    }

    /**
     * 把级联回传的字典项 id 解析为名称；
     * 为空、非数字或 store 中不存在时返回 null（调用方据此不过滤，保持原结果）。
     * 从运行期 categoryStore 查找，初始专业与新增字典项都能解析。
     */
    private String resolveMajorName(String categoryId) {
        if (StringUtil.isBlank(categoryId)) {
            return null;
        }
        long id;
        try {
            id = Long.parseLong(categoryId.trim());
        } catch (NumberFormatException e) {
            return null;
        }
        for (DashboardDictItemDTO dto : categoryStore) {
            if (dto.getId() != null && dto.getId() == id) {
                return dto.getLabel();
            }
        }
        return null;
    }

    /**
     * 有效数据公共条件：激活状态、未逻辑删除。租户 / 平台过滤由 MP 拦截器按请求头自动追加。
     */
    private LambdaQueryWrapper<ProjectResource> activeWrapper() {
        return new LambdaQueryWrapper<ProjectResource>()
                .eq(ProjectResource::getStatus, "1")
                .eq(ProjectResource::getDelFlag, "0");
    }
}
