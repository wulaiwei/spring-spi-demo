package com.yxt.auth.session.sdk.config;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "auth.redis")
@Getter
@Setter
public class AuthRedisProperties {
    /**
     * 是否启用
     */
    private boolean enabled = true;
    private String host;
    private String port;
}
