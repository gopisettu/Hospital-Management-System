package com.example.app.entity;

public class Patient {

    private int patientId;
    private String name;
    private String email;
    private String phone;
    private int age;
    private String gender;
    private String bloodGroup;
    private String status;

    public Patient() {
    }

    public Patient(int patientId, String name, String email,
                   String phone, int age, String gender,
                   String bloodGroup, String status) {

        this.patientId = patientId;
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.age = age;
        this.gender = gender;
        this.bloodGroup = bloodGroup;
        this.status = status;
    }

    public int getPatientId() { return patientId; }
    public void setPatientId(int patientId) { this.patientId = patientId; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }          // ADDED

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }      // ADDED

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }      // ADDED

    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }                 // ADDED

    public String getGender() { return gender; }
    public void setGender(String gender) { this.gender = gender; }  // ADDED

    public String getBloodGroup() { return bloodGroup; }
    public void setBloodGroup(String bloodGroup) { this.bloodGroup = bloodGroup; } // ADDED

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }


     @Override
public String toString() {
    return "Patient{" +
            "patientId=" + patientId +
            ", name='" + name + '\'' +
            ", email='" + email + '\'' +
            ", phone='" + phone + '\'' +
            ", age=" + age +
            ", gender='" + gender + '\'' +
            ", bloodGroup='" + bloodGroup + '\'' +
            ", status='" + status + '\'' +
            '}';

}
}