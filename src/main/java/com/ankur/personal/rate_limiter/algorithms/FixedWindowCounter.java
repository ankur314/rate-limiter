package com.ankur.personal.rate_limiter.algorithms;

import com.ankur.personal.rate_limiter.entities.ThrottlingConfig;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

public class FixedWindowCounter implements RateLimiter{

    Map<String, FixedWindow> windowsMap;

    public FixedWindowCounter() {
        this.windowsMap = new ConcurrentHashMap<>();
    }

    public static class FixedWindow {

        long currWindow;
        int maxTimeThreshold;
        int maxAllowedRequests;
        AtomicInteger currRequestCount;

        public FixedWindow(long currWindow, int maxTimeThreshold, int maxAllowedRequests, int currRequestCount) {
            this.currWindow = currWindow;
            this.maxTimeThreshold = maxTimeThreshold;
            this.maxAllowedRequests = maxAllowedRequests;
            this.currRequestCount = new AtomicInteger(currRequestCount);
        }

        public boolean allow(long time) {
            if (time - currWindow > maxTimeThreshold) {
                currWindow = time;
                currRequestCount = new AtomicInteger(0);
            }
            if (currRequestCount.get() < maxAllowedRequests) {
                currRequestCount.incrementAndGet();
                return true;
            } else {
                return false;
            }
        }


    }

    @Override
    public boolean allowRequest(String clientId, ThrottlingConfig config) {
        windowsMap.putIfAbsent(clientId, new FixedWindow(System.currentTimeMillis(),
                config.getTimeWindowInMillis(), config.getMaximumAllowedRequests(), 0));
        return windowsMap.get(clientId).allow(System.currentTimeMillis());
    }

    @Override
    public void clear(String clientId, ThrottlingConfig config) {
        windowsMap.put(clientId, new FixedWindow(System.currentTimeMillis(),
                config.getTimeWindowInMillis(), config.getMaximumAllowedRequests(), 0));
    }
}
