package com.ilive.train.security.auth;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/**
 * 本地演示账号。
 *
 * <p>认证中心（UAA）暂不可达时，本服务内置演示账号完成口令校验与令牌签发；
 * 真实环境由认证中心统一开户与校验密码，此处仅用于课程演示联调。</p>
 *
 * @author group3
 * @since 2026/12/14
 */
public class AuthAccount {

    /** 演示口令（三类账号一致） */
    public static final String DEMO_PASSWORD = "123456";

    /** 内置演示账号固定用户ID段，避免与种子业务数据（6474、10086+）冲突 */
    public static final Long ADMIN_ID = 9001L;
    public static final Long MANAGER_ID = 9002L;
    public static final Long BUILDER_ID = 9003L;

    private final String username;
    private final String password;
    private final String userName;
    private final String role;
    private final List<String> roles;
    private final String orgCode;
    /** 本地演示账号对应的数字用户ID，写入令牌并作为项目创建人过滤依据 */
    private final Long userId;

    public AuthAccount(String username, String password, String userName,
                       String role, List<String> roles, String orgCode, Long userId) {
        this.username = username;
        this.password = password;
        this.userName = userName;
        this.role = role;
        this.roles = roles;
        this.orgCode = orgCode;
        this.userId = userId;
    }

    /** 内置演示账号：admin→ADMIN，edu→MANAGER，builder01→BUILDER */
    public static List<AuthAccount> demoAccounts() {
        return Arrays.asList(
            new AuthAccount("admin", DEMO_PASSWORD, "系统管理员", "ADMIN",
                Collections.singletonList("ADMIN"), "CQIE01", ADMIN_ID),
            new AuthAccount("edu", DEMO_PASSWORD, "院级管理者", "MANAGER",
                Collections.singletonList("MANAGER"), "CQIE01", MANAGER_ID),
            new AuthAccount("builder01", DEMO_PASSWORD, "课程建设者", "BUILDER",
                Collections.singletonList("BUILDER"), "CQIE01", BUILDER_ID)
        );
    }

    public String getUsername() { return username; }
    public String getPassword() { return password; }
    public String getUserName() { return userName; }
    public String getRole() { return role; }
    public List<String> getRoles() { return roles; }
    public String getOrgCode() { return orgCode; }
    public Long getUserId() { return userId; }
}
