package com.project.servicecenter.service;

import com.project.servicecenter.model.Feedback;
import com.project.servicecenter.repository.CustomerRepository;
import com.project.servicecenter.repository.FeedbackRepository;
import com.project.servicecenter.repository.ServiceRecordRepository;
import com.project.servicecenter.exception.ResourceNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class FeedbackService {

    private final FeedbackRepository feedbackRepository;
    private final CustomerRepository customerRepository;
    private final ServiceRecordRepository serviceRecordRepository;

    public FeedbackService(FeedbackRepository feedbackRepository, CustomerRepository customerRepository,
                           ServiceRecordRepository serviceRecordRepository) {
        this.feedbackRepository = feedbackRepository;
        this.customerRepository = customerRepository;
        this.serviceRecordRepository = serviceRecordRepository;
    }

    public List<Feedback> getAllFeedback() {
        return feedbackRepository.findAll();
    }

    public List<Feedback> getFeedbackByCustomer(Long customerId) {
        return feedbackRepository.findByCustomerId(customerId);
    }

    public Double getAverageRating() {
        return feedbackRepository.findAverageRating();
    }

    @Transactional
    public Feedback createFeedback(Long customerId, Long serviceRecordId, Feedback feedback) {
        var customer = customerRepository.findById(customerId)
                .orElseThrow(() -> new ResourceNotFoundException("Customer", customerId));
        feedback.setCustomer(customer);

        if (serviceRecordId != null) {
            var record = serviceRecordRepository.findById(serviceRecordId)
                    .orElseThrow(() -> new ResourceNotFoundException("ServiceRecord", serviceRecordId));
            feedback.setServiceRecord(record);
        }

        return feedbackRepository.save(feedback);
    }
}
