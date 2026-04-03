package com.project.servicecenter.repository;

import com.project.servicecenter.model.Customer;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface CustomerRepository extends JpaRepository<Customer, Long> {
    List<Customer> findByFirstNameContainingIgnoreCaseOrLastNameContainingIgnoreCase(String firstName, String lastName);
    Optional<Customer> findByEmail(String email);
    Optional<Customer> findByUserId(Long userId);
}
