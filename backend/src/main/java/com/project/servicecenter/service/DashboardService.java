package com.project.servicecenter.service;

import com.project.servicecenter.dto.DashboardDTO;
import com.project.servicecenter.model.enums.ServiceStatus;
import com.project.servicecenter.repository.*;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class DashboardService {

    private final CustomerRepository customerRepository;
    private final VehicleRepository vehicleRepository;
    private final AppointmentRepository appointmentRepository;
    private final ServiceRecordRepository serviceRecordRepository;
    private final InventoryItemRepository inventoryItemRepository;
    private final InvoiceRepository invoiceRepository;
    private final FeedbackRepository feedbackRepository;

    public DashboardService(CustomerRepository customerRepository, VehicleRepository vehicleRepository,
                            AppointmentRepository appointmentRepository, ServiceRecordRepository serviceRecordRepository,
                            InventoryItemRepository inventoryItemRepository, InvoiceRepository invoiceRepository,
                            FeedbackRepository feedbackRepository) {
        this.customerRepository = customerRepository;
        this.vehicleRepository = vehicleRepository;
        this.appointmentRepository = appointmentRepository;
        this.serviceRecordRepository = serviceRecordRepository;
        this.inventoryItemRepository = inventoryItemRepository;
        this.invoiceRepository = invoiceRepository;
        this.feedbackRepository = feedbackRepository;
    }

    public DashboardDTO getDashboardStats() {
        DashboardDTO dto = new DashboardDTO();

        dto.setTotalCustomers(customerRepository.count());
        dto.setTotalVehicles(vehicleRepository.count());
        dto.setTotalAppointments(appointmentRepository.count());

        dto.setPendingServices(serviceRecordRepository.countByStatus(ServiceStatus.PENDING));
        dto.setInProgressServices(serviceRecordRepository.countByStatus(ServiceStatus.IN_PROGRESS));
        dto.setCompletedServices(serviceRecordRepository.countByStatus(ServiceStatus.COMPLETED));

        // Daily revenue
        LocalDateTime dayStart = LocalDate.now().atStartOfDay();
        LocalDateTime dayEnd = LocalDate.now().atTime(LocalTime.MAX);
        dto.setDailyRevenue(invoiceRepository.calculateTotalRevenueBetween(dayStart, dayEnd));

        // Monthly revenue
        LocalDateTime monthStart = LocalDate.now().withDayOfMonth(1).atStartOfDay();
        dto.setMonthlyRevenue(invoiceRepository.calculateTotalRevenueBetween(monthStart, dayEnd));

        // Low stock
        dto.setLowStockItems(inventoryItemRepository.findLowStockItems().size());

        // Average rating
        dto.setAverageRating(feedbackRepository.findAverageRating());

        // Top services
        List<Object[]> topServices = serviceRecordRepository.findMostFrequentServices();
        List<Map<String, Object>> topServicesList = topServices.stream()
                .limit(5)
                .map(row -> {
                    Map<String, Object> map = new HashMap<>();
                    map.put("name", row[0]);
                    map.put("count", row[1]);
                    return map;
                })
                .collect(Collectors.toList());
        dto.setTopServices(topServicesList);

        // Monthly revenue chart (last 6 months)
        List<Map<String, Object>> revenueChart = new ArrayList<>();
        for (int i = 5; i >= 0; i--) {
            LocalDate month = LocalDate.now().minusMonths(i);
            LocalDateTime mStart = month.withDayOfMonth(1).atStartOfDay();
            LocalDateTime mEnd = month.withDayOfMonth(month.lengthOfMonth()).atTime(LocalTime.MAX);
            BigDecimal revenue = invoiceRepository.calculateTotalRevenueBetween(mStart, mEnd);

            Map<String, Object> point = new HashMap<>();
            point.put("month", month.getMonth().toString().substring(0, 3));
            point.put("revenue", revenue);
            revenueChart.add(point);
        }
        dto.setMonthlyRevenueChart(revenueChart);

        return dto;
    }
}
