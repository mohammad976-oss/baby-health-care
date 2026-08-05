package com.babycare.repository;

import com.babycare.model.Appointment;
import com.babycare.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AppointmentRepository extends JpaRepository<Appointment, Long> {
    List<Appointment> findByUserOrderByAppointmentDateAscAppointmentTimeAsc(User user);
    List<Appointment> findAllByOrderByAppointmentDateAscAppointmentTimeAsc();
}
