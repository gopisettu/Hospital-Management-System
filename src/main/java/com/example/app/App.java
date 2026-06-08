package com.example.app;

import java.util.Scanner;

import com.example.app.entity.Appointment;
import com.example.app.entity.Doctor;
import com.example.app.entity.Patient;
import com.example.app.service.AppointmentDAOImpl;
import com.example.app.service.DoctorDAOImpl;
import com.example.app.service.PatientDAOImpl;
import com.example.app.util.DbConnection;

public class App {
    public static void main(String[] args) {
    
        // FIX: Initialize database tables on startup
        DbConnection.initializeDatabase();

        // FIX: Declare and initialize all DAO objects
        DoctorDAOImpl doctorDAO = new DoctorDAOImpl();
        PatientDAOImpl patientDAO = new PatientDAOImpl();
        AppointmentDAOImpl appointmentDAO = new AppointmentDAOImpl();

        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\nWelcome to Hospital Management System");
            System.out.println("1. Add Doctor");
            System.out.println("2. View All Doctors");
            System.out.println("3. Add Patient");
            System.out.println("4. View All Patients");
            System.out.println("5. Get Doctor By ID");
            System.out.println("6. Get Patient By ID");
            System.out.println("7. Book Appointment");
            System.out.println("8. View Appointments By Patient");
            System.out.println("9. View Appointments By Doctor");
            System.out.println("10. Update Appointment Status");
            System.out.println("11. View Appointments By Status");
            System.out.println("12. Update Patient Status");
            System.out.println("13. Update Doctor Status");
            System.out.println("14. Get Doctors By Specialization");
            System.out.println("15. View Admitted Patients");
            System.out.println("16. View Discharged Patients");
            System.out.println("17. View Scheduled Appointments");
            System.out.println("18. Exit");
            System.out.print("Enter your choice: ");

            int choice;
            try {
                choice = Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number between 1 and 18.");
                continue;
            }

            switch (choice) {

                case 1:
                    // FIX: Removed Doctor ID input — AUTO_INCREMENT handles it
                    System.out.print("Name: ");
                    String name = sc.nextLine();

                    System.out.print("Email: ");
                    String email = sc.nextLine();

                    System.out.print("Phone: ");
                    String phone = sc.nextLine();

                    System.out.print("Specialization: ");
                    String specialization = sc.nextLine();

                    System.out.print("Experience: ");
                    String experience = sc.nextLine();

                    System.out.print("Status (Active/Inactive): ");
                    String status = sc.nextLine();

                    Doctor doctor = new Doctor(0, name, email, phone, specialization, experience, status);

                    System.out.println(
                            doctorDAO.addDoctor(doctor)
                                    ? "Doctor Added Successfully"
                                    : "Doctor Add Failed");
                    break;

                case 2:
                    System.out.println("\n--- All Doctors ---");
                    doctorDAO.getAllDoctors().forEach(System.out::println);
                    break;

                case 3:
                    // FIX: Removed Patient ID input — AUTO_INCREMENT handles it
                    System.out.print("Name: ");
                    String pname = sc.nextLine();

                    System.out.print("Email: ");
                    String pemail = sc.nextLine();

                    System.out.print("Phone: ");
                    String pphone = sc.nextLine();

                    System.out.print("Age: ");
                    int age = Integer.parseInt(sc.nextLine());

                    System.out.print("Gender: ");
                    String gender = sc.nextLine();

                    System.out.print("Blood Group: ");
                    String bloodGroup = sc.nextLine();

                    System.out.print("Status (Admitted/Discharged): ");
                    String patientStatus = sc.nextLine();

                    Patient patient = new Patient(0, pname, pemail, pphone, age, gender, bloodGroup, patientStatus);

                    System.out.println(
                            patientDAO.addPatient(patient)
                                    ? "Patient Added Successfully"
                                    : "Patient Add Failed");
                    break;

                case 4:
                    System.out.println("\n--- All Patients ---");
                    patientDAO.getAllPatients().forEach(System.out::println);
                    
                    break;

                case 5:
                    System.out.print("Doctor ID: ");
                    int doctorId = Integer.parseInt(sc.nextLine());
                    System.out.println(doctorDAO.getDoctorById(doctorId));
                    break;

                case 6:
                    System.out.print("Patient ID: ");
                    int patientId = Integer.parseInt(sc.nextLine());
                    System.out.println(patientDAO.getPatientById(patientId));
                    break;

                case 7:
                    System.out.print("Patient ID: ");
                    int apPid = Integer.parseInt(sc.nextLine());

                    System.out.print("Doctor ID: ");
                    int apDid = Integer.parseInt(sc.nextLine());

                    System.out.print("Date (yyyy-mm-dd): ");
                    java.sql.Date date = java.sql.Date.valueOf(sc.nextLine());

                    System.out.print("Timeslot: ");
                    String slot = sc.nextLine();

                    System.out.print("Reason: ");
                    String reason = sc.nextLine();

                    Appointment appointment = new Appointment();
                    appointment.setPatientId(apPid);
                    appointment.setDoctorId(apDid);
                    appointment.setAppointmentDate(date);
                    appointment.setTimeslot(slot);
                    appointment.setStatus("Scheduled");
                    appointment.setReason(reason);

                    System.out.println(
                            appointmentDAO.addAppointment(appointment)
                                    ? "Appointment Booked Successfully"
                                    : "Booking Failed");
                    break;

                case 8:
                    System.out.print("Patient ID: ");
                    int pId = Integer.parseInt(sc.nextLine());
                    System.out.println("\n--- Appointments for Patient " + pId + " ---");
                    appointmentDAO.getAppointmentsByPatient(pId).forEach(System.out::println);
                    break;

                case 9:
                    System.out.print("Doctor ID: ");
                    int dId = Integer.parseInt(sc.nextLine());
                    System.out.println("\n--- Appointments for Doctor " + dId + " ---");
                    appointmentDAO.getAppointmentsByDoctor(dId).forEach(System.out::println);
                    break;

                case 10:
                    System.out.print("Appointment ID: ");
                    int aid = Integer.parseInt(sc.nextLine());

                    System.out.print("New Status (Scheduled/Completed/Cancelled): ");
                    String newStatus = sc.nextLine();

                    System.out.println(
                            appointmentDAO.updateAppointmentStatus(aid, newStatus)
                                    ? "Appointment Status Updated"
                                    : "Update Failed");
                    break;

                case 11:
                    System.out.print("Status: ");
                    String appStatus = sc.nextLine();
                    System.out.println("\n--- Appointments with status: " + appStatus + " ---");
                    appointmentDAO.getAppointmentsByStatus(appStatus).forEach(System.out::println);
                    break;

                case 12:
                    System.out.print("Patient ID: ");
                    int updatePid = Integer.parseInt(sc.nextLine());

                    System.out.print("New Status (Admitted/Discharged): ");
                    String pStatus = sc.nextLine();

                    System.out.println(
                            patientDAO.updatePatientStatus(updatePid, pStatus)
                                    ? "Patient Status Updated"
                                    : "Update Failed");
                    break;

                case 13:
                    System.out.print("Doctor ID: ");
                    int updateDid = Integer.parseInt(sc.nextLine());

                    System.out.print("New Status (Active/Inactive): ");
                    String dStatus = sc.nextLine();

                    System.out.println(
                            doctorDAO.updateDoctorStatus(updateDid, dStatus)
                                    ? "Doctor Status Updated"
                                    : "Update Failed");
                    break;

                case 14:
                    System.out.print("Specialization: ");
                    String spec = sc.nextLine();
                    System.out.println("\n--- Doctors with specialization: " + spec + " ---");
                    doctorDAO.getDoctorsBySpecialization(spec).forEach(System.out::println);
                    break;

                case 15:
                    System.out.println("\n--- Admitted Patients ---");
                    patientDAO.getPatientsByStatus("Admitted").forEach(System.out::println);
                    break;

                case 16:
                    System.out.println("\n--- Discharged Patients ---");
                    patientDAO.getPatientsByStatus("Discharged").forEach(System.out::println);
                    break;

                case 17:
                    System.out.println("\n--- Scheduled Appointments ---");
                    appointmentDAO.getAppointmentsByStatus("Scheduled").forEach(System.out::println);
                    break;

                case 18:
                    System.out.println("Goodbye!");
                    sc.close();
                    System.exit(0);
                    break;

                default:
                    System.out.println("Invalid Choice. Please enter between 1 and 18.");
            }
        }
    }
}