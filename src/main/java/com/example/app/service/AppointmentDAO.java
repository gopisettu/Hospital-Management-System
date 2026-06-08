package com.example.app.service;

import java.util.List;

import com.example.app.entity.Appointment;

public interface AppointmentDAO {

    boolean addAppointment(Appointment appointment);

    List<Appointment> getAppointmentsByPatient(int patientId);

    List<Appointment> getAppointmentsByDoctor(int doctorId);

    List<Appointment> getAppointmentsByStatus(String status);

    boolean updateAppointmentStatus(int appointmentId, String status);
}