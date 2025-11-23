package com.ankur.personal.rate_limiter.services;

import com.ankur.personal.rate_limiter.algorithms.RateLimiter;
import com.ankur.personal.rate_limiter.algorithms.RateLimiterStrategy;
import com.ankur.personal.rate_limiter.entities.RateLimitAlgoithm;
import com.ankur.personal.rate_limiter.entities.ThrottlingConfig;

public class RateLimiterService {
    ThrottlingConfig throttlingConfig;
    String clientId;
    RateLimitAlgoithm algoithm;
    RateLimiter rl;

    public RateLimiterService(ThrottlingConfig throttlingConfig, String clientId, RateLimitAlgoithm algoithm) {
        this.throttlingConfig = throttlingConfig;
        this.clientId = clientId;
        this.algoithm = algoithm;
        rl = RateLimiterStrategy.getRateLimiter(algoithm);
    }

    public boolean allowRequest() {
        return rl.allowRequest(clientId, throttlingConfig);
    }

    public void clear() {
        rl.clear(clientId, throttlingConfig);
    }
}
