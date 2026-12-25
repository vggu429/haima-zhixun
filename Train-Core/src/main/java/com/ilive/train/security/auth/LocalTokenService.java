package com.ilive.train.security.auth;

import com.ilive.common.core.enums.ResultCode;
import com.ilive.common.core.exception.BizException;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import org.springframework.stereotype.Service;

import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * 本地令牌服务：基于 jjwt 的 HS256 签发 / 解析，并维护"同账号最新令牌"互踢表。
 *
 * <p>演示联调用；接入真实认证中心后，令牌解析改由网关 / UAA 完成。</p>
 *
 * @author group3
 * @since 2026/12/14
 */
@Service
public class LocalTokenService {

    private static final byte[] SECRET =
        "haima-train-core-local-demo-secret-key-2026".getBytes(StandardCharsets.UTF_8);

    /** 令牌有效期：2 小时 */
    private static final long EXPIRE_MILLIS = 2 * 60 * 60 * 1000L;

    /** 账号 → 最新令牌，用于异地登录互踢 */
    private final Map<String, String> latestToken = new ConcurrentHashMap<>();

    /**
     * 签发令牌并登记为该账号最新令牌。
     */
    public String issue(AuthAccount account) {
        Date now = new Date();
        Date expire = new Date(now.getTime() + EXPIRE_MILLIS);
        String token = Jwts.builder()
            .setSubject(account.getUsername())
            .claim("userId", account.getUserId())
            .claim("userName", account.getUserName())
            .claim("role", account.getRole())
            .claim("roles", String.join(",", account.getRoles()))
            .claim("orgCode", account.getOrgCode())
            .setIssuedAt(now)
            .setExpiration(expire)
            .signWith(SignatureAlgorithm.HS256, SECRET)
            .compact();
        latestToken.put(account.getUsername(), token);
        return token;
    }

    /**
     * 校验令牌：签名 / 有效期 / 互踢。通过则返回登录主体，失败抛对应业务异常。
     */
    public Principal verify(String token) {
        if (token == null || token.trim().isEmpty()) {
            throw new BizException(ResultCode.UN_AUTHORIZED);
        }
        try {
            Claims claims = Jwts.parser()
                .setSigningKey(SECRET)
                .parseClaimsJws(token.trim())
                .getBody();
            String username = claims.getSubject();
            String latest = latestToken.get(username);
            if (latest != null && !latest.equals(token.trim())) {
                // 同一账号又在别处登录，旧令牌失效
                throw new BizException(ResultCode.LOGIN_OTHER_PLACES);
            }
            return Principal.from(claims);
        } catch (BizException e) {
            throw e;
        } catch (ExpiredJwtException e) {
            throw new BizException(ResultCode.REFRESH_UN_AUTHORIZED);
        } catch (JwtException | IllegalArgumentException e) {
            // 签名非法 / 格式损坏：统一按令牌失效处理，前端据此清登录态回登录页
            throw new BizException(ResultCode.REFRESH_UN_AUTHORIZED);
        }
    }

    /** 主动注销某账号令牌（登出时调用） */
    public void invalidate(String username) {
        if (username != null) {
            latestToken.remove(username);
        }
    }

    /** 令牌解析后的登录主体，供拦截器填充到安全上下文 */
    public static class Principal {
        private final String username;
        private final String userName;
        private final String role;
        private final List<String> roles;
        private final String orgCode;
        /** 令牌中的数字用户ID；历史令牌可能缺失，解析为 null（需重新登录获取新令牌） */
        private final Long userId;

        public Principal(String username, String userName, String role,
                         List<String> roles, String orgCode, Long userId) {
            this.username = username;
            this.userName = userName;
            this.role = role;
            this.roles = roles;
            this.orgCode = orgCode;
            this.userId = userId;
        }

        static Principal from(Claims claims) {
            String username = claims.getSubject();
            // JWT 数值 claim 经 JSON 反序列化可能是 Integer 或 Long，统一按 Number 转 Long
            Object userIdRaw = claims.get("userId");
            Long userId = userIdRaw instanceof Number ? ((Number) userIdRaw).longValue() : null;
            String userName = claims.get("userName", String.class);
            String role = claims.get("role", String.class);
            String rolesRaw = claims.get("roles", String.class);
            List<String> roles = rolesRaw == null || rolesRaw.isEmpty()
                ? new ArrayList<>() : Arrays.asList(rolesRaw.split(","));
            String orgCode = claims.get("orgCode", String.class);
            return new Principal(username, userName, role, roles, orgCode, userId);
        }

        public String getUsername() { return username; }
        public String getUserName() { return userName; }
        public String getRole() { return role; }
        public List<String> getRoles() { return roles; }
        public String getOrgCode() { return orgCode; }
        public Long getUserId() { return userId; }
    }
}
