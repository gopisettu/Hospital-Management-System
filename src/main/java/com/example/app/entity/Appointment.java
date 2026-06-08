package com.example.app.entity;

import java.sql.Date;

public class Appointment {

    private int appointmentId;
    private int patientId;
    private int doctorId;
    private Date appointmentDate;
    private String timeslot;
    private String status;
    private String reason;

    public Appointment() {
    }

    public Appointment(int appointmentId, int patientId, int doctorId,
                       Date appointmentDate, String timeslot,
                       String status, String reason) {

        this.appointmentId = appointmentId;
        this.patientId = patientId;
        this.doctorId = doctorId;
        this.appointmentDate = appointmentDate;
        this.timeslot = timeslot;
        this.status = status;
        this.reason = reason;
    }

    public int getAppointmentId() {
        return appointmentId;
    }

    public void setAppointmentId(int appointmentId) {
        this.appointmentId = appointmentId;
    }

    public int getPatientId() {
        return patientId;
    }

    public void setPatientId(int patientId) {
        this.patientId = patientId;
    }

    public int getDoctorId() {
        return doctorId;
    }

    public void setDoctorId(int doctorId) {
        this.doctorId = doctorId;
    }

    public Date getAppointmentDate() {
        return appointmentDate;
    }

    public void setAppointmentDate(Date appointmentDate) {
        this.appointmentDate = appointmentDate;
    }

    public String getTimeslot() {
        return timeslot;
    }

    public void setTimeslot(String timeslot) {
        this.timeslot = timeslot;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getReason() {
        return reason;
    }

    public void setReason(String reason) {
        this.reason = reason;
    }
     @Override
public String toString() {
    return "Appointment{" +
            "appointmentId=" + appointmentId +
            ", patientId=" + patientId +
            ", doctorId=" + doctorId +
            ", appointmentDate=" + appointmentDate +
            ", timeslot='" + timeslot + '\'' +
            ", status='" + status + '\'' +
            ", reason='" + reason + '\'' +
            '}';
}
}