package com.yxt.auth.signature.sdk;

import com.yxt.auth.sdk.core.spi.model.AuthDecision;
import com.yxt.auth.sdk.core.spi.service.TypedAuthService;
import com.yxt.client.RedisClient;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

import javax.annotation.Resource;

@Service
@Slf4j
public class SignatureAuthService implements TypedAuthService {
    @Resource
    private RedisClient signatureRedisClient;
    @Override
    public String getType() {
        return "Signature";
    }

    @Override
    public Mono<AuthDecision> authenticate(ServerWebExchange exchange) {
        String s = signatureRedisClient.GetString();
        log.warn(s);
        AuthDecision authDecision = new AuthDecision();
        return Mono.just(authDecision);
    }
}
