package com.ilive.train.controller;

import com.ilive.common.core.domain.OutVo;
import com.ilive.train.domain.dto.AdminOrgDTO;
import com.ilive.train.domain.dto.AdminOverviewDTO;
import com.ilive.train.domain.dto.AdminRoleDTO;
import com.ilive.train.domain.dto.AdminUserDTO;
import com.ilive.train.service.AdminService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

/**
 * 系统管理员模块控制器：用户 / 角色 / 学院（租户）管理。
 *
 * @author group3
 * @since 2026/12/11
 */
@Slf4j
@RestController
@RequiredArgsConstructor
@Api(tags = "实验六-系统管理员模块")
@RequestMapping("/api/admin")
public class AdminController {

    private final AdminService adminService;

    @ApiOperation("系统管理员首页概览（账号 / 角色 / 学院 / 模板 / 项目统计）")
    @GetMapping("/overview")
    public OutVo<AdminOverviewDTO> overview() {
        return OutVo.ok(adminService.overview());
    }

    @ApiOperation("用户列表")
    @GetMapping("/users")
    public OutVo<List<AdminUserDTO>> users(@RequestParam(required = false) String keyword,
                                           @RequestParam(required = false) String orgCode,
                                           @RequestParam(required = false) String roleCode) {
        return OutVo.ok(adminService.listUsers(keyword, orgCode, roleCode));
    }

    @ApiOperation("新增用户")
    @PostMapping("/users")
    public OutVo<Void> createUser(@RequestBody AdminUserDTO req) {
        adminService.saveUser(req);
        return OutVo.ok();
    }

    @ApiOperation("更新用户")
    @PutMapping("/users/{id}")
    public OutVo<Void> updateUser(@PathVariable String id, @RequestBody AdminUserDTO req) {
        req.setId(id);
        adminService.saveUser(req);
        return OutVo.ok();
    }

    @ApiOperation("删除用户")
    @DeleteMapping("/users/{id}")
    public OutVo<Void> deleteUser(@PathVariable String id) {
        adminService.deleteUser(id);
        return OutVo.ok();
    }

    @ApiOperation("角色列表")
    @GetMapping("/roles")
    public OutVo<List<AdminRoleDTO>> roles() {
        return OutVo.ok(adminService.listRoles());
    }

    @ApiOperation("更新角色关联菜单")
    @PutMapping("/roles/{roleCode}/menus")
    public OutVo<Void> updateRoleMenus(@PathVariable String roleCode, @RequestBody Map<String, List<String>> body) {
        adminService.updateRoleMenus(roleCode, body == null ? null : body.get("menus"));
        return OutVo.ok();
    }

    @ApiOperation("学院 / 租户列表")
    @GetMapping("/orgs")
    public OutVo<List<AdminOrgDTO>> orgs() {
        return OutVo.ok(adminService.listOrgs());
    }

    @ApiOperation("更新学院信息")
    @PutMapping("/orgs/{orgCode}")
    public OutVo<Void> updateOrg(@PathVariable String orgCode, @RequestBody AdminOrgDTO req) {
        adminService.updateOrg(orgCode, req);
        return OutVo.ok();
    }
}
