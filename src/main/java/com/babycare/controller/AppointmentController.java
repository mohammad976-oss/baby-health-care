package com.babycare.controller;

import com.babycare.dto.ApiResponse;
import com.babycare.dto.AppointmentRequest;
import com.babycare.model.Appointment;
import com.babycare.model.User;
import com.babycare.repository.UserRepository;
import com.babycare.service.AppointmentService;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/appointments")
public class AppointmentController {

    @Autowired
    private AppointmentService appointmentService;

    @Autowired
    private UserRepository userRepository;

    private User requireLoggedInUser(HttpSession session) {
        Object userId = session.getAttribute("userId");
        if (userId == null) {
            throw new IllegalStateException("Not logged in");
        }
        Optional<User> userOpt = userRepository.findById((Long) userId);
        if (userOpt.isEmpty()) {
            throw new IllegalStateException("User not found");
        }
        return userOpt.get();
    }

    @PostMapping
    public ResponseEntity<ApiResponse> book(@Valid @RequestBody AppointmentRequest request, HttpSession session) {
        try {
            User user = requireLoggedInUser(session);
            Appointment appointment = appointmentService.book(user, request);
            return ResponseEntity.ok(new ApiResponse(true, "Appointment booked successfully", appointment));
        } catch (IllegalStateException e) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(new ApiResponse(false, e.getMessage()));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ApiResponse(false, "Could not book appointment: " + e.getMessage()));
        }
    }

    @GetMapping
    public ResponseEntity<ApiResponse> myAppointments(HttpSession session) {
        try {
            User user = requireLoggedInUser(session);
            List<Appointment> appointments = appointmentService.getAppointmentsForUser(user);
            return ResponseEntity.ok(new ApiResponse(true, "Appointments fetched", appointments));
        } catch (IllegalStateException e) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(new ApiResponse(false, e.getMessage()));
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse> cancel(@PathVariable Long id, HttpSession session) {
        try {
            User user = requireLoggedInUser(session);
            appointmentService.cancel(id, user);
            return ResponseEntity.ok(new ApiResponse(true, "Appointment cancelled"));
        } catch (IllegalStateException e) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(new ApiResponse(false, e.getMessage()));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ApiResponse(false, e.getMessage()));
        }
    }
}
