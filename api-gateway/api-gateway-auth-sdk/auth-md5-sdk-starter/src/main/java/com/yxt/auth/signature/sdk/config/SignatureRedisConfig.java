package com.yxt.auth.signature.sdk.config;

import com.yxt.auth.signature.sdk.SignatureRedisClient;
import com.yxt.client.RedisClient;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SignatureRedisConfig {
    @Bean
    @Qualifier("signatureRedisClient")
    public RedisClient signatureRedisClient(SignatureRedisProperties signatureRedisProperties){
        return new SignatureRedisClient(signatureRedisProperties);
    }

}
