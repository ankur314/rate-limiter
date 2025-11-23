package com.ankur.personal.rate_limiter.services;

import com.ankur.personal.rate_limiter.entities.RateLimitAlgoithm;
import com.ankur.personal.rate_limiter.entities.ThrottlingConfig;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class RateLimiterServiceTest {

    @Test
    void fixedWindowBucketTest1() {
        ThrottlingConfig tc = new ThrottlingConfig(3, 1, 5);
        RateLimiterService rateLimiterService = new RateLimiterService(tc, "client1",
                RateLimitAlgoithm.FIXED_WINDOW_COUNTER);
        assertEquals(true, rateLimiterService.allowRequest());
        assertEquals(true, rateLimiterService.allowRequest());
        assertEquals(true, rateLimiterService.allowRequest());
        assertNotEquals(true, rateLimiterService.allowRequest());
        assertNotEquals(true, rateLimiterService.allowRequest());
    }

    @Test
    void fixedWindowBucketTest2() {
        ThrottlingConfig tc = new ThrottlingConfig(3, 1, 5);
        RateLimiterService rateLimiterService = new RateLimiterService(tc, "client1",
                RateLimitAlgoithm.FIXED_WINDOW_COUNTER);
        assertEquals(true, rateLimiterService.allowRequest());
        assertEquals(true, rateLimiterService.allowRequest());
        assertEquals(true, rateLimiterService.allowRequest());
        rateLimiterService.clear();
        assertEquals(true, rateLimiterService.allowRequest());
        assertEquals(true, rateLimiterService.allowRequest());
        assertEquals(true, rateLimiterService.allowRequest());
        assertNotEquals(true, rateLimiterService.allowRequest());
    }

    @Test
    void slidingWindowLogTest1() {
        ThrottlingConfig tc = new ThrottlingConfig(3, 1, 5);
        RateLimiterService rateLimiterService = new RateLimiterService(tc, "client1",
                RateLimitAlgoithm.SLIDING_WINDOW_LOG);
        assertEquals(true, rateLimiterService.allowRequest());
        assertEquals(true, rateLimiterService.allowRequest());
        assertEquals(true, rateLimiterService.allowRequest());
        assertNotEquals(true, rateLimiterService.allowRequest());
        assertNotEquals(true, rateLimiterService.allowRequest());
    }

    @Test
    void slidingWindowLogTest2() {
        ThrottlingConfig tc = new ThrottlingConfig(3, 1, 5);
        RateLimiterService rateLimiterService = new RateLimiterService(tc, "client1",
                RateLimitAlgoithm.SLIDING_WINDOW_LOG);
        assertEquals(true, rateLimiterService.allowRequest());
        assertEquals(true, rateLimiterService.allowRequest());
        assertEquals(true, rateLimiterService.allowRequest());
        rateLimiterService.clear();
        assertEquals(true, rateLimiterService.allowRequest());
        assertEquals(true, rateLimiterService.allowRequest());
        assertEquals(true, rateLimiterService.allowRequest());
        assertNotEquals(true, rateLimiterService.allowRequest());
    }

    @Test
    void leakyBucketTest1() {
        ThrottlingConfig tc = new ThrottlingConfig(3, 1, 3);
        RateLimiterService rateLimiterService = new RateLimiterService(tc, "client1",
                RateLimitAlgoithm.LEAKY_BUCKET);
        assertEquals(true, rateLimiterService.allowRequest());
        assertEquals(true, rateLimiterService.allowRequest());
        assertEquals(true, rateLimiterService.allowRequest());

    }

    @Test
    void leakyBucketTest2() {
        ThrottlingConfig tc = new ThrottlingConfig(3, 1, 3);
        RateLimiterService rateLimiterService = new RateLimiterService(tc, "client1",
                RateLimitAlgoithm.LEAKY_BUCKET);
        assertEquals(true, rateLimiterService.allowRequest());
        assertEquals(true, rateLimiterService.allowRequest());
        assertEquals(true, rateLimiterService.allowRequest());
        rateLimiterService.clear();
        assertEquals(true, rateLimiterService.allowRequest());
        assertEquals(true, rateLimiterService.allowRequest());
        assertEquals(true, rateLimiterService.allowRequest());
        assertNotEquals(true, rateLimiterService.allowRequest());
    }

    @Test
    void tokenBucketTest1() {
        ThrottlingConfig tc = new ThrottlingConfig(3, 1, 3);
        RateLimiterService rateLimiterService = new RateLimiterService(tc, "client1",
                RateLimitAlgoithm.TOKEN_BUCKET);
        assertEquals(true, rateLimiterService.allowRequest());
        assertEquals(true, rateLimiterService.allowRequest());
        assertEquals(true, rateLimiterService.allowRequest());
        assertNotEquals(true, rateLimiterService.allowRequest());
        assertNotEquals(true, rateLimiterService.allowRequest());
    }

    @Test
    void tokenBucketTest2() {
        ThrottlingConfig tc = new ThrottlingConfig(3, 1, 3);
        RateLimiterService rateLimiterService = new RateLimiterService(tc, "client1",
                RateLimitAlgoithm.TOKEN_BUCKET);
        assertEquals(true, rateLimiterService.allowRequest());
        assertEquals(true, rateLimiterService.allowRequest());
        assertEquals(true, rateLimiterService.allowRequest());
        rateLimiterService.clear();
        assertEquals(true, rateLimiterService.allowRequest());
        assertEquals(true, rateLimiterService.allowRequest());
        assertEquals(true, rateLimiterService.allowRequest());
        assertNotEquals(true, rateLimiterService.allowRequest());
    }
}