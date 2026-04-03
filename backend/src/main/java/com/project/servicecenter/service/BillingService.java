package com.project.servicecenter.service;

import com.project.servicecenter.exception.ResourceNotFoundException;
import com.project.servicecenter.model.Invoice;
import com.project.servicecenter.model.Payment;
import com.project.servicecenter.model.ServiceRecord;
import com.project.servicecenter.model.enums.PaymentStatus;
import com.project.servicecenter.repository.CustomerRepository;
import com.project.servicecenter.repository.InvoiceRepository;
import com.project.servicecenter.repository.PaymentRepository;
import com.project.servicecenter.repository.ServiceRecordRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class BillingService {

    private final InvoiceRepository invoiceRepository;
    private final PaymentRepository paymentRepository;
    private final ServiceRecordRepository serviceRecordRepository;
    private final CustomerRepository customerRepository;
    private final AtomicLong invoiceCounter = new AtomicLong(1000);

    public BillingService(InvoiceRepository invoiceRepository, PaymentRepository paymentRepository,
                          ServiceRecordRepository serviceRecordRepository, CustomerRepository customerRepository) {
        this.invoiceRepository = invoiceRepository;
        this.paymentRepository = paymentRepository;
        this.serviceRecordRepository = serviceRecordRepository;
        this.customerRepository = customerRepository;
    }

    public List<Invoice> getAllInvoices() {
        return invoiceRepository.findAll();
    }

    public Invoice getInvoiceById(Long id) {
        return invoiceRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Invoice", id));
    }

    public List<Invoice> getInvoicesByCustomer(Long customerId) {
        return invoiceRepository.findByCustomerId(customerId);
    }

    @Transactional
    public Invoice generateInvoice(Long serviceRecordId) {
        ServiceRecord record = serviceRecordRepository.findById(serviceRecordId)
                .orElseThrow(() -> new ResourceNotFoundException("ServiceRecord", serviceRecordId));

        Invoice invoice = new Invoice();
        invoice.setInvoiceNumber("INV-" + LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd"))
                + "-" + invoiceCounter.incrementAndGet());
        invoice.setCustomer(record.getCustomer());
        invoice.setServiceRecord(record);
        invoice.setLaborCharges(record.getLaborCost());
        invoice.setPartsCharges(record.getPartsCost());

        BigDecimal subtotal = record.getLaborCost().add(record.getPartsCost());
        BigDecimal tax = subtotal.multiply(new BigDecimal("0.18")); // 18% tax
        invoice.setTax(tax);
        invoice.setTotalAmount(subtotal.add(tax));
        invoice.setDueDate(LocalDateTime.now().plusDays(30));
        invoice.setPaymentStatus(PaymentStatus.PENDING);

        return invoiceRepository.save(invoice);
    }

    @Transactional
    public Payment addPayment(Long invoiceId, Payment payment) {
        Invoice invoice = getInvoiceById(invoiceId);
        payment.setInvoice(invoice);
        Payment saved = paymentRepository.save(payment);

        // Calculate paid amount
        BigDecimal totalPaid = paymentRepository.findByInvoiceId(invoiceId).stream()
                .map(Payment::getAmount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        if (totalPaid.compareTo(invoice.getTotalAmount()) >= 0) {
            invoice.setPaymentStatus(PaymentStatus.PAID);
        } else if (totalPaid.compareTo(BigDecimal.ZERO) > 0) {
            invoice.setPaymentStatus(PaymentStatus.PARTIAL);
        }
        invoiceRepository.save(invoice);

        return saved;
    }

    public List<Payment> getPaymentsByInvoice(Long invoiceId) {
        return paymentRepository.findByInvoiceId(invoiceId);
    }
}
