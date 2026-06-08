package com.example.app.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class DbConnection {

    private static final String URL =
            "jdbc:mysql://localhost:3306/hospital_management_system";

    private static final String USERNAME = "root";
    private static final String PASSWORD = "Gopi@123";

    public static Connection getConnection() {

        Connection conn = null;

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            conn = DriverManager.getConnection(URL, USERNAME, PASSWORD);

        } catch (ClassNotFoundException e) {
            System.out.println("MySQL Driver Not Found: " + e.getMessage());

        } catch (SQLException e) {
            System.out.println("Database Connection Failed: " + e.getMessage());
        }

        return conn;
    }

    public static void initializeDatabase() {

        String doctorTable =
                "CREATE TABLE IF NOT EXISTS doctors(" +
                "    doctorId INT PRIMARY KEY AUTO_INCREMENT," +
                "    name VARCHAR(50) NOT NULL," +
                "    email VARCHAR(50) UNIQUE NOT NULL," +
                "    phone VARCHAR(15) NOT NULL," +
                "    specialization VARCHAR(50) NOT NULL," +
                "    experience VARCHAR(50) NOT NULL," +
                "    status VARCHAR(20) NOT NULL" +
                ")";

        String patientTable =
                "CREATE TABLE IF NOT EXISTS patients(" +
                "    patientId INT PRIMARY KEY AUTO_INCREMENT," +
                "    name VARCHAR(50) NOT NULL," +
                "    email VARCHAR(50) UNIQUE NOT NULL," +
                "    phone VARCHAR(15) NOT NULL," +
                "    age INT NOT NULL," +
                "    gender VARCHAR(10) NOT NULL," +
                "    bloodGroup VARCHAR(10) NOT NULL," +
                "    status VARCHAR(20) NOT NULL" +
                ")";

        String appointmentTable =
                "CREATE TABLE IF NOT EXISTS appointments(" +
                "    appointmentId INT PRIMARY KEY AUTO_INCREMENT," +
                "    patientId INT NOT NULL," +
                "    doctorId INT NOT NULL," +
                "    appointmentDate DATE NOT NULL," +
                "    timeslot VARCHAR(20) NOT NULL," +
                "    status VARCHAR(20) NOT NULL," +
                "    reason VARCHAR(255) NOT NULL," +
                "    CONSTRAINT fk_patient" +
                "        FOREIGN KEY(patientId)" +
                "        REFERENCES patients(patientId)" +
                "        ON DELETE CASCADE," +
                "    CONSTRAINT fk_doctor" +
                "        FOREIGN KEY(doctorId)" +
                "        REFERENCES doctors(doctorId)" +
                "        ON DELETE CASCADE" +
                ")";

        try (
                Connection conn = getConnection();
                Statement stmt = conn.createStatement()
        ) {

            stmt.executeUpdate(doctorTable);
            stmt.executeUpdate(patientTable);
            stmt.executeUpdate(appointmentTable);

            System.out.println("Database tables created successfully.");

        } catch (SQLException e) {
            System.out.println("Error creating tables: " + e.getMessage());
        }
    }
}