package com.babycare.service;

import com.babycare.dto.AppointmentRequest;
import com.babycare.model.Appointment;
import com.babycare.model.User;
import com.babycare.repository.AppointmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AppointmentService {

    @Autowired
    private AppointmentRepository appointmentRepository;

    public Appointment book(User user, AppointmentRequest request) {
        Appointment appointment = new Appointment();
        appointment.setUser(user);
        appointment.setBabyName(request.getBabyName());
        appointment.setBabyAgeMonths(request.getBabyAgeMonths());
        appointment.setDoctorName(request.getDoctorName());
        appointment.setServiceType(request.getServiceType());
        appointment.setAppointmentDate(request.getAppointmentDate());
        appointment.setAppointmentTime(request.getAppointmentTime());
        appointment.setNotes(request.getNotes());
        appointment.setStatus("PENDING");
        return appointmentRepository.save(appointment);
    }

    public List<Appointment> getAppointmentsForUser(User user) {
        return appointmentRepository.findByUserOrderByAppointmentDateAscAppointmentTimeAsc(user);
    }

    public void cancel(Long appointmentId, User user) {
        Appointment appointment = appointmentRepository.findById(appointmentId)
                .orElseThrow(() -> new IllegalArgumentException("Appointment not found"));
        if (!appointment.getUser().getId().equals(user.getId())) {
            throw new IllegalArgumentException("You are not allowed to cancel this appointment");
        }
        appointment.setStatus("CANCELLED");
        appointmentRepository.save(appointment);
    }
}
