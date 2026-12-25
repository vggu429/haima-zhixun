package com.ilive.train.security.auth;

import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;
import org.springframework.web.servlet.HandlerInterceptor;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 本地令牌拦截器：解析 accessToken，填充安全上下文与请求属性。
 *
 * <p>无令牌时放行（联调阶段匿名可访问）；令牌失效 / 异地互踢由
 * {@link LocalTokenService} 抛业务异常，统一交给全局异常处理。</p>
 *
 * @author group3
 * @since 2026/12/14
 */
@Component
public class AuthInterceptor implements HandlerInterceptor {

    /** 请求属性中存放登录主体的键 */
    public static final String PRINCIPAL_ATTR = "authPrincipal";

    private final LocalTokenService tokenService;

    public AuthInterceptor(LocalTokenService tokenService) {
        this.tokenService = tokenService;
    }

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) {
        String token = request.getHeader("accessToken");
        if (!StringUtils.hasText(token)) {
            return true;
        }
        LocalTokenService.Principal principal = tokenService.verify(token);
        request.setAttribute(PRINCIPAL_ATTR, principal);

        List<SimpleGrantedAuthority> authorities = principal.getRoles().stream()
            .map(role -> new SimpleGrantedAuthority("ROLE_" + role))
            .collect(Collectors.toList());
        Authentication authentication =
            new UsernamePasswordAuthenticationToken(principal.getUsername(), null, authorities);
        SecurityContextHolder.getContext().setAuthentication(authentication);
        return true;
    }

    @Override
    public void afterCompletion(HttpServletRequest request, HttpServletResponse response,
                                Object handler, Exception ex) {
        SecurityContextHolder.clearContext();
    }
}
