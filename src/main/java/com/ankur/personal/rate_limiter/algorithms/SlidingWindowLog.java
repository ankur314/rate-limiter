package com.ankur.personal.rate_limiter.algorithms;

import com.ankur.personal.rate_limiter.entities.ThrottlingConfig;

import java.util.LinkedList;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.locks.ReentrantLock;

public class SlidingWindowLog implements RateLimiter{

    Map<String, SlidingWindow> windowMap;

    public SlidingWindowLog() {
        this.windowMap = new ConcurrentHashMap<>();;
    }

    public static class SlidingWindow {
        int maxAllowedRequests;
        int maxTimeWindow;
        Queue<Long> timestamps;
        long currTimeMillis;
        ReentrantLock lock;

        public SlidingWindow(int maxAllowedRequests, int maxTimeWindow) {
            this.maxAllowedRequests = maxAllowedRequests;
            this.maxTimeWindow = maxTimeWindow;
            this.timestamps = new LinkedList<>();
            this.currTimeMillis = System.currentTimeMillis();
            lock = new ReentrantLock();
        }

        public boolean allow(long time) {
            lock.lock();
            boolean res = false;
            try {
                while (!timestamps.isEmpty() && System.currentTimeMillis() - timestamps.peek() > maxTimeWindow) {
                    timestamps.poll();
                }
                if (timestamps.size() < maxAllowedRequests) {
                    timestamps.add(time);
                    res = true;
                }
            } finally {
                lock.unlock();
            }
            return res;
        }
    }

    @Override
    public boolean allowRequest(String clientId, ThrottlingConfig config) {
        windowMap.putIfAbsent(clientId, new SlidingWindow(config.getMaximumAllowedRequests(),
                config.getTimeWindowInMillis()));
        return windowMap.get(clientId).allow(System.currentTimeMillis());
    }

    @Override
    public void clear(String clientId, ThrottlingConfig config) {
        windowMap.put(clientId, new SlidingWindow(config.getMaximumAllowedRequests(),
                config.getTimeWindowInMillis()));
    }
}
