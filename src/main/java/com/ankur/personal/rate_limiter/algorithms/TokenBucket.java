package com.ankur.personal.rate_limiter.algorithms;

import com.ankur.personal.rate_limiter.entities.ThrottlingConfig;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class TokenBucket implements RateLimiter {

    Map<String, Bucket> bucketMap;

    public TokenBucket() {
        this.bucketMap = new ConcurrentHashMap<>();
    }

    public static class Bucket {

        int maxAllowedRequests;
        int maxTimeInterval;
        long lastTimestamp;
        int tokens;
        Lock lock;
        int capacity;

        public Bucket(int maxAllowedRequests, int maxTimeInterval, long lastTimestamp, int capacity) {
            this.maxAllowedRequests = maxAllowedRequests;
            this.maxTimeInterval = maxTimeInterval;
            this.lastTimestamp = lastTimestamp;
            tokens = capacity;
            lock = new ReentrantLock();
            this.capacity = capacity;
        }

        public boolean allow(long time) {
            boolean flag = false;
            lock.lock();
            try {
                long timeElapsed = time - lastTimestamp;
                int tokenFillRate = maxAllowedRequests / maxTimeInterval;

                if (timeElapsed > 0) {
                    lastTimestamp = time;
                    tokens += timeElapsed * tokenFillRate;
                    tokens = Math.min(capacity, tokens);
                }

                if (tokens > 0) {
                    tokens--;
                    flag = true;
                }
            } finally {
                lock.unlock();
            }
            return flag;
        }
    }

    @Override
    public boolean allowRequest(String clientId, ThrottlingConfig config) {
        bucketMap.putIfAbsent(clientId, new Bucket(config.getMaximumAllowedRequests(), config.getTimeWindowInMillis(),
                System.currentTimeMillis(), config.getCapacity()));
        boolean res = bucketMap.get(clientId).allow(System.currentTimeMillis());
        return res;
    }

    @Override
    public void clear(String clientId, ThrottlingConfig config) {
        bucketMap.put(clientId, new Bucket(config.getMaximumAllowedRequests(), config.getTimeWindowInMillis(),
                System.currentTimeMillis(), config.getCapacity()));
    }
}
