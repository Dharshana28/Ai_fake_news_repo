package com.example.news_detector.model;

public class AnalyticsResponse {
    
    private long total;
    private long fakeCount;
    private long realCount;
    private double averageConfidence;

    public long getTotal() {
        return total;
    }

    public long getFakeCount() {
        return fakeCount;
    }

    public long getRealCount() {
        return realCount;
    }

    public double getAverageConfidence() {
        return averageConfidence;
    }

    public void setTotal(long total) {
        this.total = total;
    }

    public void setFakeCount(long fakeCount) {
        this.fakeCount = fakeCount;
    }

    public void setRealCount(long realCount) {
        this.realCount = realCount;
    }

    public void setAverageConfidence(double averageConfidence) {
        this.averageConfidence = averageConfidence;
    }


}
