package com.project.servicecenter.service;

import com.project.servicecenter.exception.ResourceNotFoundException;
import com.project.servicecenter.model.ServiceRecord;
import com.project.servicecenter.model.enums.ServiceStatus;
import com.project.servicecenter.repository.CustomerRepository;
import com.project.servicecenter.repository.ServiceRecordRepository;
import com.project.servicecenter.repository.VehicleRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class ServiceRecordService {

    private final ServiceRecordRepository serviceRecordRepository;
    private final CustomerRepository customerRepository;
    private final VehicleRepository vehicleRepository;

    public ServiceRecordService(ServiceRecordRepository serviceRecordRepository,
                                CustomerRepository customerRepository,
                                VehicleRepository vehicleRepository) {
        this.serviceRecordRepository = serviceRecordRepository;
        this.customerRepository = customerRepository;
        this.vehicleRepository = vehicleRepository;
    }

    public List<ServiceRecord> getAllServiceRecords() {
        return serviceRecordRepository.findAll();
    }

    public ServiceRecord getServiceRecordById(Long id) {
        return serviceRecordRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("ServiceRecord", id));
    }

    public List<ServiceRecord> getByVehicle(Long vehicleId) {
        return serviceRecordRepository.findByVehicleId(vehicleId);
    }

    public List<ServiceRecord> getByCustomer(Long customerId) {
        return serviceRecordRepository.findByCustomerId(customerId);
    }

    public List<ServiceRecord> getByStatus(ServiceStatus status) {
        return serviceRecordRepository.findByStatus(status);
    }

    @Transactional
    public ServiceRecord createServiceRecord(Long customerId, Long vehicleId, ServiceRecord record) {
        var customer = customerRepository.findById(customerId)
                .orElseThrow(() -> new ResourceNotFoundException("Customer", customerId));
        var vehicle = vehicleRepository.findById(vehicleId)
                .orElseThrow(() -> new ResourceNotFoundException("Vehicle", vehicleId));

        record.setCustomer(customer);
        record.setVehicle(vehicle);
        record.setStatus(ServiceStatus.PENDING);
        record.setTotalCost(record.getLaborCost().add(record.getPartsCost()));
        return serviceRecordRepository.save(record);
    }

    @Transactional
    public ServiceRecord updateServiceRecord(Long id, ServiceRecord updated) {
        ServiceRecord record = getServiceRecordById(id);
        if (updated.getServiceType() != null) record.setServiceType(updated.getServiceType());
        if (updated.getDescription() != null) record.setDescription(updated.getDescription());
        if (updated.getMechanicName() != null) record.setMechanicName(updated.getMechanicName());
        if (updated.getLaborCost() != null) record.setLaborCost(updated.getLaborCost());
        if (updated.getPartsCost() != null) record.setPartsCost(updated.getPartsCost());
        if (updated.getNotes() != null) record.setNotes(updated.getNotes());

        record.setTotalCost(record.getLaborCost().add(record.getPartsCost()));
        return serviceRecordRepository.save(record);
    }

    @Transactional
    public ServiceRecord updateStatus(Long id, ServiceStatus status) {
        ServiceRecord record = getServiceRecordById(id);
        record.setStatus(status);

        if (status == ServiceStatus.IN_PROGRESS && record.getStartDate() == null) {
            record.setStartDate(LocalDateTime.now());
        }
        if (status == ServiceStatus.COMPLETED) {
            record.setCompletionDate(LocalDateTime.now());
        }

        return serviceRecordRepository.save(record);
    }
}
