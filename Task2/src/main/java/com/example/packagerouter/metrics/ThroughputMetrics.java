package com.example.packagerouter.metrics;

public final class ThroughputMetrics {
    private int processedCount;

    public void recordSuccessfulAssignment() {
        processedCount++;
    }

    public int processedCount() {
        return processedCount;
    }
}