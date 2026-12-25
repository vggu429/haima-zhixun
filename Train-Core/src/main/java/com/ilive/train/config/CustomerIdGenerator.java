package com.ilive.train.config;

import com.baomidou.mybatisplus.core.incrementer.IdentifierGenerator;
import com.ilive.common.core.enums.KeyGenerator;
import org.springframework.stereotype.Component;

/**
 * @author lec
 */
@Component
public class CustomerIdGenerator implements IdentifierGenerator {
    @Override
    public Number nextId(Object entity) {
        // 填充本身的Id生成器，
        return KeyGenerator.INSTANCE.getInstance().nextId();
    }
}
