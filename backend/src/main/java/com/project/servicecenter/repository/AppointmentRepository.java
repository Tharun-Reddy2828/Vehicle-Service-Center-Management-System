package com.project.servicecenter.repository;

import com.project.servicecenter.model.Appointment;
import com.project.servicecenter.model.enums.AppointmentStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import java.time.LocalDate;
import java.util.List;

public interface AppointmentRepository extends JpaRepository<Appointment, Long> {
    List<Appointment> findByCustomerId(Long customerId);
    List<Appointment> findByAppointmentDate(LocalDate date);
    List<Appointment> findByStatus(AppointmentStatus status);
    List<Appointment> findByAppointmentDateAndStatus(LocalDate date, AppointmentStatus status);
    long countByAppointmentDateAndAppointmentTimeBetween(LocalDate date, java.time.LocalTime start, java.time.LocalTime end);
}
