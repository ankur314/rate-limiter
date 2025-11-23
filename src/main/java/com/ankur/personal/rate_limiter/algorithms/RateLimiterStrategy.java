package com.ankur.personal.rate_limiter.algorithms;

import com.ankur.personal.rate_limiter.entities.RateLimitAlgoithm;

public class RateLimiterStrategy {

    public static RateLimiter getRateLimiter(RateLimitAlgoithm algorithm) {
        switch (algorithm) {
            case LEAKY_BUCKET:
                return new LeakyBucket();
            case TOKEN_BUCKET:
                return new TokenBucket();
            case FIXED_WINDOW_COUNTER:
                return new FixedWindowCounter();
            case SLIDING_WINDOW_LOG:
                return new SlidingWindowLog();
            default:
                return new TokenBucket(); // Default algorithm
        }
    }
}
