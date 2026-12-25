package com.ilive.train.service;

import com.ilive.train.domain.dto.AdminOrgDTO;
import com.ilive.train.domain.dto.AdminOverviewDTO;
import com.ilive.train.domain.dto.AdminRoleDTO;
import com.ilive.train.domain.dto.AdminUserDTO;

import java.util.List;

/**
 * 系统管理员模块服务：用户 / 角色 / 学院（租户）管理。
 *
 * @author group3
 * @since 2026/12/11
 */
public interface AdminService {

    /** 用户列表（可按工号/姓名关键字、学院、角色过滤） */
    List<AdminUserDTO> listUsers(String keyword, String orgCode, String roleCode);

    /** 新增或更新用户（id 为空表示新增） */
    void saveUser(AdminUserDTO req);

    /** 删除用户（逻辑删除） */
    void deleteUser(String id);

    /** 角色列表 */
    List<AdminRoleDTO> listRoles();

    /** 更新角色关联菜单 */
    void updateRoleMenus(String roleCode, List<String> menus);

    /** 学院 / 租户列表 */
    List<AdminOrgDTO> listOrgs();

    /** 更新学院信息 */
    void updateOrg(String orgCode, AdminOrgDTO req);

    /** 系统管理员首页概览（全平台账号 / 角色 / 学院 / 模板 / 项目统计） */
    AdminOverviewDTO overview();
}
