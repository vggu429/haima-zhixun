package com.ilive.train.service.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.ilive.common.core.exception.BizException;
import com.ilive.common.core.utils.StringUtil;
import com.ilive.train.domain.dto.AdminOrgDTO;
import com.ilive.train.domain.dto.AdminOverviewDTO;
import com.ilive.train.domain.dto.AdminRoleDTO;
import com.ilive.train.domain.dto.AdminUserDTO;
import com.ilive.train.entity.SysOrg;
import com.ilive.train.entity.SysRole;
import com.ilive.train.entity.SysUser;
import com.ilive.train.mapper.SysOrgMapper;
import com.ilive.train.mapper.SysRoleMapper;
import com.ilive.train.mapper.SysUserMapper;
import com.ilive.train.service.AdminService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.stream.Collectors;

/**
 * 系统管理员模块服务实现。
 *
 * <p>数据库表未就绪或查询异常时回退内置种子数据，保证管理页面在联调环境可演示；
 * 真实工号开户、密码签发仍由认证中心统一处理。</p>
 *
 * @author group3
 * @since 2026/12/11
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class AdminServiceImpl implements AdminService {

    private final SysUserMapper sysUserMapper;
    private final SysRoleMapper sysRoleMapper;
    private final SysOrgMapper sysOrgMapper;
    private final JdbcTemplate jdbcTemplate;

    private static final String STATUS_ENABLED = "ENABLED";

    /** 项目状态码 → 中文展示（与前端 PROJECT_STATUS_TEXT 对齐） */
    private static final Map<String, String> STATUS_TEXT = new HashMap<>();

    static {
        STATUS_TEXT.put("DRAFT", "建设中");
        STATUS_TEXT.put("REVIEW", "待审核");
        STATUS_TEXT.put("REJECT", "审核不通过");
        STATUS_TEXT.put("APPROVED", "本校公开");
        STATUS_TEXT.put("DISABLED", "已禁用");
    }

    /** 角色码 → 角色名称 */
    private static final List<String[]> ROLE_META = Arrays.asList(
            new String[]{"ADMIN", "系统管理员"},
            new String[]{"MANAGER", "院级管理者"},
            new String[]{"BUILDER", "课程建设者"}
    );

    private String roleNameOf(String roleCode) {
        return ROLE_META.stream()
                .filter(r -> r[0].equals(roleCode))
                .map(r -> r[1])
                .findFirst()
                .orElse(roleCode);
    }

    // ==================== 用户管理 ====================

    @Override
    public List<AdminUserDTO> listUsers(String keyword, String orgCode, String roleCode) {
        try {
            LambdaQueryWrapper<SysUser> wrapper = new LambdaQueryWrapper<>();
            wrapper.eq(StringUtil.isNotBlank(orgCode), SysUser::getOrgCode, orgCode)
                    .eq(StringUtil.isNotBlank(roleCode), SysUser::getRoleCode, roleCode)
                    .and(StringUtil.isNotBlank(keyword), w -> w
                            .like(SysUser::getUsername, keyword)
                            .or().like(SysUser::getName, keyword))
                    .orderByDesc(SysUser::getCreatedDate);
            List<SysUser> rows = sysUserMapper.selectList(wrapper);
            return rows.stream().map(this::toUserDto).collect(Collectors.toList());
        } catch (Exception e) {
            log.warn("用户表查询失败，回退内置种子：{}", e.getMessage());
            return seedUsers(keyword, orgCode, roleCode);
        }
    }

    @Override
    public void saveUser(AdminUserDTO req) {
        if (req == null || StringUtil.isBlank(req.getUsername())) {
            throw new BizException("工号不能为空");
        }
        SysUser user = new SysUser();
        user.setId(StringUtil.isNotBlank(req.getId()) ? req.getId() : UUID.randomUUID().toString().replace("-", ""));
        user.setUsername(req.getUsername());
        user.setName(req.getName());
        user.setOrgCode(req.getOrgCode());
        user.setOrgName(req.getOrgName());
        user.setRoleCode(req.getRoleCode());
        user.setRoleName(roleNameOf(req.getRoleCode()));
        user.setStatus(StringUtil.isNotBlank(req.getStatus()) ? req.getStatus() : STATUS_ENABLED);
        try {
            if (StringUtil.isNotBlank(req.getId())) {
                sysUserMapper.updateById(user);
            } else {
                sysUserMapper.insert(user);
            }
        } catch (Exception e) {
            log.warn("用户写入失败（表未就绪）：{}", e.getMessage());
            throw new BizException("用户保存失败，请稍后重试");
        }
    }

    @Override
    public void deleteUser(String id) {
        if (StringUtil.isBlank(id)) {
            throw new BizException("用户ID不能为空");
        }
        try {
            sysUserMapper.deleteById(id);
        } catch (Exception e) {
            log.warn("用户删除失败（表未就绪）：{}", e.getMessage());
            throw new BizException("用户删除失败，请稍后重试");
        }
    }

    private AdminUserDTO toUserDto(SysUser user) {
        AdminUserDTO dto = new AdminUserDTO();
        dto.setId(user.getId());
        dto.setUsername(user.getUsername());
        dto.setName(user.getName());
        dto.setOrgCode(user.getOrgCode());
        dto.setOrgName(user.getOrgName());
        dto.setRoleCode(user.getRoleCode());
        dto.setRoleName(roleNameOf(user.getRoleCode()));
        dto.setStatus(user.getStatus());
        return dto;
    }

    // ==================== 角色管理 ====================

    @Override
    public List<AdminRoleDTO> listRoles() {
        try {
            List<SysRole> rows = sysRoleMapper.selectList(new LambdaQueryWrapper<>());
            if (CollUtil.isNotEmpty(rows)) {
                return rows.stream().map(this::toRoleDto).collect(Collectors.toList());
            }
        } catch (Exception e) {
            log.warn("角色表查询失败，回退内置种子：{}", e.getMessage());
        }
        return seedRoles();
    }

    @Override
    public void updateRoleMenus(String roleCode, List<String> menus) {
        if (StringUtil.isBlank(roleCode)) {
            throw new BizException("角色码不能为空");
        }
        String menuStr = menus == null ? "" : String.join(",", menus);
        try {
            SysRole role = new SysRole();
            role.setRoleCode(roleCode);
            role.setMenus(menuStr);
            sysRoleMapper.updateById(role);
        } catch (Exception e) {
            log.warn("角色菜单更新失败（表未就绪）：{}", e.getMessage());
            throw new BizException("角色权限保存失败，请稍后重试");
        }
    }

    private AdminRoleDTO toRoleDto(SysRole role) {
        AdminRoleDTO dto = new AdminRoleDTO();
        dto.setRoleCode(role.getRoleCode());
        dto.setRoleName(role.getRoleName());
        dto.setDescription(role.getDescription());
        dto.setMenus(splitMenus(role.getMenus()));
        dto.setBuiltin("1".equals(role.getBuiltin()));
        return dto;
    }

    private List<String> splitMenus(String menus) {
        if (StringUtil.isBlank(menus)) {
            return Collections.emptyList();
        }
        return Arrays.stream(menus.split(",")).map(String::trim).filter(s -> !s.isEmpty()).collect(Collectors.toList());
    }

    // ==================== 学院（租户）管理 ====================

    @Override
    public List<AdminOrgDTO> listOrgs() {
        try {
            List<SysOrg> rows = sysOrgMapper.selectList(new LambdaQueryWrapper<>());
            if (CollUtil.isNotEmpty(rows)) {
                return rows.stream().map(this::toOrgDto).collect(Collectors.toList());
            }
        } catch (Exception e) {
            log.warn("学院表查询失败，回退内置种子：{}", e.getMessage());
        }
        return seedOrgs();
    }

    @Override
    public void updateOrg(String orgCode, AdminOrgDTO req) {
        if (StringUtil.isBlank(orgCode) || req == null) {
            throw new BizException("学院编码不能为空");
        }
        try {
            SysOrg org = new SysOrg();
            org.setOrgCode(orgCode);
            org.setOrgName(req.getOrgName());
            org.setContact(req.getContact());
            org.setMemberCount(req.getMemberCount());
            org.setStatus(StringUtil.isNotBlank(req.getStatus()) ? req.getStatus() : STATUS_ENABLED);
            sysOrgMapper.updateById(org);
        } catch (Exception e) {
            log.warn("学院更新失败（表未就绪）：{}", e.getMessage());
            throw new BizException("学院保存失败，请稍后重试");
        }
    }

    private AdminOrgDTO toOrgDto(SysOrg org) {
        AdminOrgDTO dto = new AdminOrgDTO();
        dto.setOrgCode(org.getOrgCode());
        dto.setOrgName(org.getOrgName());
        dto.setContact(org.getContact());
        dto.setMemberCount(org.getMemberCount());
        dto.setStatus(org.getStatus());
        return dto;
    }

    // ==================== 首页概览（全平台统计） ====================

    @Override
    public AdminOverviewDTO overview() {
        AdminOverviewDTO dto = new AdminOverviewDTO();

        // 用户：总数 / 启用 / 禁用（原生 SQL 跨租户，绕过 MP 租户行级拦截器）
        Map<String, Object> userRow = jdbcTemplate.queryForMap(
                "SELECT COUNT(*) AS total, " +
                        "SUM(CASE WHEN status = 'ENABLED' THEN 1 ELSE 0 END) AS enabled, " +
                        "SUM(CASE WHEN status = 'DISABLED' THEN 1 ELSE 0 END) AS disabled " +
                        "FROM t_sys_user WHERE del_flag = '0'");
        dto.setUserTotal(intOf(userRow.get("total")));
        dto.setUserEnabled(intOf(userRow.get("enabled")));
        dto.setUserDisabled(intOf(userRow.get("disabled")));

        dto.setRoleCount(countOf("SELECT COUNT(*) FROM t_sys_role WHERE del_flag = '0'"));
        dto.setOrgCount(countOf("SELECT COUNT(*) FROM t_sys_org WHERE del_flag = '0'"));
        dto.setTemplateCount(countOf(
                "SELECT COUNT(*) FROM t_conf_phase_template WHERE status = '1' AND del_flag = '0'"));
        dto.setProjectTotal(countOf(
                "SELECT COUNT(*) FROM t_project_resource WHERE status = '1' AND del_flag = '0' AND platform_code = 'TRAIN'"));

        dto.setRoleDistribution(roleDistribution());
        dto.setStatusDistribution(statusDistribution());
        dto.setCategoryDistribution(categoryDistribution());
        return dto;
    }

    /** 用户角色分布：role_code / role_name / 人数 */
    private List<AdminOverviewDTO.Item> roleDistribution() {
        List<Map<String, Object>> rows = jdbcTemplate.queryForList(
                "SELECT role_code, role_name, COUNT(*) AS cnt FROM t_sys_user " +
                        "WHERE del_flag = '0' GROUP BY role_code, role_name ORDER BY role_code");
        List<AdminOverviewDTO.Item> list = new ArrayList<>();
        for (Map<String, Object> row : rows) {
            String code = strOf(row.get("role_code"));
            String name = strOf(row.get("role_name"));
            if (StringUtil.isBlank(name)) {
                name = roleNameOf(code);
            }
            list.add(new AdminOverviewDTO.Item(code, name, intOf(row.get("cnt"))));
        }
        return list;
    }

    /** 项目状态分布（全平台） */
    private List<AdminOverviewDTO.Item> statusDistribution() {
        List<Map<String, Object>> rows = jdbcTemplate.queryForList(
                "SELECT project_status, COUNT(*) AS cnt FROM t_project_resource " +
                        "WHERE status = '1' AND del_flag = '0' AND platform_code = 'TRAIN' " +
                        "GROUP BY project_status ORDER BY project_status");
        List<AdminOverviewDTO.Item> list = new ArrayList<>();
        for (Map<String, Object> row : rows) {
            String code = strOf(row.get("project_status"));
            String name = STATUS_TEXT.getOrDefault(code, code);
            list.add(new AdminOverviewDTO.Item(code, name, intOf(row.get("cnt"))));
        }
        return list;
    }

    /** 项目领域分布（全平台，忽略空领域），按数量降序 */
    private List<AdminOverviewDTO.Item> categoryDistribution() {
        List<Map<String, Object>> rows = jdbcTemplate.queryForList(
                "SELECT field_category, COUNT(*) AS cnt FROM t_project_resource " +
                        "WHERE status = '1' AND del_flag = '0' AND platform_code = 'TRAIN' " +
                        "AND field_category IS NOT NULL AND field_category <> '' " +
                        "GROUP BY field_category ORDER BY cnt DESC, field_category");
        List<AdminOverviewDTO.Item> list = new ArrayList<>();
        for (Map<String, Object> row : rows) {
            String category = strOf(row.get("field_category"));
            list.add(new AdminOverviewDTO.Item(category, category, intOf(row.get("cnt"))));
        }
        return list;
    }

    private int countOf(String sql) {
        Integer value = jdbcTemplate.queryForObject(sql, Integer.class);
        return value == null ? 0 : value;
    }

    private int intOf(Object value) {
        if (value == null) {
            return 0;
        }
        if (value instanceof Number) {
            return ((Number) value).intValue();
        }
        return Integer.parseInt(value.toString());
    }

    private String strOf(Object value) {
        return value == null ? null : value.toString();
    }

    // ==================== 内置种子（表未就绪时兜底） ====================

    private List<AdminUserDTO> seedUsers(String keyword, String orgCode, String roleCode) {
        List<AdminUserDTO> seeds = Arrays.asList(
                userSeed("u1", "20210001", "张明岩", "CQIE01", "软件工程学院", "BUILDER", "ENABLED"),
                userSeed("u2", "20210002", "李老师", "CQIE01", "软件工程学院", "MANAGER", "ENABLED"),
                userSeed("u3", "20210003", "王老师", "CQIE02", "大数据学院", "BUILDER", "ENABLED"),
                userSeed("u4", "20210004", "赵老师", "CQIE02", "大数据学院", "ADMIN", "DISABLED")
        );
        return seeds.stream()
                .filter(u -> (StringUtil.isBlank(orgCode) || orgCode.equals(u.getOrgCode())))
                .filter(u -> (StringUtil.isBlank(roleCode) || roleCode.equals(u.getRoleCode())))
                .filter(u -> (StringUtil.isBlank(keyword)
                        || (u.getName() != null && u.getName().contains(keyword))
                        || (u.getUsername() != null && u.getUsername().contains(keyword))))
                .collect(Collectors.toList());
    }

    private AdminUserDTO userSeed(String id, String username, String name, String orgCode,
                                  String orgName, String roleCode, String status) {
        AdminUserDTO dto = new AdminUserDTO();
        dto.setId(id);
        dto.setUsername(username);
        dto.setName(name);
        dto.setOrgCode(orgCode);
        dto.setOrgName(orgName);
        dto.setRoleCode(roleCode);
        dto.setRoleName(roleNameOf(roleCode));
        dto.setStatus(status);
        return dto;
    }

    private List<AdminRoleDTO> seedRoles() {
        List<AdminRoleDTO> list = new ArrayList<>();
        list.add(roleSeed("ADMIN", "系统管理员", "系统基础数据与账号、角色、学院管理",
                Arrays.asList("/dashboard", "/admin/users", "/admin/roles", "/admin/orgs"), true));
        list.add(roleSeed("MANAGER", "院级管理者", "项目资源审核，审核通过的项目展示在项目广场",
                Arrays.asList("/dashboard", "/project/square", "/project/audit"), true));
        list.add(roleSeed("BUILDER", "课程建设者", "项目资源建设与管理，借助 AI 助手辅助建设并提交审核",
                Arrays.asList("/dashboard", "/project/manage", "/project/square", "/project/mine", "/project/create"), true));
        return list;
    }

    private AdminRoleDTO roleSeed(String code, String name, String desc, List<String> menus, boolean builtin) {
        AdminRoleDTO dto = new AdminRoleDTO();
        dto.setRoleCode(code);
        dto.setRoleName(name);
        dto.setDescription(desc);
        dto.setMenus(menus);
        dto.setBuiltin(builtin);
        return dto;
    }

    private List<AdminOrgDTO> seedOrgs() {
        List<AdminOrgDTO> list = new ArrayList<>();
        list.add(orgSeed("CQIE01", "软件工程学院", "李老师", 128, "ENABLED"));
        list.add(orgSeed("CQIE02", "大数据学院", "王老师", 96, "ENABLED"));
        list.add(orgSeed("CQIE03", "人工智能学院", "赵老师", 74, "DISABLED"));
        return list;
    }

    private AdminOrgDTO orgSeed(String code, String name, String contact, int memberCount, String status) {
        AdminOrgDTO dto = new AdminOrgDTO();
        dto.setOrgCode(code);
        dto.setOrgName(name);
        dto.setContact(contact);
        dto.setMemberCount(memberCount);
        dto.setStatus(status);
        return dto;
    }
}
