package com.yxt.core.filter.registry;

import com.yxt.auth.sdk.core.spi.model.AuthDecision;
import com.yxt.auth.sdk.core.spi.service.TypedAuthService;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

public final class AuthServiceRegistry {
    private final Map<String, TypedAuthService> services = new ConcurrentHashMap<>();

    public AuthServiceRegistry(Collection<TypedAuthService> services) {
        services.forEach(service -> this.services.put(service.getType(), service));
    }

    public AuthServiceRegistry register(TypedAuthService service) {
        services.put(service.getType(), service);
        return this;
    }

    public Mono<AuthDecision> authenticate(String type, ServerWebExchange exchange) {
        Objects.requireNonNull(type, "type");
        TypedAuthService service = services.get(type);
        if (service == null) {
            return Mono.just(new AuthDecision());
        }
        return service.authenticate(exchange);
    }

    public Map<String, TypedAuthService> getServices() {
        return Collections.unmodifiableMap(new HashMap<>(services));
    }
}