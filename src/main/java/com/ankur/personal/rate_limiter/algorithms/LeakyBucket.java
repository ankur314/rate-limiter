package com.ankur.personal.rate_limiter.algorithms;

import com.ankur.personal.rate_limiter.entities.ThrottlingConfig;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class LeakyBucket implements RateLimiter {

    Map<String, Bucket> bucketMap;

    public LeakyBucket() {
        this.bucketMap = new ConcurrentHashMap<>();
    }

    public static class Bucket {
        int maxAllowedRequests;
        int maxTimeInterval;
        int capacity;
        int bucketSize;
        long lastTimestamp;
        Lock lock;

        public Bucket(int maxAllowedRequests, int maxTimeInterval, int capacity, long lastTimestamp) {
            this.maxAllowedRequests = maxAllowedRequests;
            this.maxTimeInterval = maxTimeInterval;
            this.capacity = capacity;
            this.bucketSize = 0;
            this.lastTimestamp = lastTimestamp;
            lock = new ReentrantLock();

        }

        boolean allow(long time) {
            boolean flag = false;
            lock.lock();
            try {
                int leakRate = maxAllowedRequests / maxTimeInterval;
                long timeElapsed = time - lastTimestamp;
                if (timeElapsed > 0) {
                    lastTimestamp = time;
                    bucketSize -= timeElapsed * leakRate;
                    bucketSize = Math.max(0, bucketSize);
                }
                if (bucketSize < capacity) {
                    this.bucketSize++;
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
        bucketMap.putIfAbsent(clientId, new LeakyBucket.Bucket(config.getMaximumAllowedRequests(),
                config.getTimeWindowInMillis(), config.getCapacity(), System.currentTimeMillis()));
        boolean res = bucketMap.get(clientId).allow(System.currentTimeMillis());
        return res;
    }

    @Override
    public void clear(String clientId, ThrottlingConfig config) {
        bucketMap.put(clientId, new LeakyBucket.Bucket(config.getMaximumAllowedRequests(),
                config.getTimeWindowInMillis(), config.getCapacity(), System.currentTimeMillis()));
    }
}
