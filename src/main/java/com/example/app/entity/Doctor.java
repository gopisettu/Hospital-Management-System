package com.example.app.entity;

public class Doctor {

    private int doctorId;
    private String name;
    private String email;
    private String phone;
    private String specialization;
    private String experience;
    private String status;

    public Doctor() {
    }

    public Doctor(int doctorId, String name, String email,
                  String phone, String specialization,
                  String experience, String status) {

        this.doctorId = doctorId;
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.specialization = specialization;
        this.experience = experience;
        this.status = status;
    }

    public int getDoctorId() {
        return doctorId;
    }

    public void setDoctorId(int doctorId) {
        this.doctorId = doctorId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getSpecialization() {
        return specialization;
    }

    public void setSpecialization(String specialization) {
        this.specialization = specialization;
    }

    public String getExperience() {
        return experience;
    }

    public void setExperience(String experience) {
        this.experience = experience;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
    @Override
public String toString() {
    return "Doctor{" +
            "doctorId=" + doctorId +
            ", name='" + name + '\'' +
            ", email='" + email + '\'' +
            ", phone='" + phone + '\'' +
            ", specialization='" + specialization + '\'' +
            ", experience='" + experience + '\'' +
            ", status='" + status + '\'' +
            '}';
}
}