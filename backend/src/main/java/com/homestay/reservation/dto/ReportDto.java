package com.homestay.reservation.dto;

import java.math.BigDecimal;
import java.util.List;

public class ReportDto {

    public static class DashboardStatsResponse {

        private long totalProperties;
        private long totalRooms;
        private long availableRooms;
        private long reservedRooms;
        private long occupiedRooms;
        private long todaysCheckIns;
        private long todaysCheckOuts;
        private long totalGuests;
        private BigDecimal monthlyRevenue;
        private BigDecimal pendingPayments;
        public DashboardStatsResponse() {}

        public DashboardStatsResponse(long totalProperties, long totalRooms, long availableRooms, long reservedRooms, long occupiedRooms, long todaysCheckIns, long todaysCheckOuts, long totalGuests, BigDecimal monthlyRevenue, BigDecimal pendingPayments) {
            this.totalProperties = totalProperties;
            this.totalRooms = totalRooms;
            this.availableRooms = availableRooms;
            this.reservedRooms = reservedRooms;
            this.occupiedRooms = occupiedRooms;
            this.todaysCheckIns = todaysCheckIns;
            this.todaysCheckOuts = todaysCheckOuts;
            this.totalGuests = totalGuests;
            this.monthlyRevenue = monthlyRevenue;
            this.pendingPayments = pendingPayments;
        }

        public long getTotalProperties() {
            return this.totalProperties;
        }

        public void setTotalProperties(long totalProperties) {
            this.totalProperties = totalProperties;
        }

        public long getTotalRooms() {
            return this.totalRooms;
        }

        public void setTotalRooms(long totalRooms) {
            this.totalRooms = totalRooms;
        }

        public long getAvailableRooms() {
            return this.availableRooms;
        }

        public void setAvailableRooms(long availableRooms) {
            this.availableRooms = availableRooms;
        }

        public long getReservedRooms() {
            return this.reservedRooms;
        }

        public void setReservedRooms(long reservedRooms) {
            this.reservedRooms = reservedRooms;
        }

        public long getOccupiedRooms() {
            return this.occupiedRooms;
        }

        public void setOccupiedRooms(long occupiedRooms) {
            this.occupiedRooms = occupiedRooms;
        }

        public long getTodaysCheckIns() {
            return this.todaysCheckIns;
        }

        public void setTodaysCheckIns(long todaysCheckIns) {
            this.todaysCheckIns = todaysCheckIns;
        }

        public long getTodaysCheckOuts() {
            return this.todaysCheckOuts;
        }

        public void setTodaysCheckOuts(long todaysCheckOuts) {
            this.todaysCheckOuts = todaysCheckOuts;
        }

        public long getTotalGuests() {
            return this.totalGuests;
        }

        public void setTotalGuests(long totalGuests) {
            this.totalGuests = totalGuests;
        }

        public BigDecimal getMonthlyRevenue() {
            return this.monthlyRevenue;
        }

        public void setMonthlyRevenue(BigDecimal monthlyRevenue) {
            this.monthlyRevenue = monthlyRevenue;
        }

        public BigDecimal getPendingPayments() {
            return this.pendingPayments;
        }

        public void setPendingPayments(BigDecimal pendingPayments) {
            this.pendingPayments = pendingPayments;
        }

        public static DashboardStatsResponseBuilder builder() {
            return new DashboardStatsResponseBuilder();
        }

        public static class DashboardStatsResponseBuilder {
            private long totalProperties;
            private long totalRooms;
            private long availableRooms;
            private long reservedRooms;
            private long occupiedRooms;
            private long todaysCheckIns;
            private long todaysCheckOuts;
            private long totalGuests;
            private BigDecimal monthlyRevenue;
            private BigDecimal pendingPayments;

            public DashboardStatsResponseBuilder totalProperties(long totalProperties) {
                this.totalProperties = totalProperties;
                return this;
            }

            public DashboardStatsResponseBuilder totalRooms(long totalRooms) {
                this.totalRooms = totalRooms;
                return this;
            }

            public DashboardStatsResponseBuilder availableRooms(long availableRooms) {
                this.availableRooms = availableRooms;
                return this;
            }

            public DashboardStatsResponseBuilder reservedRooms(long reservedRooms) {
                this.reservedRooms = reservedRooms;
                return this;
            }

            public DashboardStatsResponseBuilder occupiedRooms(long occupiedRooms) {
                this.occupiedRooms = occupiedRooms;
                return this;
            }

            public DashboardStatsResponseBuilder todaysCheckIns(long todaysCheckIns) {
                this.todaysCheckIns = todaysCheckIns;
                return this;
            }

            public DashboardStatsResponseBuilder todaysCheckOuts(long todaysCheckOuts) {
                this.todaysCheckOuts = todaysCheckOuts;
                return this;
            }

            public DashboardStatsResponseBuilder totalGuests(long totalGuests) {
                this.totalGuests = totalGuests;
                return this;
            }

            public DashboardStatsResponseBuilder monthlyRevenue(BigDecimal monthlyRevenue) {
                this.monthlyRevenue = monthlyRevenue;
                return this;
            }

            public DashboardStatsResponseBuilder pendingPayments(BigDecimal pendingPayments) {
                this.pendingPayments = pendingPayments;
                return this;
            }

            public DashboardStatsResponse build() {
                return new DashboardStatsResponse(this.totalProperties, this.totalRooms, this.availableRooms, this.reservedRooms, this.occupiedRooms, this.todaysCheckIns, this.todaysCheckOuts, this.totalGuests, this.monthlyRevenue, this.pendingPayments);
                }
        }

    }

    public static class ChartDataPoint {

        private String label; // e.g. "January", "2026-07-12"
        private BigDecimal value; // numeric decimal
        private double percentage; // optional percentage
        private long count; // optional count
        public ChartDataPoint() {}

        public ChartDataPoint(String label, BigDecimal value, double percentage, long count) {
            this.label = label;
            this.value = value;
            this.percentage = percentage;
            this.count = count;
        }

        public String getLabel() {
            return this.label;
        }

        public void setLabel(String label) {
            this.label = label;
        }

        public BigDecimal getValue() {
            return this.value;
        }

        public void setValue(BigDecimal value) {
            this.value = value;
        }

        public double getPercentage() {
            return this.percentage;
        }

        public void setPercentage(double percentage) {
            this.percentage = percentage;
        }

        public long getCount() {
            return this.count;
        }

        public void setCount(long count) {
            this.count = count;
        }

        public static ChartDataPointBuilder builder() {
            return new ChartDataPointBuilder();
        }

        public static class ChartDataPointBuilder {
            private String label;
            private BigDecimal value;
            private double percentage;
            private long count;

            public ChartDataPointBuilder label(String label) {
                this.label = label;
                return this;
            }

            public ChartDataPointBuilder value(BigDecimal value) {
                this.value = value;
                return this;
            }

            public ChartDataPointBuilder percentage(double percentage) {
                this.percentage = percentage;
                return this;
            }

            public ChartDataPointBuilder count(long count) {
                this.count = count;
                return this;
            }

            public ChartDataPoint build() {
                return new ChartDataPoint(this.label, this.value, this.percentage, this.count);
                }
        }

    }

    public static class DashboardChartsResponse {

        private List<ChartDataPoint> monthlyBookings;
        private List<ChartDataPoint> revenueChart;
        private List<ChartDataPoint> occupancyRate;
        private List<ChartDataPoint> bookingStatus; // PENDING, CONFIRMED etc
        private List<ChartDataPoint> roomAvailability; // AVAILABLE, CLEANING etc
        public DashboardChartsResponse() {}

        public DashboardChartsResponse(List<ChartDataPoint> monthlyBookings, List<ChartDataPoint> revenueChart, List<ChartDataPoint> occupancyRate, List<ChartDataPoint> bookingStatus, List<ChartDataPoint> roomAvailability) {
            this.monthlyBookings = monthlyBookings;
            this.revenueChart = revenueChart;
            this.occupancyRate = occupancyRate;
            this.bookingStatus = bookingStatus;
            this.roomAvailability = roomAvailability;
        }

        public List<ChartDataPoint> getMonthlyBookings() {
            return this.monthlyBookings;
        }

        public void setMonthlyBookings(List<ChartDataPoint> monthlyBookings) {
            this.monthlyBookings = monthlyBookings;
        }

        public List<ChartDataPoint> getRevenueChart() {
            return this.revenueChart;
        }

        public void setRevenueChart(List<ChartDataPoint> revenueChart) {
            this.revenueChart = revenueChart;
        }

        public List<ChartDataPoint> getOccupancyRate() {
            return this.occupancyRate;
        }

        public void setOccupancyRate(List<ChartDataPoint> occupancyRate) {
            this.occupancyRate = occupancyRate;
        }

        public List<ChartDataPoint> getBookingStatus() {
            return this.bookingStatus;
        }

        public void setBookingStatus(List<ChartDataPoint> bookingStatus) {
            this.bookingStatus = bookingStatus;
        }

        public List<ChartDataPoint> getRoomAvailability() {
            return this.roomAvailability;
        }

        public void setRoomAvailability(List<ChartDataPoint> roomAvailability) {
            this.roomAvailability = roomAvailability;
        }

        public static DashboardChartsResponseBuilder builder() {
            return new DashboardChartsResponseBuilder();
        }

        public static class DashboardChartsResponseBuilder {
            private List<ChartDataPoint> monthlyBookings;
            private List<ChartDataPoint> revenueChart;
            private List<ChartDataPoint> occupancyRate;
            private List<ChartDataPoint> bookingStatus;
            private List<ChartDataPoint> roomAvailability;

            public DashboardChartsResponseBuilder monthlyBookings(List<ChartDataPoint> monthlyBookings) {
                this.monthlyBookings = monthlyBookings;
                return this;
            }

            public DashboardChartsResponseBuilder revenueChart(List<ChartDataPoint> revenueChart) {
                this.revenueChart = revenueChart;
                return this;
            }

            public DashboardChartsResponseBuilder occupancyRate(List<ChartDataPoint> occupancyRate) {
                this.occupancyRate = occupancyRate;
                return this;
            }

            public DashboardChartsResponseBuilder bookingStatus(List<ChartDataPoint> bookingStatus) {
                this.bookingStatus = bookingStatus;
                return this;
            }

            public DashboardChartsResponseBuilder roomAvailability(List<ChartDataPoint> roomAvailability) {
                this.roomAvailability = roomAvailability;
                return this;
            }

            public DashboardChartsResponse build() {
                return new DashboardChartsResponse(this.monthlyBookings, this.revenueChart, this.occupancyRate, this.bookingStatus, this.roomAvailability);
                }
        }

    }

    public static class GuestReportItem {

        private Long customerId;
        private String name;
        private String email;
        private String phone;
        private long totalBookings;
        private BigDecimal totalSpent;
        public GuestReportItem() {}

        public GuestReportItem(Long customerId, String name, String email, String phone, long totalBookings, BigDecimal totalSpent) {
            this.customerId = customerId;
            this.name = name;
            this.email = email;
            this.phone = phone;
            this.totalBookings = totalBookings;
            this.totalSpent = totalSpent;
        }

        public Long getCustomerId() {
            return this.customerId;
        }

        public void setCustomerId(Long customerId) {
            this.customerId = customerId;
        }

        public String getName() {
            return this.name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public String getEmail() {
            return this.email;
        }

        public void setEmail(String email) {
            this.email = email;
        }

        public String getPhone() {
            return this.phone;
        }

        public void setPhone(String phone) {
            this.phone = phone;
        }

        public long getTotalBookings() {
            return this.totalBookings;
        }

        public void setTotalBookings(long totalBookings) {
            this.totalBookings = totalBookings;
        }

        public BigDecimal getTotalSpent() {
            return this.totalSpent;
        }

        public void setTotalSpent(BigDecimal totalSpent) {
            this.totalSpent = totalSpent;
        }

        public static GuestReportItemBuilder builder() {
            return new GuestReportItemBuilder();
        }

        public static class GuestReportItemBuilder {
            private Long customerId;
            private String name;
            private String email;
            private String phone;
            private long totalBookings;
            private BigDecimal totalSpent;

            public GuestReportItemBuilder customerId(Long customerId) {
                this.customerId = customerId;
                return this;
            }

            public GuestReportItemBuilder name(String name) {
                this.name = name;
                return this;
            }

            public GuestReportItemBuilder email(String email) {
                this.email = email;
                return this;
            }

            public GuestReportItemBuilder phone(String phone) {
                this.phone = phone;
                return this;
            }

            public GuestReportItemBuilder totalBookings(long totalBookings) {
                this.totalBookings = totalBookings;
                return this;
            }

            public GuestReportItemBuilder totalSpent(BigDecimal totalSpent) {
                this.totalSpent = totalSpent;
                return this;
            }

            public GuestReportItem build() {
                return new GuestReportItem(this.customerId, this.name, this.email, this.phone, this.totalBookings, this.totalSpent);
                }
        }

    }

    public static class OccupancyReportItem {

        private String propertyName;
        private long totalRooms;
        private long occupiedRooms;
        private double occupancyRate;
        public OccupancyReportItem() {}

        public OccupancyReportItem(String propertyName, long totalRooms, long occupiedRooms, double occupancyRate) {
            this.propertyName = propertyName;
            this.totalRooms = totalRooms;
            this.occupiedRooms = occupiedRooms;
            this.occupancyRate = occupancyRate;
        }

        public String getPropertyName() {
            return this.propertyName;
        }

        public void setPropertyName(String propertyName) {
            this.propertyName = propertyName;
        }

        public long getTotalRooms() {
            return this.totalRooms;
        }

        public void setTotalRooms(long totalRooms) {
            this.totalRooms = totalRooms;
        }

        public long getOccupiedRooms() {
            return this.occupiedRooms;
        }

        public void setOccupiedRooms(long occupiedRooms) {
            this.occupiedRooms = occupiedRooms;
        }

        public double getOccupancyRate() {
            return this.occupancyRate;
        }

        public void setOccupancyRate(double occupancyRate) {
            this.occupancyRate = occupancyRate;
        }

        public static OccupancyReportItemBuilder builder() {
            return new OccupancyReportItemBuilder();
        }

        public static class OccupancyReportItemBuilder {
            private String propertyName;
            private long totalRooms;
            private long occupiedRooms;
            private double occupancyRate;

            public OccupancyReportItemBuilder propertyName(String propertyName) {
                this.propertyName = propertyName;
                return this;
            }

            public OccupancyReportItemBuilder totalRooms(long totalRooms) {
                this.totalRooms = totalRooms;
                return this;
            }

            public OccupancyReportItemBuilder occupiedRooms(long occupiedRooms) {
                this.occupiedRooms = occupiedRooms;
                return this;
            }

            public OccupancyReportItemBuilder occupancyRate(double occupancyRate) {
                this.occupancyRate = occupancyRate;
                return this;
            }

            public OccupancyReportItem build() {
                return new OccupancyReportItem(this.propertyName, this.totalRooms, this.occupiedRooms, this.occupancyRate);
                }
        }

    }
}
