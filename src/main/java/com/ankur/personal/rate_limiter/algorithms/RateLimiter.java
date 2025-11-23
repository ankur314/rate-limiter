package com.ankur.personal.rate_limiter.algorithms;

import com.ankur.personal.rate_limiter.entities.ThrottlingConfig;

public interface RateLimiter {

    boolean allowRequest(String clientId, ThrottlingConfig config);

    void clear(String clientId, ThrottlingConfig config);
}
