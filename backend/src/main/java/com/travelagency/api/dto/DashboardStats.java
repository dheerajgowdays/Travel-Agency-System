package com.travelagency.api.dto;

public record DashboardStats(long totalBookings, long totalPackages, long totalCustomers, double monthlyRevenue, long upcomingTrips, long recentBookings) {}
