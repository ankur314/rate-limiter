package com.ankur.personal.rate_limiter.entities;

public enum RateLimitAlgoithm {
    FIXED_WINDOW_COUNTER,
    SLIDING_WINDOW_LOG,
    TOKEN_BUCKET,
    LEAKY_BUCKET
}
