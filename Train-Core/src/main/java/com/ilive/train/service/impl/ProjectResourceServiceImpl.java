package com.ilive.train.service.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import com.ilive.common.api.domain.dto.buser.LoginRoleDTO;
import com.ilive.common.api.domain.dto.others.CurrentUser;
import com.ilive.common.core.context.TenantContextHolder;
import com.ilive.common.core.domain.ResultPage;
import com.ilive.common.core.enums.RoleEnum;
import com.ilive.common.core.exception.BizException;
import com.ilive.common.core.utils.RequestUtil;
import com.ilive.common.core.utils.StringUtil;
import com.ilive.train.base.utils.DateUtil;
import com.ilive.train.base.utils.TokenUtil;
import com.ilive.train.domain.converter.CourseInfoConvert;
import com.ilive.train.domain.converter.ProjectResourceConvert;
import com.ilive.train.domain.dto.CourseInfoDTO;
import com.ilive.train.domain.dto.PhaseTaskDTO;
import com.ilive.train.domain.dto.ProjectAuditLogDTO;
import com.ilive.train.domain.dto.ProjectFileDTO;
import com.ilive.train.domain.dto.ProjectResourceDTO;
import com.ilive.train.domain.req.ProjectAuditLogPageReq;
import com.ilive.train.domain.req.ProjectAuditReq;
import com.ilive.train.domain.req.ProjectCopyReq;
import com.ilive.train.domain.req.ProjectResourcePageReq;
import com.ilive.train.domain.req.ProjectResourceQueryReq;
import com.ilive.train.domain.req.ProjectResourceReq;
import com.ilive.train.entity.CourseInfo;
import com.ilive.train.entity.ProjectAuditLog;
import com.ilive.train.entity.ProjectCourseRel;
import com.ilive.train.entity.ProjectFile;
import com.ilive.train.entity.ProjectPhase;
import com.ilive.train.entity.ProjectResource;
import com.ilive.train.mapper.CourseInfoMapper;
import com.ilive.train.mapper.ProjectAuditLogMapper;
import com.ilive.train.mapper.ProjectCourseRelMapper;
import com.ilive.train.mapper.ProjectFileMapper;
import com.ilive.train.mapper.ProjectPhaseMapper;
import com.ilive.train.mapper.ProjectResourceMapper;
import com.ilive.train.security.SecurityUtils;
import com.ilive.train.security.auth.AuthInterceptor;
import com.ilive.train.security.auth.LocalTokenService;
import com.ilive.train.service.ProjectResourceService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import javax.servlet.http.HttpServletRequest;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.stream.Collectors;

/**
 * 项目资源主表（个人项目 / 项目广场）服务实现类
 *
 * @author group3
 * @since 2026/11/19
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class ProjectResourceServiceImpl extends ServiceImpl<ProjectResourceMapper, ProjectResource> implements ProjectResourceService {

    // ===== 项目状态 =====
    /** 建设中 */
    private static final String STATUS_DRAFT = "DRAFT";
    /** 待审核 */
    private static final String STATUS_REVIEW = "REVIEW";
    /** 审核不通过 */
    private static final String STATUS_REJECT = "REJECT";
    /** 审核通过（本校公开） */
    private static final String STATUS_APPROVED = "APPROVED";
    /** 已禁用（公开后被下架） */
    private static final String STATUS_DISABLED = "DISABLED";

    // ===== 审核记录动作 =====
    /** 提交审核 */
    private static final String ACTION_SUBMIT = "SUBMIT";
    /** 审核通过 */
    private static final String ACTION_APPROVE = "APPROVE";
    /** 审核驳回 */
    private static final String ACTION_REJECT = "REJECT";

    // ===== 审核结果 =====
    private static final String RESULT_APPROVED = "APPROVED";
    private static final String RESULT_REJECTED = "REJECTED";

    /**
     * 阶段任务模板：每段为 [阶段ID, 阶段名称, 子任务ID, 子任务名称, ...]。
     * 阶段任务表接入前，按项目状态派生两层任务树；接入后替换为真实任务数据。
     */
    private static final String[][] PHASE_TEMPLATE = {
            {"p1", "需求与选题", "p1-1", "需求分析与选题立项", "p1-2", "团队分工与实施计划"},
            {"p2", "设计与实现", "p2-1", "方案设计与技术选型", "p2-2", "功能开发与联调"},
            {"p3", "测试与验收", "p3-1", "自测与优化", "p3-2", "成果整理与提交"},
    };

    /** 兜底操作账号 */
    private static final String DEFAULT_ACCOUNT = "group3";

    /** 默认每页条数（pageSize 未传或非法时兜底） */
    private static final int DEFAULT_PAGE_SIZE = 10;
    /** 每页最大条数，防止一次性拉取超大结果集拖垮数据库 */
    private static final int MAX_PAGE_SIZE = 100;

    private final ProjectCourseRelMapper projectCourseRelMapper;
    private final CourseInfoMapper courseInfoMapper;
    private final ProjectAuditLogMapper projectAuditLogMapper;
    private final ProjectFileMapper projectFileMapper;
    private final ProjectPhaseMapper projectPhaseMapper;
    private final TokenUtil tokenUtil;
    private final JdbcTemplate jdbcTemplate;

    /**
     * 是否通过 Feign 调用用户服务解析当前登录人。
     * 本环境用户服务不可达时置为 false：直接按匿名占位兜底，避免连接超时阻塞审核/我的列表。
     */
    @Value("${train.feign.user-resolve-enabled:true}")
    private boolean feignUserResolveEnabled;

    // ==================== 1. 我的项目分页 ====================
    @Override
    public ResultPage<ProjectResourceDTO> myPage(ProjectResourcePageReq req) {
        // 落地实验一预留项：有登录态时强制按当前登录人 creatorId 过滤，只返回本人项目。
        // 以当前登录人 ID 覆盖前端传入的 creatorId，避免通过入参越权查看他人项目。
        CurrentUser currentUser = safeCurrentUser();
        if (currentUser != null && currentUser.getId() != null) {
            req.setCreatorId(currentUser.getId());
        }
        // 无 token / 获取登录人失败（currentUser 为 null）：不强制过滤、不抛异常，保持无登录态联调可用
        return pageByCondition(req, null);
    }

    // ==================== 6. 项目广场（审核通过） ====================
    @Override
    public ResultPage<ProjectResourceDTO> squarePage(ProjectResourcePageReq req) {
        // 状态由接口固定，忽略前端传入的 projectStatus，避免形成 APPROVED AND REVIEW 这类矛盾条件
        req.setProjectStatus(null);
        // global 全域：跨租户取平台全部已公开项目；self 本校（默认）：走租户拦截器按当前租户隔离
        if ("global".equalsIgnoreCase(req.getScope())) {
            return globalSquarePage(req);
        }
        return pageByCondition(req, STATUS_APPROVED);
    }

    /**
     * 全域广场：绕过 MyBatis-Plus 租户行级拦截器，跨租户统计已公开（APPROVED）项目。
     * 平台编码、删除标记、状态条件在 SQL 内显式补齐，保证隔离口径一致。
     */
    private ResultPage<ProjectResourceDTO> globalSquarePage(ProjectResourcePageReq req) {
        long current = req.getPage() < 1 ? 1 : req.getPage();
        long size = req.getPageSize() < 1 ? DEFAULT_PAGE_SIZE : Math.min(req.getPageSize(), MAX_PAGE_SIZE);

        StringBuilder where = new StringBuilder(
                " WHERE del_flag = '0' AND status = '1' AND platform_code = 'TRAIN' AND project_status = 'APPROVED'"
                // 全域广场仅展示作者选择“全域公开(ALL)”的项目；SCHOOL 仅在本校租户广场可见。
                // 历史数据 public_scope 非空（建表默认 ALL），此处对 NULL 按 ALL 兜底，避免老数据从全域消失。
                + " AND (public_scope = 'ALL' OR public_scope IS NULL)");
        List<Object> params = new ArrayList<>();

        if (StringUtil.isNotBlank(req.getProjectTitle())) {
            where.append(" AND project_title LIKE ?");
            params.add("%" + req.getProjectTitle() + "%");
        }
        appendInClause(where, params, "field_category", req.getFieldCategoryList());
        appendInClause(where, params, "practice_mode", req.getPracticeModeList());
        appendInClause(where, params, "practice_env", req.getPracticeEnvList());
        if (req.getHoursMin() != null) {
            where.append(" AND practice_hours >= ?");
            params.add(req.getHoursMin());
        }
        if (req.getHoursMax() != null) {
            where.append(" AND practice_hours <= ?");
            params.add(req.getHoursMax());
        }

        Long total = jdbcTemplate.queryForObject("SELECT COUNT(*) FROM t_project_resource" + where,
                Long.class, params.toArray());
        long totalCount = total == null ? 0 : total;
        long pages = size == 0 ? 0 : (totalCount + size - 1) / size;

        // 排序子句由后端按白名单选择，不直接拼接前端输入：cite 引用最多，其余按最新发布
        String orderBy = "cite".equalsIgnoreCase(req.getSortBy())
                ? " ORDER BY cite_count DESC, created_date DESC, id DESC"
                : " ORDER BY created_date DESC, id DESC";
        String pageSql = "SELECT * FROM t_project_resource" + where
                + orderBy + " LIMIT ?, ?";
        List<Object> pageParams = new ArrayList<>(params);
        pageParams.add((current - 1) * size);
        pageParams.add(size);

        List<ProjectResource> records = jdbcTemplate.query(pageSql,
                BeanPropertyRowMapper.newInstance(ProjectResource.class), pageParams.toArray());
        List<ProjectResourceDTO> data = records.stream()
                .map(ProjectResourceConvert.INSTANCE::toDto)
                .collect(Collectors.toList());
        return new ResultPage<>(current, size, pages, totalCount, data);
    }

    /** 拼接 IN 条件：集合非空时按列名生成 (?, ?) 占位并逐个加参数 */
    private void appendInClause(StringBuilder where, List<Object> params, String column, List<String> values) {
        if (CollUtil.isEmpty(values)) {
            return;
        }
        where.append(" AND ").append(column).append(" IN (")
                .append(values.stream().map(v -> "?").collect(Collectors.joining(", ")))
                .append(")");
        params.addAll(values);
    }

    // ==================== 7. 待审核列表 ====================
    @Override
    public ResultPage<ProjectResourceDTO> auditPage(ProjectResourcePageReq req) {
        CurrentUser user = safeCurrentUser();
        // 审核模块仅院级管理者可访问
        checkAuditRole(user);
        // 院级数据隔离：只有在通过真实用户服务（Feign/UAA）解析到当前登录人时，才按其学院编码隔离；
        // 本地演示登录（feign 解析关闭）下，orgCode 只是内置演示账号常量，并非库内真实学院，
        // 若强行等值过滤，会把其他学院以及匿名 / 早期创建的待审项目全部挡掉，导致审核列表为空。
        if (feignUserResolveEnabled && user != null && StringUtil.isNotBlank(user.getOrgCode())) {
            req.setOrgCode(user.getOrgCode());
        }
        // 状态由前端页签指定（待审核 / 本校公开 / 审核不通过）；不传则不限状态，查全部
        return pageByCondition(req, req.getProjectStatus());
    }

    /**
     * 通用分页查询
     *
     * @param req       查询条件
     * @param status    指定项目状态（可为空，表示不限制）
     */
    private ResultPage<ProjectResourceDTO> pageByCondition(ProjectResourcePageReq req, String status) {
        // 分页入参兜底：BaseQueryPage 的 page/pageSize 为原始 int，未传时为 0，
        // 直接构造 Page 会产生非法分页，这里统一校正；pageSize 同时限制上限，防止超大分页拖垮数据库。
        long current = req.getPage() < 1 ? 1 : req.getPage();
        long size = req.getPageSize() < 1 ? DEFAULT_PAGE_SIZE : Math.min(req.getPageSize(), MAX_PAGE_SIZE);

        LambdaQueryWrapper<ProjectResource> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(ProjectResource::getStatus, "1")
                .eq(ProjectResource::getDelFlag, "0")
                .eq(StringUtil.isNotBlank(status), ProjectResource::getProjectStatus, status)
                .like(StringUtil.isNotBlank(req.getProjectTitle()), ProjectResource::getProjectTitle, req.getProjectTitle())
                // 应用领域：多选非空时 IN，否则回退单值等值
                .in(CollUtil.isNotEmpty(req.getFieldCategoryList()), ProjectResource::getFieldCategory, req.getFieldCategoryList())
                .eq(CollUtil.isEmpty(req.getFieldCategoryList()) && StringUtil.isNotBlank(req.getFieldCategory()),
                        ProjectResource::getFieldCategory, req.getFieldCategory())
                // 实训方式：多选优先，否则单值等值
                .in(CollUtil.isNotEmpty(req.getPracticeModeList()), ProjectResource::getPracticeMode, req.getPracticeModeList())
                .eq(CollUtil.isEmpty(req.getPracticeModeList()) && StringUtil.isNotBlank(req.getPracticeMode()),
                        ProjectResource::getPracticeMode, req.getPracticeMode())
                // 实训环境：多选优先，否则单值等值
                .in(CollUtil.isNotEmpty(req.getPracticeEnvList()), ProjectResource::getPracticeEnv, req.getPracticeEnvList())
                .eq(CollUtil.isEmpty(req.getPracticeEnvList()) && StringUtil.isNotBlank(req.getPracticeEnv()),
                        ProjectResource::getPracticeEnv, req.getPracticeEnv())
                .eq(StringUtil.isNotBlank(req.getProjectStatus()), ProjectResource::getProjectStatus, req.getProjectStatus())
                // 创建人 ID 精确等值（Long 类型，仅判空）；creatorName 仍为模糊，二者可同时生效
                .eq(req.getCreatorId() != null, ProjectResource::getCreatorId, req.getCreatorId())
                .like(StringUtil.isNotBlank(req.getCreatorName()), ProjectResource::getCreatorName, req.getCreatorName())
                .eq(StringUtil.isNotBlank(req.getOrgCode()), ProjectResource::getOrgCode, req.getOrgCode())
                // 学时区间：下限含、上限含，任一端口非空即拼条件
                .ge(req.getHoursMin() != null, ProjectResource::getPracticeHours, req.getHoursMin())
                .le(req.getHoursMax() != null, ProjectResource::getPracticeHours, req.getHoursMax())
                // 排序：默认创建时间倒序；「引用最多」按 cite_count 倒序。均追加创建时间、id 兜底，保证分页顺序确定。
                .orderByDesc("cite".equalsIgnoreCase(req.getSortBy()), ProjectResource::getCiteCount)
                .orderByDesc(ProjectResource::getCreatedDate)
                .orderByDesc(ProjectResource::getId);

        Page<ProjectResource> page = baseMapper.selectPage(new Page<>(current, size), wrapper);
        List<ProjectResource> records = page.getRecords();
        List<ProjectResourceDTO> data = CollUtil.isEmpty(records) ? Collections.emptyList()
                : records.stream().map(ProjectResourceConvert.INSTANCE::toDto).collect(Collectors.toList());
        return new ResultPage<>(page.getCurrent(), page.getSize(), page.getPages(), page.getTotal(), data);
    }

    // ==================== 2. 项目详情 ====================
    @Override
    public ProjectResourceDTO getById(ProjectResourceQueryReq req) {
        ProjectResource entity = baseMapper.selectById(req.getId());
        if (entity == null) {
            throw new BizException("项目不存在或已删除");
        }
        ProjectResourceDTO dto = ProjectResourceConvert.INSTANCE.toDto(entity);
        dto.setCourses(listCoursesByProjectId(entity.getId()));
        dto.setFiles(buildFiles(entity));
        // 阶段任务：表内有真实数据时组装两层树，否则按项目状态回退模板演示结构
        List<PhaseTaskDTO> realPhases = listPhasesTree(entity.getId());
        dto.setPhases(CollUtil.isEmpty(realPhases) ? buildPhases(entity.getProjectStatus()) : realPhases);
        return dto;
    }

    // ==================== 3. 新增 / 编辑 ====================
    @Override
    @Transactional(rollbackFor = Exception.class)
    public ProjectResourceDTO saveOrUpdate(ProjectResourceReq req) {
        CurrentUser user = safeCurrentUser();
        ProjectResource entity = ProjectResourceConvert.INSTANCE.toEntity(req);

        if (StringUtil.isBlank(req.getId())) {
            // 新增：状态固定为建设中
            entity.setId(UUID.randomUUID().toString().replace("-", ""));
            entity.setProjectStatus(STATUS_DRAFT);
            entity.setSubmitTimes(0);
            entity.setStatus("1");
            entity.setDelFlag("0");
            // 公开范围非空约束：未选择时默认本校公开
            if (StringUtil.isBlank(entity.getPublicScope())) {
                entity.setPublicScope("SCHOOL");
            }
            fillCreator(entity, user);
            baseMapper.insert(entity);
        } else {
            // 编辑：仅建设中 / 不通过状态允许修改
            ProjectResource old = baseMapper.selectById(req.getId());
            if (old == null) {
                throw new BizException("项目不存在或已删除");
            }
            if (!STATUS_DRAFT.equals(old.getProjectStatus()) && !STATUS_REJECT.equals(old.getProjectStatus())) {
                throw new BizException("当前状态不可编辑，请提交审核通过后再操作");
            }
            entity.setId(old.getId());
            // 用显式 set 更新可编辑字段：前端把某字段清空（传 null）也必须落库，
            // 而 updateById 默认只更新非空字段，会造成"清空无效"。
            // 状态、提交次数、创建人、审核信息不在 set 列表内，编辑时天然保留原值。
            String login = SecurityUtils.getCurrentUserLogin().orElse(DEFAULT_ACCOUNT);
            baseMapper.update(null, new LambdaUpdateWrapper<ProjectResource>()
                    .eq(ProjectResource::getId, old.getId())
                    .set(ProjectResource::getProjectTitle, req.getProjectTitle())
                    .set(ProjectResource::getFieldCategory, req.getFieldCategory())
                    .set(ProjectResource::getPracticeMode, req.getPracticeMode())
                    .set(ProjectResource::getPracticeHours, req.getPracticeHours())
                    .set(ProjectResource::getTechTags, req.getTechTags())
                    .set(ProjectResource::getCoverImage, req.getCoverImage())
                    .set(ProjectResource::getProjectIntro, req.getProjectIntro())
                    .set(ProjectResource::getIntroVideo, req.getIntroVideo())
                    .set(ProjectResource::getTeamName, req.getTeamName())
                    .set(ProjectResource::getPracticeEnv, req.getPracticeEnv())
                    .set(ProjectResource::getPublicScope, StringUtil.isNotBlank(req.getPublicScope())
                            ? req.getPublicScope()
                            : (StringUtil.isNotBlank(old.getPublicScope()) ? old.getPublicScope() : "SCHOOL"))
                    .set(ProjectResource::getLastModifiedBy, login)
                    .set(ProjectResource::getLastModifiedDate, DateUtil.formatYMDHMS(LocalDateTime.now())));
        }

        // 维护项目-课程关联及主表冗余字段
        saveCourseRels(entity.getId(), req.getCourseIds(), user);
        // 维护项目资料附件与阶段任务树
        saveFiles(entity.getId(), req.getFiles(), user);
        savePhases(entity.getId(), req.getPhases(), user);

        return getById(buildQueryReq(entity.getId()));
    }

    // ==================== 4. 提交审核 ====================
    @Override
    @Transactional(rollbackFor = Exception.class)
    public void submitAudit(ProjectAuditReq req) {
        ProjectResource project = checkExists(req.getId());
        if (!STATUS_DRAFT.equals(project.getProjectStatus()) && !STATUS_REJECT.equals(project.getProjectStatus())) {
            throw new BizException("当前状态不可提交审核");
        }
        CurrentUser current = safeCurrentUser();
        String login = SecurityUtils.getCurrentUserLogin().orElse(DEFAULT_ACCOUNT);
        LambdaUpdateWrapper<ProjectResource> wrapper = new LambdaUpdateWrapper<ProjectResource>()
                .eq(ProjectResource::getId, project.getId())
                .set(ProjectResource::getProjectStatus, STATUS_REVIEW)
                .set(ProjectResource::getSubmitTimes, (project.getSubmitTimes() == null ? 0 : project.getSubmitTimes()) + 1)
                // 重新提交时清空上一轮审核结果，避免待审核列表还带着旧驳回意见和审核时间
                .set(ProjectResource::getAuditUserId, null)
                .set(ProjectResource::getAuditUserName, null)
                .set(ProjectResource::getAuditTime, null)
                .set(ProjectResource::getAuditRemark, null)
                .set(ProjectResource::getLastModifiedBy, login)
                .set(ProjectResource::getLastModifiedDate, DateUtil.formatYMDHMS(LocalDateTime.now()));
        // 回填早期匿名创建时缺失的学院 / 创建人元数据，避免后续按学院隔离时这些记录被漏掉
        if (current != null) {
            if (StringUtil.isBlank(project.getOrgCode()) && StringUtil.isNotBlank(current.getOrgCode())) {
                wrapper.set(ProjectResource::getOrgCode, current.getOrgCode());
            }
            if (StringUtil.isBlank(project.getOrgName()) && StringUtil.isNotBlank(current.getOrgName())) {
                wrapper.set(ProjectResource::getOrgName, current.getOrgName());
            }
            if (StringUtil.isBlank(project.getCreatorName()) && StringUtil.isNotBlank(current.getUserName())) {
                wrapper.set(ProjectResource::getCreatorName, current.getUserName());
            }
            if (current.getId() != null && project.getCreatorId() == null) {
                wrapper.set(ProjectResource::getCreatorId, current.getId());
            }
        }
        baseMapper.update(null, wrapper);

        writeAuditLog(project, ACTION_SUBMIT, null, null, current);
    }

    // ==================== 8. 审核操作 ====================
    @Override
    @Transactional(rollbackFor = Exception.class)
    public void audit(ProjectAuditReq req) {
        ProjectResource project = checkExists(req.getId());
        if (!STATUS_REVIEW.equals(project.getProjectStatus())) {
            throw new BizException("仅待审核状态的项目可以审核");
        }
        CurrentUser user = safeCurrentUser();
        checkAuditRole(user);
        // 仅审核不通过必填理由；审核通过时意见可留空
        if (ACTION_REJECT.equals(req.getAuditResult()) && StringUtil.isBlank(req.getAuditComment())) {
            throw new BizException("审核不通过时，请填写不通过原因");
        }
        String auditorId = (user == null || user.getId() == null) ? null : String.valueOf(user.getId());
        String auditorName = user == null ? null : user.getUserName();
        LocalDateTime auditTime = LocalDateTime.now();

        if (ACTION_APPROVE.equals(req.getAuditResult())) {
            project.setProjectStatus(STATUS_APPROVED);
            project.setAuditUserId(auditorId);
            project.setAuditUserName(auditorName);
            project.setAuditTime(auditTime);
            project.setAuditRemark(req.getAuditComment());
            baseMapper.updateById(project);
            writeAuditLog(project, ACTION_APPROVE, RESULT_APPROVED, req.getAuditComment(), user);
        } else if (ACTION_REJECT.equals(req.getAuditResult())) {
            project.setProjectStatus(STATUS_REJECT);
            project.setAuditUserId(auditorId);
            project.setAuditUserName(auditorName);
            project.setAuditTime(auditTime);
            project.setAuditRemark(req.getAuditComment());
            baseMapper.updateById(project);
            writeAuditLog(project, ACTION_REJECT, RESULT_REJECTED, req.getAuditComment(), user);
        } else {
            throw new BizException("审核结果不合法，仅支持 APPROVE / REJECT");
        }
    }

    // ==================== 9. 逻辑删除 ====================
    @Override
    @Transactional(rollbackFor = Exception.class)
    public void remove(String id) {
        ProjectResource project = checkExists(id);
        String login = SecurityUtils.getCurrentUserLogin().orElse(DEFAULT_ACCOUNT);
        baseMapper.update(null, new LambdaUpdateWrapper<ProjectResource>()
                .eq(ProjectResource::getId, project.getId())
                .set(ProjectResource::getDelFlag, "1")
                .set(ProjectResource::getLastModifiedBy, login)
                .set(ProjectResource::getLastModifiedDate, DateUtil.formatYMDHMS(LocalDateTime.now())));
        // 级联清理子表：资料附件、阶段任务（关联表随主项目一并移除）
        projectFileMapper.delete(new LambdaQueryWrapper<ProjectFile>().eq(ProjectFile::getProjectId, project.getId()));
        projectPhaseMapper.delete(new LambdaQueryWrapper<ProjectPhase>().eq(ProjectPhase::getProjectId, project.getId()));
    }

    // ==================== 10. 复制项目 ====================
    @Override
    @Transactional(rollbackFor = Exception.class)
    public ProjectResourceDTO copyProject(ProjectCopyReq req) {
        ProjectResource source = checkExists(req.getId());
        ProjectResourceDTO src = getById(buildQueryReq(req.getId()));

        ProjectResourceReq copy = new ProjectResourceReq();
        String newTitle = StringUtil.isNotBlank(req.getProjectTitle())
                ? req.getProjectTitle().trim()
                : source.getProjectTitle() + "（副本）";
        copy.setProjectTitle(newTitle);
        copy.setFieldCategory(source.getFieldCategory());
        copy.setPracticeMode(source.getPracticeMode());
        copy.setPracticeHours(source.getPracticeHours());
        copy.setTechTags(source.getTechTags());
        copy.setCoverImage(source.getCoverImage());
        copy.setProjectIntro(source.getProjectIntro());
        copy.setIntroVideo(source.getIntroVideo());
        copy.setTeamName(source.getTeamName());
        copy.setPracticeEnv(source.getPracticeEnv());
        copy.setPublicScope(source.getPublicScope());

        // 涉及课程：按课程 ID 列表复制
        if (CollUtil.isNotEmpty(src.getCourses())) {
            copy.setCourseIds(src.getCourses().stream()
                    .map(CourseInfoDTO::getId)
                    .filter(StringUtil::isNotBlank)
                    .collect(Collectors.toList()));
        }

        // 资料附件：去掉主表冗余的封面 / 视频伪条目，清空源 ID 让保存时重新生成
        List<ProjectFileDTO> copyFiles = new ArrayList<>();
        if (CollUtil.isNotEmpty(src.getFiles())) {
            for (ProjectFileDTO file : src.getFiles()) {
                if (file == null || StringUtil.isBlank(file.getFileUrl())) {
                    continue;
                }
                if (file.getId() != null && (file.getId().endsWith("-cover") || file.getId().endsWith("-video"))) {
                    continue;
                }
                ProjectFileDTO f = new ProjectFileDTO();
                f.setFileName(file.getFileName());
                f.setFileDescription(file.getFileDescription());
                f.setFileUrl(file.getFileUrl());
                f.setFileSize(file.getFileSize());
                f.setFileType(file.getFileType());
                f.setFileExtension(file.getFileExtension());
                f.setSortOrder(file.getSortOrder());
                copyFiles.add(f);
            }
        }
        copy.setFiles(copyFiles);

        // 阶段任务树：递归清空源节点 ID / 父 ID，保存时重新生成主键与层级关系
        copy.setPhases(clonePhasesForCopy(src.getPhases()));

        return saveOrUpdate(copy);
    }

    /** 递归克隆阶段任务树，剔除源主键与父级关联，保存时重新生成；阶段与任务字段一并保留 */
    private List<PhaseTaskDTO> clonePhasesForCopy(List<PhaseTaskDTO> phases) {
        if (CollUtil.isEmpty(phases)) {
            return Collections.emptyList();
        }
        List<PhaseTaskDTO> result = new ArrayList<>();
        for (PhaseTaskDTO node : phases) {
            if (node == null || StringUtil.isBlank(node.getName())) {
                continue;
            }
            PhaseTaskDTO copyNode = new PhaseTaskDTO();
            copyNode.setName(node.getName());
            copyNode.setStudyHours(node.getStudyHours());
            copyNode.setPhaseDescription(node.getPhaseDescription());
            copyNode.setTaskDescription(node.getTaskDescription());
            copyNode.setTaskType(node.getTaskType());
            copyNode.setRole(node.getRole());
            copyNode.setSkillPoints(node.getSkillPoints());
            copyNode.setResultTemplateUrl(node.getResultTemplateUrl());
            copyNode.setStatus("TODO");
            copyNode.setChildren(clonePhasesForCopy(node.getChildren()));
            result.add(copyNode);
        }
        return result;
    }

    // ==================== 11. 禁用 / 恢复启用 ====================
    @Override
    @Transactional(rollbackFor = Exception.class)
    public void changeVisible(String id, boolean disable) {
        ProjectResource project = checkExists(id);
        String current = project.getProjectStatus();
        String target;
        if (disable) {
            if (!STATUS_APPROVED.equals(current)) {
                throw new BizException("仅已公开的项目可以禁用");
            }
            target = STATUS_DISABLED;
        } else {
            if (!STATUS_DISABLED.equals(current)) {
                throw new BizException("仅已禁用的项目可以恢复启用");
            }
            target = STATUS_APPROVED;
        }
        String login = SecurityUtils.getCurrentUserLogin().orElse(DEFAULT_ACCOUNT);
        baseMapper.update(null, new LambdaUpdateWrapper<ProjectResource>()
                .eq(ProjectResource::getId, project.getId())
                .set(ProjectResource::getProjectStatus, target)
                .set(ProjectResource::getLastModifiedBy, login)
                .set(ProjectResource::getLastModifiedDate, DateUtil.formatYMDHMS(LocalDateTime.now())));
    }

    // ==================== 5. 审核记录分页 ====================
    @Override
    public ResultPage<ProjectAuditLogDTO> auditLogPage(ProjectAuditLogPageReq req) {
        // 审核历史属审核模块，仅院级管理者可访问
        checkAuditRole(safeCurrentUser());
        LambdaQueryWrapper<ProjectAuditLog> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(StringUtil.isNotBlank(req.getProjectId()), ProjectAuditLog::getProjectId, req.getProjectId())
                .orderByDesc(ProjectAuditLog::getCreatedDate);
        Page<ProjectAuditLog> page = projectAuditLogMapper.selectPage(
                new Page<>(req.getPage(), req.getPageSize()), wrapper);
        List<ProjectAuditLog> records = page.getRecords();
        List<ProjectAuditLogDTO> data = CollUtil.isEmpty(records) ? Collections.emptyList()
                : records.stream().map(this::toAuditLogDto).collect(Collectors.toList());
        return new ResultPage<>(page.getCurrent(), page.getSize(), page.getPages(), page.getTotal(), data);
    }

    // ==================== 私有辅助方法 ====================

    /**
     * 审核权限校验：仅院级管理者（MANAGER）可进入审核模块。
     * 未登录 / 登录态解析不到角色时直接拒绝；有登录态但角色不符同样抛无权限异常。
     */
    private void checkAuditRole(CurrentUser user) {
        if (user == null || CollUtil.isEmpty(user.getRoles())) {
            throw new BizException("未登录或登录已失效，无审核权限");
        }
        List<LoginRoleDTO> roles = user.getRoles();
        boolean isManager = roles.stream().anyMatch(role ->
                RoleEnum.EDU_MANAGER.getCode().equals(role.getCode())
                        || RoleEnum.EDU_MANAGER.getCode().equals(role.getRoleRepresentCode()));
        if (!isManager) {
            throw new BizException("无审核权限，仅院级管理者可审核");
        }
    }

    /** 校验项目存在且未删除 */
    private ProjectResource checkExists(String id) {
        ProjectResource project = baseMapper.selectById(id);
        if (project == null || "1".equals(project.getDelFlag())) {
            throw new BizException("项目不存在或已删除");
        }
        return project;
    }

    /** 填充创建人 / 租户 / 平台 / 学院等基础字段 */
    private void fillCreator(ProjectResource entity, CurrentUser user) {
        entity.setSaasId(resolveSaasId(user));
        entity.setPlatformCode(resolvePlatformCode());
        entity.setOrgCode(user == null ? null : user.getOrgCode());
        entity.setOrgName(user == null ? null : user.getOrgName());
        entity.setCreatorId(user == null ? null : user.getId());
        entity.setCreatorName(user == null ? null : user.getUserName());
        String login = SecurityUtils.getCurrentUserLogin().orElse(DEFAULT_ACCOUNT);
        entity.setCreatedBy(login);
        entity.setLastModifiedBy(login);
    }

    /**
     * 解析租户 ID：优先当前登录人，其次线程上下文，最后走与租户拦截器一致的 RequestUtil 默认值（无上下文时为 0）。
     * 保证入库值与拦截器查询条件取值口径一致，避免无登录态联调时查不到自己写入的数据。
     */
    private Long resolveSaasId(CurrentUser user) {
        Long fromUser = user == null ? null : user.getSaasId();
        Long val = fromUser != null ? fromUser : TenantContextHolder.getSaasId();
        return RequestUtil.getSaasId(val);
    }

    /** 解析平台编码：优先线程上下文，最后走与平台拦截器一致的 RequestUtil 默认值（无上下文时为空串）。 */
    private String resolvePlatformCode() {
        return RequestUtil.getPlateformCode(TenantContextHolder.getPlatformCode());
    }

    /** 维护项目-课程关联，并回写主表课程名称 / ID 冗余 */
    private void saveCourseRels(String projectId, List<String> courseIds, CurrentUser user) {
        // 先清空旧关联
        projectCourseRelMapper.delete(new LambdaQueryWrapper<ProjectCourseRel>()
                .eq(ProjectCourseRel::getProjectId, projectId));

        if (CollUtil.isEmpty(courseIds)) {
            // 清空冗余：updateById 只更新非空字段，清空必须用显式 set(null)
            String login = SecurityUtils.getCurrentUserLogin().orElse(DEFAULT_ACCOUNT);
            baseMapper.update(null, new LambdaUpdateWrapper<ProjectResource>()
                    .eq(ProjectResource::getId, projectId)
                    .set(ProjectResource::getCourseSummary, null)
                    .set(ProjectResource::getCourseSummaryIds, null)
                    .set(ProjectResource::getLastModifiedBy, login)
                    .set(ProjectResource::getLastModifiedDate, DateUtil.formatYMDHMS(LocalDateTime.now())));
            return;
        }

        List<CourseInfo> courses = courseInfoMapper.selectBatchIds(courseIds);
        Map<String, String> courseNameMap = new HashMap<>(courses.size());
        for (CourseInfo course : courses) {
            courseNameMap.put(course.getId(), course.getCourseName());
        }

        List<String> idList = new ArrayList<>();
        List<String> nameList = new ArrayList<>();
        for (String courseId : courseIds) {
            String courseName = courseNameMap.get(courseId);
            ProjectCourseRel rel = new ProjectCourseRel();
            rel.setId(UUID.randomUUID().toString().replace("-", ""));
            rel.setProjectId(projectId);
            rel.setCourseId(courseId);
            rel.setCourseName(courseName);
            rel.setOrgCode(user == null ? null : user.getOrgCode());
            rel.setSaasId(resolveSaasId(user));
            rel.setPlatformCode(resolvePlatformCode());
            rel.setStatus("1");
            rel.setDelFlag("0");
            String login = SecurityUtils.getCurrentUserLogin().orElse(DEFAULT_ACCOUNT);
            rel.setCreatedBy(login);
            rel.setLastModifiedBy(login);
            projectCourseRelMapper.insert(rel);

            idList.add(courseId);
            if (StringUtil.isNotBlank(courseName)) {
                nameList.add(courseName);
            }
        }

        ProjectResource update = new ProjectResource();
        update.setId(projectId);
        update.setCourseSummaryIds(String.join(",", idList));
        update.setCourseSummary(String.join(",", nameList));
        baseMapper.updateById(update);
    }

    /** 查询项目关联的课程列表（详情回显） */
    private List<CourseInfoDTO> listCoursesByProjectId(String projectId) {
        List<ProjectCourseRel> rels = projectCourseRelMapper.selectList(
                new LambdaQueryWrapper<ProjectCourseRel>().eq(ProjectCourseRel::getProjectId, projectId));
        if (CollUtil.isEmpty(rels)) {
            return Collections.emptyList();
        }
        List<String> courseIds = rels.stream().map(ProjectCourseRel::getCourseId).collect(Collectors.toList());
        List<CourseInfo> courses = courseInfoMapper.selectBatchIds(courseIds);
        return courses.stream().map(CourseInfoConvert.INSTANCE::toDto).collect(Collectors.toList());
    }

    /**
     * 组装项目资料列表：先取附件表登记的资料项，再叠加主表冗余的封面图、说明视频。
     */
    private List<ProjectFileDTO> buildFiles(ProjectResource entity) {
        List<ProjectFileDTO> files = listFilesByProjectId(entity.getId());
        if (StringUtil.isNotBlank(entity.getCoverImage())) {
            ProjectFileDTO cover = new ProjectFileDTO();
            cover.setId(entity.getId() + "-cover");
            cover.setFileName("项目封面");
            cover.setFileUrl(entity.getCoverImage());
            cover.setFileType("IMAGE");
            files.add(cover);
        }
        if (StringUtil.isNotBlank(entity.getIntroVideo())) {
            ProjectFileDTO video = new ProjectFileDTO();
            video.setId(entity.getId() + "-video");
            video.setFileName("说明视频");
            video.setFileUrl(entity.getIntroVideo());
            video.setFileType("VIDEO");
            files.add(video);
        }
        return files;
    }

    /** 查询项目附件表登记的资料项（按排序号升序） */
    private List<ProjectFileDTO> listFilesByProjectId(String projectId) {
        List<ProjectFile> records = projectFileMapper.selectList(
                new LambdaQueryWrapper<ProjectFile>().eq(ProjectFile::getProjectId, projectId)
                        .orderByAsc(ProjectFile::getSortOrder)
                        .orderByAsc(ProjectFile::getId));
        if (CollUtil.isEmpty(records)) {
            return new ArrayList<>();
        }
        return records.stream().map(this::toFileDto).collect(Collectors.toList());
    }

    private ProjectFileDTO toFileDto(ProjectFile entity) {
        ProjectFileDTO dto = new ProjectFileDTO();
        dto.setId(entity.getId());
        dto.setFileName(entity.getFileName());
        dto.setFileDescription(entity.getFileDescription());
        dto.setFileUrl(entity.getFileUrl());
        dto.setFileSize(entity.getFileSize());
        dto.setFileType(entity.getFileType());
        dto.setFileExtension(entity.getFileExtension());
        dto.setSortOrder(entity.getSortOrder());
        return dto;
    }

    /**
     * 保存项目资料附件：先清旧附件再整批重插（与课程关联同口径，整包覆盖提交）。
     * 封面图、说明视频走主表字段，不在本表重复登记。
     */
    private void saveFiles(String projectId, List<ProjectFileDTO> files, CurrentUser user) {
        projectFileMapper.delete(new LambdaQueryWrapper<ProjectFile>()
                .eq(ProjectFile::getProjectId, projectId));
        if (CollUtil.isEmpty(files)) {
            return;
        }
        String login = SecurityUtils.getCurrentUserLogin().orElse(DEFAULT_ACCOUNT);
        int sort = 0;
        for (ProjectFileDTO file : files) {
            if (file == null || StringUtil.isBlank(file.getFileUrl())) {
                continue;
            }
            ProjectFile entity = new ProjectFile();
            entity.setId(StringUtil.isBlank(file.getId()) ? UUID.randomUUID().toString().replace("-", "") : file.getId());
            entity.setProjectId(projectId);
            entity.setFileName(StringUtil.isBlank(file.getFileName()) ? "未命名资料" : file.getFileName());
            // fileDescription 正常落库；fileExtension 为前端按文件名派生的后缀，不入库
            entity.setFileDescription(file.getFileDescription());
            entity.setFileSize(file.getFileSize());
            entity.setFileType(StringUtil.isBlank(file.getFileType()) ? "FILE" : file.getFileType());
            entity.setFileExtension(file.getFileExtension());
            entity.setFileUrl(file.getFileUrl());
            entity.setSortOrder(sort++);
            entity.setSaasId(resolveSaasId(user));
            entity.setPlatformCode(resolvePlatformCode());
            entity.setStatus("1");
            entity.setDelFlag("0");
            entity.setCreatedBy(login);
            entity.setLastModifiedBy(login);
            projectFileMapper.insert(entity);
        }
    }

    /**
     * 保存阶段任务树：整包覆盖提交。
     * 阶段行 level=1（parent_id 为空）；任务行 level=2，parent_id 指向所属阶段 id。
     * 旧兼容列（task_desc / deliverable / duration_hours / phase_status）同步写入，保证历史读取口径不变。
     */
    private void savePhases(String projectId, List<PhaseTaskDTO> phases, CurrentUser user) {
        projectPhaseMapper.delete(new LambdaQueryWrapper<ProjectPhase>()
                .eq(ProjectPhase::getProjectId, projectId));
        if (CollUtil.isEmpty(phases)) {
            return;
        }
        String login = SecurityUtils.getCurrentUserLogin().orElse(DEFAULT_ACCOUNT);
        int phaseSort = 0;
        for (PhaseTaskDTO phase : phases) {
            if (phase == null || StringUtil.isBlank(phase.getName())) {
                continue;
            }
            String phaseId = StringUtil.isBlank(phase.getId())
                    ? UUID.randomUUID().toString().replace("-", "") : phase.getId();
            String phaseStatus = StringUtil.isBlank(phase.getStatus()) ? "TODO" : phase.getStatus();

            ProjectPhase phaseEntity = new ProjectPhase();
            phaseEntity.setId(phaseId);
            phaseEntity.setProjectId(projectId);
            phaseEntity.setParentId(null);
            phaseEntity.setLevel(1);
            phaseEntity.setSortOrder(phaseSort++);
            phaseEntity.setPhaseName(phase.getName());
            phaseEntity.setStudyHours(phase.getStudyHours());
            phaseEntity.setPhaseDescription(phase.getPhaseDescription());
            phaseEntity.setDeliverable(phase.getDeliverable());
            phaseEntity.setTaskStatus(phaseStatus);
            // 旧兼容列同步
            phaseEntity.setTaskDesc(phase.getPhaseDescription());
            phaseEntity.setDurationHours(toHours(phase.getStudyHours()));
            phaseEntity.setPhaseStatus(phaseStatus);
            phaseEntity.setSaasId(resolveSaasId(user));
            phaseEntity.setPlatformCode(resolvePlatformCode());
            phaseEntity.setDelFlag("0");
            phaseEntity.setCreatedBy(login);
            phaseEntity.setLastModifiedBy(login);
            projectPhaseMapper.insert(phaseEntity);

            int childSort = 0;
            List<PhaseTaskDTO> children = phase.getChildren() == null
                    ? Collections.emptyList() : phase.getChildren();
            for (PhaseTaskDTO child : children) {
                if (child == null || StringUtil.isBlank(child.getName())) {
                    continue;
                }
                String childStatus = StringUtil.isBlank(child.getStatus()) ? "TODO" : child.getStatus();
                ProjectPhase childEntity = new ProjectPhase();
                childEntity.setId(StringUtil.isBlank(child.getId())
                        ? UUID.randomUUID().toString().replace("-", "") : child.getId());
                childEntity.setProjectId(projectId);
                childEntity.setParentId(phaseId);
                childEntity.setLevel(2);
                childEntity.setSortOrder(childSort++);
                childEntity.setPhaseName(child.getName());
                childEntity.setTaskDescription(child.getTaskDescription());
                childEntity.setTaskType(child.getTaskType());
                childEntity.setRole(child.getRole());
                childEntity.setSkillPoints(child.getSkillPoints());
                childEntity.setResultTemplateUrl(child.getResultTemplateUrl());
                childEntity.setTaskStatus(childStatus);
                // 旧兼容列同步
                childEntity.setPhaseStatus(childStatus);
                childEntity.setSaasId(resolveSaasId(user));
                childEntity.setPlatformCode(resolvePlatformCode());
                childEntity.setDelFlag("0");
                childEntity.setCreatedBy(login);
                childEntity.setLastModifiedBy(login);
                projectPhaseMapper.insert(childEntity);
            }
        }
    }

    /** BigDecimal 学时转 Integer，空值原样返回 */
    private Integer toHours(java.math.BigDecimal hours) {
        return hours == null ? null : hours.intValue();
    }

    /** 查询阶段任务树：level=1 为阶段，level=2 按 parent_id 归挂到所属阶段下 */
    private List<PhaseTaskDTO> listPhasesTree(String projectId) {
        List<ProjectPhase> records = projectPhaseMapper.selectList(
                new LambdaQueryWrapper<ProjectPhase>().eq(ProjectPhase::getProjectId, projectId)
                        .orderByAsc(ProjectPhase::getSortOrder)
                        .orderByAsc(ProjectPhase::getId));
        if (CollUtil.isEmpty(records)) {
            return Collections.emptyList();
        }
        Map<String, List<PhaseTaskDTO>> childMap = new HashMap<>();
        for (ProjectPhase record : records) {
            if (record.getLevel() != null && record.getLevel() == 2) {
                childMap.computeIfAbsent(record.getParentId(), k -> new ArrayList<>())
                        .add(toChildDto(record));
            }
        }
        return records.stream()
                .filter(record -> record.getLevel() == null || record.getLevel() == 1)
                .map(record -> {
                    PhaseTaskDTO dto = toPhaseDto(record);
                    dto.setChildren(childMap.getOrDefault(record.getId(), Collections.emptyList()));
                    return dto;
                })
                .collect(Collectors.toList());
    }

    private PhaseTaskDTO toPhaseDto(ProjectPhase entity) {
        PhaseTaskDTO dto = new PhaseTaskDTO();
        dto.setId(entity.getId());
        dto.setParentId(entity.getParentId());
        dto.setLevel(entity.getLevel());
        dto.setSortOrder(entity.getSortOrder());
        dto.setName(entity.getPhaseName());
        dto.setStatus(resolveStatus(entity.getTaskStatus(), entity.getPhaseStatus()));
        dto.setStudyHours(entity.getStudyHours() != null ? entity.getStudyHours()
                : (entity.getDurationHours() == null ? null : new java.math.BigDecimal(entity.getDurationHours())));
        dto.setPhaseDescription(StringUtil.isBlank(entity.getPhaseDescription()) ? entity.getTaskDesc() : entity.getPhaseDescription());
        dto.setDeliverable(entity.getDeliverable());
        return dto;
    }

    private PhaseTaskDTO toChildDto(ProjectPhase entity) {
        PhaseTaskDTO dto = new PhaseTaskDTO();
        dto.setId(entity.getId());
        dto.setParentId(entity.getParentId());
        dto.setLevel(2);
        dto.setSortOrder(entity.getSortOrder());
        dto.setName(entity.getPhaseName());
        dto.setStatus(resolveStatus(entity.getTaskStatus(), entity.getPhaseStatus()));
        dto.setTaskDescription(entity.getTaskDescription());
        dto.setTaskType(entity.getTaskType());
        dto.setRole(entity.getRole());
        dto.setSkillPoints(entity.getSkillPoints());
        dto.setResultTemplateUrl(entity.getResultTemplateUrl());
        dto.setChildren(Collections.emptyList());
        return dto;
    }

    /** 状态优先取新列 task_status，为空回退旧列 phase_status */
    private String resolveStatus(String taskStatus, String phaseStatus) {
        return StringUtil.isBlank(taskStatus) ? phaseStatus : taskStatus;
    }

    /**
     * 组装阶段任务树：任务表接入前按项目状态派生两层层级与完成状态。
     */
    private List<PhaseTaskDTO> buildPhases(String projectStatus) {
        Map<String, String> statusMap = phaseStatusMap(projectStatus);
        List<PhaseTaskDTO> phases = new ArrayList<>();
        for (String[] phase : PHASE_TEMPLATE) {
            String phaseId = phase[0];
            String status = statusMap.get(phaseId);
            PhaseTaskDTO node = new PhaseTaskDTO();
            node.setId(phaseId);
            node.setName(phase[1]);
            node.setStatus(status);
            List<PhaseTaskDTO> children = new ArrayList<>();
            for (int i = 2; i < phase.length; i += 2) {
                PhaseTaskDTO child = new PhaseTaskDTO();
                child.setId(phase[i]);
                child.setName(phase[i + 1]);
                child.setStatus(status);
                children.add(child);
            }
            node.setChildren(children);
            phases.add(node);
        }
        return phases;
    }

    /** 项目状态 → 各阶段完成状态（DONE / DOING / TODO / REJECT） */
    private Map<String, String> phaseStatusMap(String status) {
        Map<String, String> map = new HashMap<>();
        switch (status == null ? "" : status) {
            case STATUS_APPROVED:
                map.put("p1", "DONE");
                map.put("p2", "DONE");
                map.put("p3", "DONE");
                break;
            case STATUS_REVIEW:
                map.put("p1", "DONE");
                map.put("p2", "DOING");
                map.put("p3", "TODO");
                break;
            case STATUS_REJECT:
                map.put("p1", "DONE");
                map.put("p2", "REJECT");
                map.put("p3", "TODO");
                break;
            default:
                map.put("p1", "DOING");
                map.put("p2", "TODO");
                map.put("p3", "TODO");
        }
        return map;
    }

    /** 写审核 / 提交记录留痕 */
    private void writeAuditLog(ProjectResource project, String action, String result, String comment, CurrentUser user) {
        ProjectAuditLog auditLog = new ProjectAuditLog();
        auditLog.setId(UUID.randomUUID().toString().replace("-", ""));
        auditLog.setProjectId(project.getId());
        auditLog.setAuditAction(action);
        auditLog.setAuditResult(result);
        auditLog.setAuditComment(comment);
        auditLog.setOperatorId((user == null || user.getId() == null) ? null : String.valueOf(user.getId()));
        auditLog.setOperatorName(user == null ? null : user.getUserName());
        auditLog.setOperatorOrgCode(user == null ? null : user.getOrgCode());
        auditLog.setOrgCode(user == null ? null : user.getOrgCode());
        auditLog.setSaasId(resolveSaasId(user));
        auditLog.setPlatformCode(resolvePlatformCode());
        auditLog.setStatus("1");
        auditLog.setDelFlag("0");
        String login = SecurityUtils.getCurrentUserLogin().orElse(DEFAULT_ACCOUNT);
        auditLog.setCreatedBy(login);
        auditLog.setLastModifiedBy(login);
        projectAuditLogMapper.insert(auditLog);
    }

    private ProjectAuditLogDTO toAuditLogDto(ProjectAuditLog entity) {
        ProjectAuditLogDTO dto = new ProjectAuditLogDTO();
        dto.setId(entity.getId());
        dto.setProjectId(entity.getProjectId());
        dto.setAuditAction(entity.getAuditAction());
        dto.setAuditResult(entity.getAuditResult());
        dto.setAuditComment(entity.getAuditComment());
        dto.setOperatorId(entity.getOperatorId());
        dto.setOperatorName(entity.getOperatorName());
        dto.setOperatorOrgCode(entity.getOperatorOrgCode());
        dto.setOrgCode(entity.getOrgCode());
        dto.setSaasId(entity.getSaasId());
        dto.setPlatformCode(entity.getPlatformCode());
        dto.setCreatedBy(entity.getCreatedBy());
        dto.setCreatedDate(entity.getCreatedDate());
        dto.setLastModifiedBy(entity.getLastModifiedBy());
        dto.setLastModifiedDate(entity.getLastModifiedDate());
        return dto;
    }

    private ProjectResourceQueryReq buildQueryReq(String id) {
        ProjectResourceQueryReq req = new ProjectResourceQueryReq();
        req.setId(id);
        return req;
    }

    /** 安全获取当前登录人；优先解析本地令牌主体，其次走 Feign 用户服务，均失败返回 null */
    private CurrentUser safeCurrentUser() {
        CurrentUser local = localCurrentUser();
        if (local != null) {
            return local;
        }
        if (!feignUserResolveEnabled) {
            // 用户服务不可达时不发起 Feign 拉取，按匿名占位兜底，避免连接超时拖慢列表接口。
            return null;
        }
        try {
            return tokenUtil.getCurrentUserIfTokenPresent();
        } catch (Exception e) {
            log.warn("获取当前登录人失败，按匿名占位处理：{}", e.getMessage());
            return null;
        }
    }

    /**
     * 从本地令牌拦截器写入的请求属性解析当前登录人。
     * 演示联调阶段认证中心不可达，登录令牌由本服务 LocalTokenService 签发，
     * 拦截器已校验签名 / 有效期 / 互踢并把主体放入请求属性，这里直接还原为 CurrentUser。
     */
    private CurrentUser localCurrentUser() {
        try {
            ServletRequestAttributes attrs =
                    (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();
            if (attrs == null) {
                return null;
            }
            HttpServletRequest request = attrs.getRequest();
            Object attr = request.getAttribute(AuthInterceptor.PRINCIPAL_ATTR);
            if (!(attr instanceof LocalTokenService.Principal)) {
                return null;
            }
            LocalTokenService.Principal principal = (LocalTokenService.Principal) attr;
            CurrentUser currentUser = new CurrentUser();
            currentUser.setId(principal.getUserId());
            currentUser.setUserName(principal.getUserName());
            currentUser.setOrgCode(principal.getOrgCode());
            List<LoginRoleDTO> roles = new ArrayList<>();
            if (CollUtil.isNotEmpty(principal.getRoles())) {
                for (String code : principal.getRoles()) {
                    LoginRoleDTO role = new LoginRoleDTO();
                    role.setCode(code);
                    role.setName(roleNameOf(code));
                    role.setRoleRepresentCode(code);
                    roles.add(role);
                }
            }
            currentUser.setRoles(roles);
            return currentUser;
        } catch (Exception e) {
            log.warn("解析本地登录主体失败：{}", e.getLocalizedMessage());
            return null;
        }
    }

    /** 角色码转角色名称，匹配不到时原样返回角色码 */
    private String roleNameOf(String code) {
        for (RoleEnum roleEnum : RoleEnum.values()) {
            if (roleEnum.getCode().equals(code)) {
                return roleEnum.getName();
            }
        }
        return code;
    }
}
