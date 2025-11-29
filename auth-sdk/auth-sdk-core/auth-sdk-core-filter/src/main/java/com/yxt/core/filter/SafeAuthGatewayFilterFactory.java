package com.yxt.core.filter;

import com.yxt.auth.sdk.core.spi.service.TypedAuthService;
import com.yxt.core.filter.registry.AuthServiceRegistry;
import org.springframework.cloud.gateway.filter.GatewayFilter;
import org.springframework.cloud.gateway.filter.factory.AbstractGatewayFilterFactory;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;
import java.util.Map;

@Component
public class SafeAuthGatewayFilterFactory extends AbstractGatewayFilterFactory<SafeAuthGatewayFilterFactory.Config> {
    @Resource
    private AuthServiceRegistry authServiceRegistry;

    public SafeAuthGatewayFilterFactory() {
        super(Config.class);
    }
    @Override
    public GatewayFilter apply(Config config) {
        return (exchange, chain) -> {
            Map<String, TypedAuthService> services = authServiceRegistry.getServices();
            services.forEach((type, service) -> {
                authServiceRegistry.authenticate(type, exchange);
            });
            // 拦截逻辑
            return chain.filter(exchange);
        };
    }

    public static class Config {
        // 配置字段
    }
}
