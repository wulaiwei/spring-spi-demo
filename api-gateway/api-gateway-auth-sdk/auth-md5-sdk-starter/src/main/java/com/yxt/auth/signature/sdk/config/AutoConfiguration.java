package com.yxt.auth.signature.sdk.config;

import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Configuration;

@Configuration
@EnableConfigurationProperties(SignatureRedisProperties.class)
// 通过配置控制是否启用，默认启用
@ConditionalOnProperty(prefix = "signature.redis", name = "enabled", havingValue = "true", matchIfMissing = true)
public class AutoConfiguration {
}
