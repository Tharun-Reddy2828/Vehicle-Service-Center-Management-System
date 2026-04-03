package com.project.servicecenter.controller;

import com.project.servicecenter.model.Customer;
import com.project.servicecenter.model.Vehicle;
import com.project.servicecenter.service.CustomerService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/customers")
@Tag(name = "Customers", description = "Customer and vehicle management")
public class CustomerController {

    private final CustomerService customerService;

    public CustomerController(CustomerService customerService) {
        this.customerService = customerService;
    }

    @GetMapping
    @Operation(summary = "Get all customers")
    public ResponseEntity<List<Customer>> getAll() {
        return ResponseEntity.ok(customerService.getAllCustomers());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get customer by ID")
    public ResponseEntity<Customer> getById(@PathVariable Long id) {
        return ResponseEntity.ok(customerService.getCustomerById(id));
    }

    @GetMapping("/search")
    @Operation(summary = "Search customers by name")
    public ResponseEntity<List<Customer>> search(@RequestParam String q) {
        return ResponseEntity.ok(customerService.searchCustomers(q));
    }

    @PostMapping
    @Operation(summary = "Create a new customer")
    public ResponseEntity<Customer> create(@RequestBody Customer customer) {
        return ResponseEntity.ok(customerService.createCustomer(customer));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update customer")
    public ResponseEntity<Customer> update(@PathVariable Long id, @RequestBody Customer customer) {
        return ResponseEntity.ok(customerService.updateCustomer(id, customer));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete customer")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        customerService.deleteCustomer(id);
        return ResponseEntity.noContent().build();
    }

    // Vehicle endpoints
    @GetMapping("/{customerId}/vehicles")
    @Operation(summary = "Get vehicles for a customer")
    public ResponseEntity<List<Vehicle>> getVehicles(@PathVariable Long customerId) {
        return ResponseEntity.ok(customerService.getVehiclesByCustomer(customerId));
    }

    @PostMapping("/{customerId}/vehicles")
    @Operation(summary = "Add vehicle to customer")
    public ResponseEntity<Vehicle> addVehicle(@PathVariable Long customerId, @RequestBody Vehicle vehicle) {
        return ResponseEntity.ok(customerService.addVehicle(customerId, vehicle));
    }

    @PutMapping("/vehicles/{vehicleId}")
    @Operation(summary = "Update vehicle")
    public ResponseEntity<Vehicle> updateVehicle(@PathVariable Long vehicleId, @RequestBody Vehicle vehicle) {
        return ResponseEntity.ok(customerService.updateVehicle(vehicleId, vehicle));
    }

    @DeleteMapping("/vehicles/{vehicleId}")
    @Operation(summary = "Delete vehicle")
    public ResponseEntity<Void> deleteVehicle(@PathVariable Long vehicleId) {
        customerService.deleteVehicle(vehicleId);
        return ResponseEntity.noContent().build();
    }
}
