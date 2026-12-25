package com.ilive.train.security.auth;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.ilive.common.core.domain.OutVo;
import com.ilive.common.core.enums.ResultCode;
import com.ilive.common.core.exception.BizException;
import com.ilive.train.domain.dto.LoginReq;
import com.ilive.train.domain.dto.LoginVO;
import com.ilive.train.entity.SysUser;
import com.ilive.train.mapper.SysUserMapper;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Collections;
import java.util.List;

/**
 * 本地认证控制器：账号密码登录、当前登录人信息。
 *
 * <p>认证中心（UAA）不可达期间，口令校验在本服务内置演示账号表完成；
 * 若库内存在同名启用用户，则以库内姓名 / 学院 / 角色为准覆盖演示画像。</p>
 *
 * @author group3
 * @since 2026/12/14
 */
@Slf4j
@RestController
@RequiredArgsConstructor
@Api(tags = "本地认证")
@RequestMapping("/api/auth")
public class AuthController {

    private final LocalTokenService tokenService;
    private final SysUserMapper sysUserMapper;

    @ApiOperation("账号密码登录")
    @PostMapping("/login")
    public OutVo<LoginVO> login(@RequestBody LoginReq req) {
        String username = req.getUsername() == null ? "" : req.getUsername().trim();
        String password = req.getPassword() == null ? "" : req.getPassword();
        if (!StringUtils.hasText(username) || !StringUtils.hasText(password)) {
            throw new BizException(ResultCode.PARAM_MISS, "请输入账号和密码");
        }

        AuthAccount matched = AuthAccount.demoAccounts().stream()
            .filter(a -> a.getUsername().equalsIgnoreCase(username))
            .findFirst()
            .orElse(null);
        if (matched == null || !matched.getPassword().equals(password)) {
            throw new BizException(ResultCode.FAILURE, "账号或密码错误");
        }

        AuthAccount account = enrichFromDb(matched);
        String token = tokenService.issue(account);

        LoginVO vo = new LoginVO();
        vo.setToken(token);
        vo.setRole(account.getRole());
        vo.setRoles(account.getRoles());
        vo.setUserName(account.getUserName());
        vo.setUserId(account.getUserId());
        vo.setOrgCode(account.getOrgCode());
        return OutVo.ok(vo);
    }

    @ApiOperation("当前登录人信息")
    @GetMapping("/me")
    public OutVo<LoginVO> me(@RequestHeader(value = "accessToken", required = false) String accessToken) {
        LocalTokenService.Principal principal = tokenService.verify(accessToken);
        LoginVO vo = new LoginVO();
        vo.setRole(principal.getRole());
        vo.setRoles(principal.getRoles());
        vo.setUserName(principal.getUserName());
        vo.setUserId(principal.getUserId());
        vo.setOrgCode(principal.getOrgCode());
        return OutVo.ok(vo);
    }

    /**
     * 库内存在同名启用用户时，以库内姓名 / 学院 / 角色覆盖演示画像；查不到则保留演示值。
     * 数字用户ID沿用内置演示账号固定值（库内 t_sys_user 主键为工号字符串，不与业务 creator_id 混用）。
     */
    private AuthAccount enrichFromDb(AuthAccount demo) {
        try {
            SysUser dbUser = sysUserMapper.selectOne(
                new QueryWrapper<SysUser>().eq("username", demo.getUsername()).last("limit 1"));
            if (dbUser == null || !"ENABLED".equals(dbUser.getStatus())) {
                return demo;
            }
            String roleCode = StringUtils.hasText(dbUser.getRoleCode()) ? dbUser.getRoleCode() : demo.getRole();
            List<String> roles = Collections.singletonList(roleCode);
            String userName = StringUtils.hasText(dbUser.getName()) ? dbUser.getName() : demo.getUserName();
            String orgCode = StringUtils.hasText(dbUser.getOrgCode()) ? dbUser.getOrgCode() : demo.getOrgCode();
            return new AuthAccount(demo.getUsername(), demo.getPassword(), userName, roleCode, roles,
                orgCode, demo.getUserId());
        } catch (Exception e) {
            log.warn("回库补全登录画像失败，沿用演示账号：{}", e.getLocalizedMessage());
            return demo;
        }
    }
}
