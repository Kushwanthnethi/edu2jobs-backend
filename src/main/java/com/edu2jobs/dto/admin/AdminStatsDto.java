package com.edu2jobs.dto.admin;

public class AdminStatsDto {

    private long totalUsers;
    private long totalPredictions;
    private long activeUsers;
    private double avgConfidence;

    public AdminStatsDto(
            long totalUsers,
            long totalPredictions,
            long activeUsers,
            double avgConfidence
    ) {
        this.totalUsers = totalUsers;
        this.totalPredictions = totalPredictions;
        this.activeUsers = activeUsers;
        this.avgConfidence = avgConfidence;
    }

    public long getTotalUsers() { return totalUsers; }
    public long getTotalPredictions() { return totalPredictions; }
    public long getActiveUsers() { return activeUsers; }
    public double getAvgConfidence() { return avgConfidence; }
}
