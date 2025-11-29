package com.yxt.auth.session.sdk.config;

import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Configuration;

@Configuration
@EnableConfigurationProperties(AuthRedisProperties.class)
// 通过配置控制是否启用，默认启用
@ConditionalOnProperty(prefix = "auth.redis", name = "enabled", havingValue = "true", matchIfMissing = true)
public class AutoConfiguration {
}
