package com.example.app.service;

import java.util.List;

import com.example.app.entity.Doctor;

public interface DoctorDAO {

    boolean addDoctor(Doctor doctor);

    Doctor getDoctorById(int doctorId);

    List<Doctor> getAllDoctors();

    List<Doctor> getDoctorsBySpecialization(String specialization);

    boolean updateDoctorStatus(int doctorId, String status);
}