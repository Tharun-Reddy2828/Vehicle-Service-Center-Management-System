package com.project.servicecenter.repository;

import com.project.servicecenter.model.Feedback;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import java.util.List;

public interface FeedbackRepository extends JpaRepository<Feedback, Long> {
    List<Feedback> findByCustomerId(Long customerId);
    List<Feedback> findByServiceRecordId(Long serviceRecordId);

    @Query("SELECT AVG(f.rating) FROM Feedback f")
    Double findAverageRating();
}
