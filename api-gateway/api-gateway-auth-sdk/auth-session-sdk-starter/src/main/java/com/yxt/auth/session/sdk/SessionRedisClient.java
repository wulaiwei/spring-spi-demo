package com.yxt.auth.session.sdk;

import com.yxt.auth.session.sdk.config.AuthRedisProperties;
import com.yxt.client.RedisClient;

public class SessionRedisClient implements RedisClient {
    private final AuthRedisProperties authRedisProperties;

    public SessionRedisClient(AuthRedisProperties authRedisProperties) {
        this.authRedisProperties = authRedisProperties;
    }


    @Override
    public String GetString() {
        return "Session" + authRedisProperties.getHost() + authRedisProperties.getPort();
    }
}
