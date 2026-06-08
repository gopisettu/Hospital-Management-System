package com.example.app.service;

import java.util.List;

import com.example.app.entity.Patient;

public interface PatientDAO {

    boolean addPatient(Patient patient);

    Patient getPatientById(int patientId);

    List<Patient> getAllPatients();

    List<Patient> getPatientsByStatus(String status);

    boolean updatePatientStatus(int patientId, String status);
}