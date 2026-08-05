package com.babycare.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;
import java.time.LocalTime;

public class AppointmentRequest {

    @NotBlank(message = "Baby name is required")
    private String babyName;

    @NotNull(message = "Baby age is required")
    private Integer babyAgeMonths;

    @NotBlank(message = "Doctor name is required")
    private String doctorName;

    @NotBlank(message = "Service type is required")
    private String serviceType;

    @NotNull(message = "Appointment date is required")
    private LocalDate appointmentDate;

    @NotNull(message = "Appointment time is required")
    private LocalTime appointmentTime;

    private String notes;

    public String getBabyName() { return babyName; }
    public void setBabyName(String babyName) { this.babyName = babyName; }

    public Integer getBabyAgeMonths() { return babyAgeMonths; }
    public void setBabyAgeMonths(Integer babyAgeMonths) { this.babyAgeMonths = babyAgeMonths; }

    public String getDoctorName() { return doctorName; }
    public void setDoctorName(String doctorName) { this.doctorName = doctorName; }

    public String getServiceType() { return serviceType; }
    public void setServiceType(String serviceType) { this.serviceType = serviceType; }

    public LocalDate getAppointmentDate() { return appointmentDate; }
    public void setAppointmentDate(LocalDate appointmentDate) { this.appointmentDate = appointmentDate; }

    public LocalTime getAppointmentTime() { return appointmentTime; }
    public void setAppointmentTime(LocalTime appointmentTime) { this.appointmentTime = appointmentTime; }

    public String getNotes() { return notes; }
    public void setNotes(String notes) { this.notes = notes; }
}
