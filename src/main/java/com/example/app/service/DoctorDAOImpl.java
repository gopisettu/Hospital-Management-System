package com.example.app.service;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.example.app.entity.Doctor;
import com.example.app.util.DbConnection;

public class DoctorDAOImpl implements DoctorDAO {

    @Override
    public boolean addDoctor(Doctor doctor) {

        // FIX: Exclude doctorId — it is AUTO_INCREMENT
        String sql = "INSERT INTO doctors (name, email, phone, specialization, experience, status) " +
                     "VALUES (?, ?, ?, ?, ?, ?)";

        // FIX: try-with-resources to auto-close Connection and PreparedStatement
        try (
            Connection con = DbConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql)
        ) {
            ps.setString(1, doctor.getName());
            ps.setString(2, doctor.getEmail());
            ps.setString(3, doctor.getPhone());
            ps.setString(4, doctor.getSpecialization());
            ps.setString(5, doctor.getExperience());
            ps.setString(6, doctor.getStatus());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    @Override
    public Doctor getDoctorById(int doctorId) {

        try {
            String sql="SELECT * FROM doctors where doctorId=?";
            Connection con = DbConnection.getConnection();
            PreparedStatement ps=con.prepareStatement(sql);
            ps.setInt(1,doctorId);
            ResultSet rs=ps.executeQuery();
            if(rs.next()){
                Doctor doctor=new Doctor();
                doctor.setDoctorId(rs.getInt("doctorId"));
                doctor.setName(rs.getString("name"));
                doctor.setEmail(rs.getString("email"));
                doctor.setPhone(rs.getString("phone"));
                doctor.setSpecialization(rs.getString("specialization"));
                doctor.setExperience(rs.getString("experience"));
                doctor.setStatus(rs.getString("status"));
                return doctor;
            }
            
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }
@Override
public List<Doctor> getAllDoctors() {

    String sql = "SELECT * FROM doctors";
    List<Doctor> doctors = new ArrayList<>();

    try (
        Connection con = DbConnection.getConnection();
        Statement stmt = con.createStatement();
        ResultSet rs = stmt.executeQuery(sql)
    ) {

        while (rs.next()) {
            Doctor doctor = new Doctor();
            doctor.setDoctorId(rs.getInt("doctorId"));
            doctor.setName(rs.getString("name"));
            doctor.setEmail(rs.getString("email"));
            doctor.setPhone(rs.getString("phone"));
            doctor.setSpecialization(rs.getString("specialization"));
            doctor.setExperience(rs.getString("experience"));
            doctor.setStatus(rs.getString("status"));

            doctors.add(doctor);
        }

    } catch (Exception e) {
        e.printStackTrace();
    }

    return doctors;
}

    @Override
    public List<Doctor> getDoctorsBySpecialization(String specialization) {
        String sql = "SELECT * FROM doctors WHERE specialization=?";
        List<Doctor> doctors = new ArrayList<>();
        try (
            Connection con = DbConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql)
        ) {
            ps.setString(1, specialization);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Doctor doctor = new Doctor();
                doctor.setDoctorId(rs.getInt("doctorId"));
                doctor.setName(rs.getString("name"));
                doctor.setEmail(rs.getString("email"));
                doctor.setPhone(rs.getString("phone"));
                doctor.setSpecialization(rs.getString("specialization"));
                doctor.setExperience(rs.getString("experience"));
                doctor.setStatus(rs.getString("status"));
                doctors.add(doctor);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return doctors;
    }

    @Override
    public boolean updateDoctorStatus(int doctorId, String status) {
        return false;
    }
}