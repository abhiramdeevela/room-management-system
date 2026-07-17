package com.homestay.reservation.service;

import com.homestay.reservation.dto.ReportDto.*;
import java.io.ByteArrayInputStream;

public interface ReportService {
    DashboardStatsResponse getDashboardStats();
    DashboardChartsResponse getDashboardCharts();
    ByteArrayInputStream exportReservationsToExcel();
    ByteArrayInputStream exportRevenueReportToPdf();
}
