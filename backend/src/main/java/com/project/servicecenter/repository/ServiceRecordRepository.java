package com.project.servicecenter.repository;

import com.project.servicecenter.model.ServiceRecord;
import com.project.servicecenter.model.enums.ServiceStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

public interface ServiceRecordRepository extends JpaRepository<ServiceRecord, Long> {
    List<ServiceRecord> findByVehicleId(Long vehicleId);
    List<ServiceRecord> findByCustomerId(Long customerId);
    List<ServiceRecord> findByStatus(ServiceStatus status);
    List<ServiceRecord> findByMechanicName(String mechanicName);

    @Query("SELECT COALESCE(SUM(s.totalCost), 0) FROM ServiceRecord s WHERE s.createdAt BETWEEN ?1 AND ?2")
    BigDecimal calculateRevenueBetween(LocalDateTime start, LocalDateTime end);

    @Query("SELECT s.serviceType, COUNT(s) FROM ServiceRecord s GROUP BY s.serviceType ORDER BY COUNT(s) DESC")
    List<Object[]> findMostFrequentServices();

    long countByStatus(ServiceStatus status);
}
