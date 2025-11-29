package com.yxt.auth.sdk.core.spi.service;

import com.yxt.auth.sdk.core.spi.model.AuthDecision;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

public interface AuthService {
    /**
     * Spring Bean 友好的鉴权入口：实现类只要注册为 Bean 即可被聚合
     * （如需跨模块，也可以保留 SPI 声明，但推荐走 IoC 注入）。
     */
    Mono<AuthDecision> authenticate(ServerWebExchange exchange);
}
