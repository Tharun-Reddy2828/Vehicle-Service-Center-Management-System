package com.project.servicecenter.dto;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

/** Dashboard statistics DTO */
public class DashboardDTO {
    private long totalCustomers;
    private long totalVehicles;
    private long totalAppointments;
    private long pendingServices;
    private long inProgressServices;
    private long completedServices;
    private BigDecimal dailyRevenue;
    private BigDecimal monthlyRevenue;
    private long lowStockItems;
    private Double averageRating;
    private List<Map<String, Object>> recentAppointments;
    private List<Map<String, Object>> topServices;
    private List<Map<String, Object>> monthlyRevenueChart;

    public DashboardDTO() {}

    // Getters and Setters
    public long getTotalCustomers() { return totalCustomers; }
    public void setTotalCustomers(long totalCustomers) { this.totalCustomers = totalCustomers; }

    public long getTotalVehicles() { return totalVehicles; }
    public void setTotalVehicles(long totalVehicles) { this.totalVehicles = totalVehicles; }

    public long getTotalAppointments() { return totalAppointments; }
    public void setTotalAppointments(long totalAppointments) { this.totalAppointments = totalAppointments; }

    public long getPendingServices() { return pendingServices; }
    public void setPendingServices(long pendingServices) { this.pendingServices = pendingServices; }

    public long getInProgressServices() { return inProgressServices; }
    public void setInProgressServices(long inProgressServices) { this.inProgressServices = inProgressServices; }

    public long getCompletedServices() { return completedServices; }
    public void setCompletedServices(long completedServices) { this.completedServices = completedServices; }

    public BigDecimal getDailyRevenue() { return dailyRevenue; }
    public void setDailyRevenue(BigDecimal dailyRevenue) { this.dailyRevenue = dailyRevenue; }

    public BigDecimal getMonthlyRevenue() { return monthlyRevenue; }
    public void setMonthlyRevenue(BigDecimal monthlyRevenue) { this.monthlyRevenue = monthlyRevenue; }

    public long getLowStockItems() { return lowStockItems; }
    public void setLowStockItems(long lowStockItems) { this.lowStockItems = lowStockItems; }

    public Double getAverageRating() { return averageRating; }
    public void setAverageRating(Double averageRating) { this.averageRating = averageRating; }

    public List<Map<String, Object>> getRecentAppointments() { return recentAppointments; }
    public void setRecentAppointments(List<Map<String, Object>> recentAppointments) { this.recentAppointments = recentAppointments; }

    public List<Map<String, Object>> getTopServices() { return topServices; }
    public void setTopServices(List<Map<String, Object>> topServices) { this.topServices = topServices; }

    public List<Map<String, Object>> getMonthlyRevenueChart() { return monthlyRevenueChart; }
    public void setMonthlyRevenueChart(List<Map<String, Object>> monthlyRevenueChart) { this.monthlyRevenueChart = monthlyRevenueChart; }
}
