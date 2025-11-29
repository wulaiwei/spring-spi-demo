package com.yxt.core.filter.config;

import com.yxt.auth.sdk.core.spi.service.TypedAuthService;
import com.yxt.core.filter.registry.AuthServiceRegistry;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class AuthConfiguration {

    @Bean
    public AuthServiceRegistry authServiceRegistry(List<TypedAuthService> services) {
        return new AuthServiceRegistry(services);
    }
}