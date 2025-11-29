package com.yxt.auth.session.sdk.config;

import com.yxt.auth.session.sdk.SessionRedisClient;
import com.yxt.client.RedisClient;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SessionRedisConfig {
    @Bean
    @Qualifier("sessionRedisClient")
    public RedisClient sessionRedisClient(AuthRedisProperties authRedisProperties){
        return new SessionRedisClient(authRedisProperties);
    }

}
