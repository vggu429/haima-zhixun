package com.ilive.train.config.decorator;

import com.ilive.common.core.context.TenantContextHolder;
import com.ilive.common.core.utils.RequestUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.core.task.TaskDecorator;

/**
 * 异步任务上下文传递装饰器
 */
@Slf4j
public class ContextTaskDecorator implements TaskDecorator {

    @Override
    public Runnable decorate(Runnable runnable) {
        // 1. 【主线程】捕获当前请求的 Token 和租户上下文
        Long saasId = TenantContextHolder.getSaasId();
        String platformCode = TenantContextHolder.getPlatformCode();

        return () -> {
            try {
                // 2. 【子线程】将捕获的信息设置到子线程的 ThreadLocal 中
                if (saasId != null) {
                    TenantContextHolder.setSaasId(saasId);
                }
                if (platformCode != null) {
                    TenantContextHolder.setPlatformCode(platformCode);
                }
                // 3. 执行真正的业务逻辑
                runnable.run();
            } finally {
                // 4. 【子线程】清理上下文，防止线程池复用导致数据串号
                TenantContextHolder.clearSaasId();
                TenantContextHolder.clearPlatformCode();
//                RequestUtil.clearAccessToken(); // 假设您提供了清理方法
            }
        };
    }
}
