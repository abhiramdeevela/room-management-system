package com.homestay.reservation.controller;

import com.homestay.reservation.dto.ReportDto.DashboardChartsResponse;
import com.homestay.reservation.dto.ReportDto.DashboardStatsResponse;
import com.homestay.reservation.service.ReportService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/dashboard")
@PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN', 'MANAGER', 'RECEPTIONIST')")
public class DashboardController {

    @Autowired
    private ReportService reportService;

    @GetMapping("/stats")
    public ResponseEntity<DashboardStatsResponse> getStats() {
        return ResponseEntity.ok(reportService.getDashboardStats());
    }

    @GetMapping("/charts")
    public ResponseEntity<DashboardChartsResponse> getCharts() {
        return ResponseEntity.ok(reportService.getDashboardCharts());
    }
}
