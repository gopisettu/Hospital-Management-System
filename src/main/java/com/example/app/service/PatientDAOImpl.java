package com.example.app.service;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.example.app.entity.Patient;
import com.example.app.util.DbConnection;

public class PatientDAOImpl implements PatientDAO {

    @Override
    public boolean addPatient(Patient patient) {

        // FIX: Exclude patientId — it is AUTO_INCREMENT
        String sql = "INSERT INTO patients (name, email, phone, age, gender, bloodGroup, status) " +
                     "VALUES (?, ?, ?, ?, ?, ?, ?)";

        // FIX: try-with-resources to auto-close Connection and PreparedStatement
        try (
            Connection con = DbConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql)
        ) {
            ps.setString(1, patient.getName());
            ps.setString(2, patient.getEmail());
            ps.setString(3, patient.getPhone());
            ps.setInt(4, patient.getAge());
            ps.setString(5, patient.getGender());
            ps.setString(6, patient.getBloodGroup());
            ps.setString(7, patient.getStatus());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    @Override
    public Patient getPatientById(int patientId) {
        try{
            String sql="SELECT * from patients where patientId=?";
            Connection con=DbConnection.getConnection();
            PreparedStatement ps=con.prepareStatement(sql);
            ps.setInt(1,patientId);
            ResultSet rs=ps.executeQuery();
            if(rs.next()){
                Patient patient=new Patient();
                patient.setPatientId(rs.getInt("patientId"));
                patient.setName(rs.getString("name"));
                patient.setEmail(rs.getString("email"));
                patient.setPhone(rs.getString("phone"));
                patient.setAge(rs.getInt("age"));
                patient.setGender(rs.getString("gender"));
                patient.setBloodGroup(rs.getString("bloodGroup"));
                patient.setStatus(rs.getString("status"));
                return patient;
            }
        }
        catch(Exception e){
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public List<Patient> getAllPatients() {
        String sql = "SELECT * FROM patients";
          List<Patient> patients = new ArrayList<>();
      try(  Connection con = DbConnection.getConnection();
        Statement stmt = con.createStatement();
        ResultSet rs = stmt.executeQuery(sql);){
      
        while(rs.next()){
            Patient patient = new Patient();
            patient.setPatientId(rs.getInt("patientId"));
            patient.setName(rs.getString("name"));
            patient.setEmail(rs.getString("email"));
            patient.setPhone(rs.getString("phone"));
            patient.setAge(rs.getInt("age"));
            patient.setGender(rs.getString("gender"));
            patient.setBloodGroup(rs.getString("bloodGroup"));
            patient.setStatus(rs.getString("status"));
                patients.add(patient);
        }
        
    }catch(Exception e){

        System.out.println("Error fetching patients: " + e.getMessage());
    }
    return patients;
    }

    @Override
    public List<Patient> getPatientsByStatus(String status) {
        String sql = "SELECT * FROM patients WHERE status = ?";
        List<Patient> patients = new ArrayList<>();
        try (
            Connection con = DbConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql)
        ) {
            ps.setString(1, status);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Patient patient = new Patient();
                patient.setPatientId(rs.getInt("patientId"));
                patient.setName(rs.getString("name"));
                patient.setEmail(rs.getString("email"));
                patient.setPhone(rs.getString("phone"));
                patient.setAge(rs.getInt("age"));
                patient.setGender(rs.getString("gender"));
                patient.setBloodGroup(rs.getString("bloodGroup"));
                patient.setStatus(rs.getString("status"));
                patients.add(patient);
            }
        } catch (Exception e) {
        }
        return patients;
    }

    @Override
    public boolean updatePatientStatus(int patientId, String status) {
        try{
            String sql="UPDATE patients SET status=? where patientId=?";
            Connection con=DbConnection.getConnection();
            PreparedStatement ps=con.prepareStatement(sql);
            ps.setString(1,status);
            ps.setInt(2,patientId);
            return ps.executeUpdate()>0;
        }
        catch(Exception e){
            e.printStackTrace();
        }
        return false;
    }
}