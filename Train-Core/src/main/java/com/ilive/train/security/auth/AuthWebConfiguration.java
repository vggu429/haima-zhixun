package com.ilive.train.security.auth;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

/**
 * 注册本地令牌拦截器：拦截 /api/**，放行登录端点。
 *
 * @author group3
 * @since 2026/12/14
 */
@Configuration
public class AuthWebConfiguration implements WebMvcConfigurer {

    private final AuthInterceptor authInterceptor;

    public AuthWebConfiguration(AuthInterceptor authInterceptor) {
        this.authInterceptor = authInterceptor;
    }

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(authInterceptor)
            .addPathPatterns("/api/**")
            .excludePathPatterns("/api/auth/login");
    }
}
