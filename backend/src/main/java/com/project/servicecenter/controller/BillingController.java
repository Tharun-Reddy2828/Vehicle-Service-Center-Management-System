package com.project.servicecenter.controller;

import com.project.servicecenter.model.Invoice;
import com.project.servicecenter.model.Payment;
import com.project.servicecenter.service.BillingService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/billing")
@Tag(name = "Billing", description = "Invoice and payment management")
public class BillingController {

    private final BillingService billingService;

    public BillingController(BillingService billingService) {
        this.billingService = billingService;
    }

    @GetMapping("/invoices")
    @Operation(summary = "Get all invoices")
    public ResponseEntity<List<Invoice>> getAllInvoices() {
        return ResponseEntity.ok(billingService.getAllInvoices());
    }

    @GetMapping("/invoices/{id}")
    @Operation(summary = "Get invoice by ID")
    public ResponseEntity<Invoice> getInvoiceById(@PathVariable Long id) {
        return ResponseEntity.ok(billingService.getInvoiceById(id));
    }

    @GetMapping("/invoices/customer/{customerId}")
    @Operation(summary = "Get invoices by customer")
    public ResponseEntity<List<Invoice>> getByCustomer(@PathVariable Long customerId) {
        return ResponseEntity.ok(billingService.getInvoicesByCustomer(customerId));
    }

    @PostMapping("/invoices/generate/{serviceRecordId}")
    @Operation(summary = "Generate invoice from service record")
    public ResponseEntity<Invoice> generateInvoice(@PathVariable Long serviceRecordId) {
        return ResponseEntity.ok(billingService.generateInvoice(serviceRecordId));
    }

    @PostMapping("/invoices/{invoiceId}/payments")
    @Operation(summary = "Add payment to invoice")
    public ResponseEntity<Payment> addPayment(@PathVariable Long invoiceId, @RequestBody Payment payment) {
        return ResponseEntity.ok(billingService.addPayment(invoiceId, payment));
    }

    @GetMapping("/invoices/{invoiceId}/payments")
    @Operation(summary = "Get payments for invoice")
    public ResponseEntity<List<Payment>> getPayments(@PathVariable Long invoiceId) {
        return ResponseEntity.ok(billingService.getPaymentsByInvoice(invoiceId));
    }
}
