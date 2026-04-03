package com.project.servicecenter.controller;

import com.project.servicecenter.model.ServiceRecord;
import com.project.servicecenter.model.enums.ServiceStatus;
import com.project.servicecenter.service.ServiceRecordService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/services")
@Tag(name = "Service Records", description = "Job card / service management")
public class ServiceRecordController {

    private final ServiceRecordService serviceRecordService;

    public ServiceRecordController(ServiceRecordService serviceRecordService) {
        this.serviceRecordService = serviceRecordService;
    }

    @GetMapping
    @Operation(summary = "Get all service records")
    public ResponseEntity<List<ServiceRecord>> getAll() {
        return ResponseEntity.ok(serviceRecordService.getAllServiceRecords());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get service record by ID")
    public ResponseEntity<ServiceRecord> getById(@PathVariable Long id) {
        return ResponseEntity.ok(serviceRecordService.getServiceRecordById(id));
    }

    @GetMapping("/vehicle/{vehicleId}")
    @Operation(summary = "Get service records by vehicle")
    public ResponseEntity<List<ServiceRecord>> getByVehicle(@PathVariable Long vehicleId) {
        return ResponseEntity.ok(serviceRecordService.getByVehicle(vehicleId));
    }

    @GetMapping("/customer/{customerId}")
    @Operation(summary = "Get service records by customer")
    public ResponseEntity<List<ServiceRecord>> getByCustomer(@PathVariable Long customerId) {
        return ResponseEntity.ok(serviceRecordService.getByCustomer(customerId));
    }

    @GetMapping("/status/{status}")
    @Operation(summary = "Get service records by status")
    public ResponseEntity<List<ServiceRecord>> getByStatus(@PathVariable ServiceStatus status) {
        return ResponseEntity.ok(serviceRecordService.getByStatus(status));
    }

    @PostMapping
    @Operation(summary = "Create service record (job card)")
    public ResponseEntity<ServiceRecord> create(@RequestBody Map<String, Object> body) {
        Long customerId = Long.valueOf(body.get("customerId").toString());
        Long vehicleId = Long.valueOf(body.get("vehicleId").toString());

        ServiceRecord record = new ServiceRecord();
        record.setServiceType((String) body.get("serviceType"));
        record.setDescription((String) body.get("description"));
        record.setMechanicName((String) body.get("mechanicName"));
        record.setLaborCost(new BigDecimal(body.getOrDefault("laborCost", "0").toString()));
        record.setPartsCost(new BigDecimal(body.getOrDefault("partsCost", "0").toString()));
        record.setNotes((String) body.get("notes"));

        return ResponseEntity.ok(serviceRecordService.createServiceRecord(customerId, vehicleId, record));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update service record")
    public ResponseEntity<ServiceRecord> update(@PathVariable Long id, @RequestBody ServiceRecord record) {
        return ResponseEntity.ok(serviceRecordService.updateServiceRecord(id, record));
    }

    @PutMapping("/{id}/status")
    @Operation(summary = "Update service status")
    public ResponseEntity<ServiceRecord> updateStatus(@PathVariable Long id, @RequestBody Map<String, String> body) {
        ServiceStatus status = ServiceStatus.valueOf(body.get("status"));
        return ResponseEntity.ok(serviceRecordService.updateStatus(id, status));
    }
}
