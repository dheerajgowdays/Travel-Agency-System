package com.travelagency.api.controller;

import com.travelagency.api.dto.ApiResponse;
import com.travelagency.api.dto.DashboardStats;
import com.travelagency.api.service.ReportService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/reports")
@CrossOrigin("*")
public class ReportController {
    private final ReportService reportService;

    public ReportController(ReportService reportService) {
        this.reportService = reportService;
    }

    @GetMapping("/dashboard")
    @PreAuthorize("hasRole('ADMIN')")
    public ApiResponse<DashboardStats> dashboard() {
        return ApiResponse.ok("Dashboard stats", reportService.dashboard());
    }

    @GetMapping("/popular-destinations")
    @PreAuthorize("hasRole('ADMIN')")
    public ApiResponse<Map<String, Long>> popularDestinations() {
        return ApiResponse.ok("Popular destinations", reportService.popularDestinations());
    }

    @GetMapping("/recommendations")
    public ApiResponse<String> recommendations(@RequestParam(defaultValue = "beach") String interest) {
        return ApiResponse.ok("AI recommendation simulation", "Recommended: Goa, Bali, Andaman for interest: " + interest);
    }
}
