package org.example.managers;

public class MetricsManager {
    private int successCount = 0;
    private int failureCount = 0;
    private long time = 0;

    public void success() {
        this.successCount++;
    }

    public void failure() {
        this.failureCount++;
    }

    public void addTime(long time) {
        this.time += time;
    }

    public long getAverageTime() {
        return this.time/(successCount+failureCount);
    }

    public int getSuccessCount() {
        return successCount;
    }

    public int getFailureCount() {
        return failureCount;
    }
}

