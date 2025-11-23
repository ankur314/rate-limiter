package com.ankur.personal.rate_limiter.entities;

public class ThrottlingConfig {

    int maximumAllowedRequests;

    int timeWindowInMillis;

    int capacity;


    public int getCapacity() {
        return capacity;
    }

    public ThrottlingConfig(int maximumAllowedRequests, int timeWindowInMillis, int capacity) {
        this.maximumAllowedRequests = maximumAllowedRequests;
        this.timeWindowInMillis = timeWindowInMillis;
        this.capacity = capacity;
    }

    public int getMaximumAllowedRequests() {
        return maximumAllowedRequests;
    }

    public int getTimeWindowInMillis() {
        return timeWindowInMillis;
    }
}
