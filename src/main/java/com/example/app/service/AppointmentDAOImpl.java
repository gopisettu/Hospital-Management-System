package com.example.app.service;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.example.app.entity.Appointment;
import com.example.app.util.DbConnection;

public class AppointmentDAOImpl implements AppointmentDAO {

    @Override
    public boolean addAppointment(Appointment appointment) {

        String sql = "INSERT INTO appointments (patientId, doctorId, appointmentDate, timeslot, status, reason) " +
                     "VALUES (?, ?, ?, ?, ?, ?)";

        // FIX: try-with-resources to auto-close Connection and PreparedStatement
        try (
            Connection con = DbConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql)
        ) {
            ps.setInt(1, appointment.getPatientId());
            ps.setInt(2, appointment.getDoctorId());
            ps.setDate(3, appointment.getAppointmentDate());
            ps.setString(4, appointment.getTimeslot());
            ps.setString(5, appointment.getStatus());
            ps.setString(6, appointment.getReason());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    @Override
    public List<Appointment> getAppointmentsByPatient(int patientId) {
         List<Appointment> appointments=new ArrayList<>();
        try{
            Connection con=DbConnection.getConnection();
            String sql="SELECT * from appointments where patientId=?";
            PreparedStatement ps=con.prepareStatement(sql);
            ps.setInt(1,patientId);
            ResultSet rs=ps.executeQuery();
           
            while(rs.next()){
                Appointment appointment=new Appointment();
                appointment.setAppointmentId(rs.getInt("appointmentId"));
                appointment.setPatientId(rs.getInt("patientId"));
                appointment.setDoctorId(rs.getInt("doctorId"));
                appointment.setAppointmentDate(rs.getDate("appointmentDate"));
                appointment.setTimeslot(rs.getString("timeslot"));
                appointment.setStatus(rs.getString("status"));
                appointment.setReason(rs.getString("reason"));
                appointments.add(appointment);
            }
        }
      
        catch(Exception e){
                e.printStackTrace();
            }
        return appointments;
    }

    @Override
    public List<Appointment> getAppointmentsByDoctor(int doctorId) {
            List<Appointment> appointments=new ArrayList<>();
        try{

            Connection con=DbConnection.getConnection();
            String sql="SELECT * from appointments where doctorId=?";
            PreparedStatement ps=con.prepareStatement(sql);
            ps.setInt(1,doctorId);
            ResultSet rs=ps.executeQuery();
           
            while(rs.next()){
                Appointment appointment=new Appointment();
                appointment.setAppointmentId(rs.getInt("appointmentId"));
                appointment.setPatientId(rs.getInt("patientId"));
                appointment.setDoctorId(rs.getInt("doctorId"));
                appointment.setAppointmentDate(rs.getDate("appointmentDate"));
                appointment.setTimeslot(rs.getString("timeslot"));
                appointment.setStatus(rs.getString("status"));
                appointment.setReason(rs.getString("reason"));
                appointments.add(appointment);
            }
        }
      
        catch(Exception e){
                e.printStackTrace();
            }
        
        return appointments;
    }

    @Override
    public List<Appointment> getAppointmentsByStatus(String status) {
    List<Appointment>appointments=new ArrayList<>();
    try{
        Connection con=DbConnection.getConnection();
        String sql="SELECT * from appointments where status=?";
        PreparedStatement ps=con.prepareStatement(sql);
        ps.setString(1,status);
        ResultSet rs=ps.executeQuery();
       
        while(rs.next()){
            Appointment appointment=new Appointment();
            appointment.setAppointmentId(rs.getInt("appointmentId"));
            appointment.setPatientId(rs.getInt("patientId"));
            appointment.setDoctorId(rs.getInt("doctorId"));
            appointment.setAppointmentDate(rs.getDate("appointmentDate"));
            appointment.setTimeslot(rs.getString("timeslot"));
            appointment.setStatus(rs.getString("status"));
            appointment.setReason(rs.getString("reason"));
            appointments.add(appointment);
        }
    }
  
    catch(Exception e){
            e.printStackTrace();

    }
    return appointments;
    }

    @Override
    public boolean updateAppointmentStatus(int appointmentId, String status) {
    try{
        Connection con=DbConnection.getConnection();
        String sql="UPDATE appointments set status=? where appointmentId=?";
        PreparedStatement ps=con.prepareStatement(sql);
        ps.setString(1,status);
        ps.setInt(2,appointmentId);
        return ps.executeUpdate()>0;
    }
    catch(Exception e){
            e.printStackTrace();
    }
    return false;
}
}