package com.project.servicecenter.service;

import com.project.servicecenter.config.JwtUtil;
import com.project.servicecenter.dto.auth.AuthResponse;
import com.project.servicecenter.dto.auth.LoginRequest;
import com.project.servicecenter.dto.auth.RegisterRequest;
import com.project.servicecenter.model.Customer;
import com.project.servicecenter.model.User;
import com.project.servicecenter.model.enums.Role;
import com.project.servicecenter.repository.CustomerRepository;
import com.project.servicecenter.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AuthService {

    private final UserRepository userRepository;
    private final CustomerRepository customerRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    public AuthService(UserRepository userRepository, CustomerRepository customerRepository,
                       PasswordEncoder passwordEncoder, JwtUtil jwtUtil) {
        this.userRepository = userRepository;
        this.customerRepository = customerRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtUtil = jwtUtil;
    }

    @Transactional
    public AuthResponse register(RegisterRequest request) {
        if (userRepository.existsByUsername(request.getUsername())) {
            throw new IllegalArgumentException("Username already exists");
        }
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new IllegalArgumentException("Email already exists");
        }

        Role role = Role.CUSTOMER;
        if (request.getRole() != null) {
            try {
                role = Role.valueOf(request.getRole().toUpperCase());
            } catch (IllegalArgumentException ignored) {}
        }

        User user = new User(
            request.getUsername(),
            passwordEncoder.encode(request.getPassword()),
            request.getFullName(),
            request.getEmail(),
            request.getPhone(),
            role
        );
        user = userRepository.save(user);

        // Auto create customer profile for CUSTOMER role
        if (role == Role.CUSTOMER) {
            String[] names = request.getFullName().split(" ", 2);
            Customer customer = new Customer(
                names[0],
                names.length > 1 ? names[1] : "",
                request.getEmail(),
                request.getPhone(),
                ""
            );
            customer.setUser(user);
            customerRepository.save(customer);
        }

        String token = jwtUtil.generateToken(user.getUsername(), user.getRole().name());
        return new AuthResponse(token, user.getUsername(), user.getFullName(), user.getRole().name(), user.getId());
    }

    public AuthResponse login(LoginRequest request) {
        User user = userRepository.findByUsername(request.getUsername())
                .orElseThrow(() -> new IllegalArgumentException("Invalid username or password"));

        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new IllegalArgumentException("Invalid username or password");
        }

        if (!user.isEnabled()) {
            throw new IllegalArgumentException("Account is disabled");
        }

        String token = jwtUtil.generateToken(user.getUsername(), user.getRole().name());
        return new AuthResponse(token, user.getUsername(), user.getFullName(), user.getRole().name(), user.getId());
    }
}
