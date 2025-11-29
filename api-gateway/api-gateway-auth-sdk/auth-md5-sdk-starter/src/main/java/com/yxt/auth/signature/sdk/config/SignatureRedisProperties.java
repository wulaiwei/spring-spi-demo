package com.yxt.auth.signature.sdk.config;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "signature.redis")
@Getter
@Setter
public class SignatureRedisProperties {
    /**
     * 是否启用
     */
    private boolean enabled = true;
    private String host;
    private String port;
}
