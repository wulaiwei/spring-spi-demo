package com.yxt.auth.signature.sdk;

import com.yxt.auth.signature.sdk.config.SignatureRedisProperties;
import com.yxt.client.RedisClient;

public class SignatureRedisClient implements RedisClient {
    private final SignatureRedisProperties signatureRedisProperties;

    public SignatureRedisClient(SignatureRedisProperties signatureRedisProperties) {
        this.signatureRedisProperties = signatureRedisProperties;
    }

    @Override
    public String GetString() {
        return "Signature" + signatureRedisProperties.getHost() + signatureRedisProperties.getPort();
    }
}
