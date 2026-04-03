package com.project.servicecenter.service;

import com.project.servicecenter.exception.ResourceNotFoundException;
import com.project.servicecenter.model.Appointment;
import com.project.servicecenter.model.enums.AppointmentStatus;
import com.project.servicecenter.repository.AppointmentRepository;
import com.project.servicecenter.repository.CustomerRepository;
import com.project.servicecenter.repository.VehicleRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
public class AppointmentService {

    private final AppointmentRepository appointmentRepository;
    private final CustomerRepository customerRepository;
    private final VehicleRepository vehicleRepository;

    public AppointmentService(AppointmentRepository appointmentRepository,
                              CustomerRepository customerRepository,
                              VehicleRepository vehicleRepository) {
        this.appointmentRepository = appointmentRepository;
        this.customerRepository = customerRepository;
        this.vehicleRepository = vehicleRepository;
    }

    public List<Appointment> getAllAppointments() {
        return appointmentRepository.findAll();
    }

    public Appointment getAppointmentById(Long id) {
        return appointmentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Appointment", id));
    }

    public List<Appointment> getAppointmentsByCustomer(Long customerId) {
        return appointmentRepository.findByCustomerId(customerId);
    }

    public List<Appointment> getAppointmentsByDate(LocalDate date) {
        return appointmentRepository.findByAppointmentDate(date);
    }

    public List<Appointment> getAppointmentsByStatus(AppointmentStatus status) {
        return appointmentRepository.findByStatus(status);
    }

    @Transactional
    public Appointment createAppointment(Long customerId, Long vehicleId, Appointment appointment) {
        var customer = customerRepository.findById(customerId)
                .orElseThrow(() -> new ResourceNotFoundException("Customer", customerId));
        var vehicle = vehicleRepository.findById(vehicleId)
                .orElseThrow(() -> new ResourceNotFoundException("Vehicle", vehicleId));

        appointment.setCustomer(customer);
        appointment.setVehicle(vehicle);
        appointment.setStatus(AppointmentStatus.SCHEDULED);
        return appointmentRepository.save(appointment);
    }

    @Transactional
    public Appointment updateAppointment(Long id, Appointment updated) {
        Appointment appointment = getAppointmentById(id);
        if (updated.getAppointmentDate() != null) appointment.setAppointmentDate(updated.getAppointmentDate());
        if (updated.getAppointmentTime() != null) appointment.setAppointmentTime(updated.getAppointmentTime());
        if (updated.getServiceType() != null) appointment.setServiceType(updated.getServiceType());
        if (updated.getDescription() != null) appointment.setDescription(updated.getDescription());
        if (updated.getStatus() != null) appointment.setStatus(updated.getStatus());
        return appointmentRepository.save(appointment);
    }

    @Transactional
    public Appointment updateStatus(Long id, AppointmentStatus status) {
        Appointment appointment = getAppointmentById(id);
        appointment.setStatus(status);
        return appointmentRepository.save(appointment);
    }

    @Transactional
    public void deleteAppointment(Long id) {
        appointmentRepository.deleteById(id);
    }
}
