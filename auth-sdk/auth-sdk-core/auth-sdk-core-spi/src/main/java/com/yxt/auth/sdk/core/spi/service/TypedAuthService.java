package com.yxt.auth.sdk.core.spi.service;

public interface TypedAuthService extends AuthService {
    /**
     * 唯一类型标识（如 SESSION_B / API_KEY / OAUTH 等），用于请求分发。
     */
    String getType();
}