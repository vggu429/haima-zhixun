package com.ilive.train.config;

import com.ilive.common.core.interceptor.FeignRequestInterceptor;
import feign.Retryer;
import feign.Request;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.cloud.openfeign.FeignClientsConfiguration;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Import;

@Configuration
@EnableFeignClients(basePackages = "com.ilive.train" , defaultConfiguration = FeignRequestInterceptor.class)
@Import(FeignClientsConfiguration.class)
public class FeignConfiguration {

    /**
     * Set the Feign specific log level to log client REST requests.
     */
    @Bean
    feign.Logger.Level feignLoggerLevel() {
        return feign.Logger.Level.BASIC;
    }

    /**
     * Feign 短超时：认证/用户服务在本环境不可达时快速失败，避免审核、我的列表长时间阻塞等待连接。
     */
    @Bean
    Request.Options feignOptions() {
        return new Request.Options(500, 500);
    }

    /**
     * 禁用 Feign 内置重试：连接失败直接返回，由上层按匿名占位兜底，避免重复超时叠加。
     */
    @Bean
    Retryer feignRetryer() {
        return Retryer.NEVER_RETRY;
    }

}
