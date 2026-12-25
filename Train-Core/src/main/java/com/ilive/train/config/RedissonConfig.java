package com.ilive.train.config;

import org.redisson.Redisson;
import org.redisson.api.RedissonClient;
import org.redisson.config.Config;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RedissonConfig {

    private static final Logger log = LoggerFactory.getLogger(RedissonConfig.class);
    private static final String REDISSON_PREFIX = "redis://";

    @Value("${spring.redis.host}")
    private String redisHost;
    @Value("${spring.redis.port}")
    private String redisPort;
    @Value("${spring.redis.password}")
    private String password;

    @Bean(destroyMethod = "shutdown")
    public RedissonClient redisson() {
        Config config = new Config();
        config.useSingleServer()
            .setAddress(REDISSON_PREFIX + redisHost + ":" + redisPort)
            .setPassword(password)
            .setDatabase(2);
        try {
            return Redisson.create(config);
        } catch (Exception e) {
            // 本地开发环境 Redis 不可达时降级跳过，不阻断 Spring 上下文刷新；线上 Redis 正常时上方正常创建。
            log.warn("Redisson 无法连接 {}:{}，本地演示降级跳过 Redis（当前业务未强依赖 Redis）：{}",
                redisHost, redisPort, e.getMessage());
            return null;
        }
    }

}
