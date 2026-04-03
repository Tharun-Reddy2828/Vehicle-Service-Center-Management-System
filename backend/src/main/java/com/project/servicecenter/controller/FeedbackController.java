package com.project.servicecenter.controller;

import com.project.servicecenter.model.Feedback;
import com.project.servicecenter.service.FeedbackService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/feedback")
@Tag(name = "Feedback", description = "Customer feedback and ratings")
public class FeedbackController {

    private final FeedbackService feedbackService;

    public FeedbackController(FeedbackService feedbackService) {
        this.feedbackService = feedbackService;
    }

    @GetMapping
    @Operation(summary = "Get all feedback")
    public ResponseEntity<List<Feedback>> getAll() {
        return ResponseEntity.ok(feedbackService.getAllFeedback());
    }

    @GetMapping("/customer/{customerId}")
    @Operation(summary = "Get feedback by customer")
    public ResponseEntity<List<Feedback>> getByCustomer(@PathVariable Long customerId) {
        return ResponseEntity.ok(feedbackService.getFeedbackByCustomer(customerId));
    }

    @GetMapping("/average-rating")
    @Operation(summary = "Get average rating")
    public ResponseEntity<Map<String, Object>> getAverageRating() {
        Double avg = feedbackService.getAverageRating();
        return ResponseEntity.ok(Map.of("averageRating", avg != null ? avg : 0));
    }

    @PostMapping
    @Operation(summary = "Submit feedback")
    public ResponseEntity<Feedback> create(@RequestBody Map<String, Object> body) {
        Long customerId = Long.valueOf(body.get("customerId").toString());
        Long serviceRecordId = body.get("serviceRecordId") != null ?
                Long.valueOf(body.get("serviceRecordId").toString()) : null;

        Feedback feedback = new Feedback();
        feedback.setRating(Integer.parseInt(body.get("rating").toString()));
        feedback.setComment((String) body.get("comment"));

        return ResponseEntity.ok(feedbackService.createFeedback(customerId, serviceRecordId, feedback));
    }
}
