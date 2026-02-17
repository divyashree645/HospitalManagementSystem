package com.hospital.service;

import com.hospital.model.Patient;
import com.hospital.model.Doctor;
import com.hospital.model.Appointment;
import com.hospital.repository.HospitalRepository;

import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

public class HospitalService {

    private final HospitalRepository repository = new HospitalRepository();
    private final Scanner sc = new Scanner(System.in);


    public void addPatient() {
        Patient p = new Patient();
        System.out.print("Enter name: ");
        p.setName(sc.nextLine());

        System.out.print("Enter age: ");
        p.setAge(sc.nextInt());
        sc.nextLine();

        System.out.print("Enter gender: ");
        p.setGender(sc.nextLine());

        System.out.print("Enter phone number: ");
        p.setPhoneNumber(sc.nextLine());

        System.out.print("Enter address: ");
        p.setAddress(sc.nextLine());

        if (p.getAge() <= 0) {
            System.out.println("Invalid age!");
            return;
        }
        if (p.getPhoneNumber().length() != 10) {
            System.out.println("Phone number must be 10 digits!");
            return;
        }

        repository.addPatient(p);
        System.out.println("Patient added successfully!");
    }

    public void viewAllPatients() {
        List<Patient> patients = repository.getAllPatients();
        if (patients.isEmpty()) {
            System.out.println("No patients found!");
        } else {
            System.out.println("Patient ID | Name | Age | Gender | Phone | Address");
            for (Patient p : patients) {
                System.out.println(p.getPatientId() + " | " + p.getName() + " | " + p.getAge()
                        + " | " + p.getGender() + " | " + p.getPhoneNumber() + " | " + p.getAddress());
            }
        }
    }

    public void viewPatientById() {
        System.out.print("Enter patient ID: ");
        int id = sc.nextInt();
        sc.nextLine();
        Patient p = repository.getPatientById(id);
        if (p == null) {
            System.out.println("Patient not found!");
        } else {
            System.out.println("ID: " + p.getPatientId());
            System.out.println("Name: " + p.getName());
            System.out.println("Age: " + p.getAge());
            System.out.println("Gender: " + p.getGender());
            System.out.println("Phone: " + p.getPhoneNumber());
            System.out.println("Address: " + p.getAddress());
        }
    }

    public void updatePatient() {
        System.out.print("Enter patient ID to update: ");
        int id = sc.nextInt();
        sc.nextLine();

        Patient p = repository.getPatientById(id);
        if (p == null) {
            System.out.println("Patient not found!");
            return;
        }

        System.out.print("Enter new name (" + p.getName() + "): ");
        String name = sc.nextLine();
        if (!name.isBlank()) p.setName(name);

        System.out.print("Enter new age (" + p.getAge() + "): ");
        int age = sc.nextInt();
        sc.nextLine();
        if (age > 0) p.setAge(age);

        System.out.print("Enter new gender (" + p.getGender() + "): ");
        String gender = sc.nextLine();
        if (!gender.isBlank()) p.setGender(gender);

        System.out.print("Enter new phone number (" + p.getPhoneNumber() + "): ");
        String phone = sc.nextLine();
        if (!phone.isBlank() && phone.length() == 10) p.setPhoneNumber(phone);

        System.out.print("Enter new address (" + p.getAddress() + "): ");
        String address = sc.nextLine();
        if (!address.isBlank()) p.setAddress(address);

        repository.updatePatient(p);
        System.out.println("Patient updated successfully!");
    }

    public void deletePatient() {
        System.out.print("Enter patient ID to delete: ");
        int id = sc.nextInt();
        sc.nextLine();
        repository.deletePatient(id);
        System.out.println("Patient deleted successfully!");
    }


    public void addDoctor() {
        Doctor d = new Doctor();
        System.out.print("Enter name: ");
        d.setName(sc.nextLine());

        System.out.print("Enter specialization: ");
        d.setSpecialization(sc.nextLine());

        System.out.print("Enter phone number: ");
        d.setPhoneNumber(sc.nextLine());

        System.out.print("Enter consultation fee: ");
        d.setConsultationFee(sc.nextDouble());
        sc.nextLine();

        repository.addDoctor(d);
        System.out.println("Doctor added successfully!");
    }

    public void viewAllDoctors() {
        List<Doctor> doctors = repository.getAllDoctors();
        if (doctors.isEmpty()) {
            System.out.println("No doctors found!");
        } else {
            System.out.println("Doctor ID | Name | Specialization | Phone | Fee");
            for (Doctor d : doctors) {
                System.out.println(d.getDoctorId() + " | " + d.getName() + " | " + d.getSpecialization()
                        + " | " + d.getPhoneNumber() + " | " + d.getConsultationFee());
            }
        }
    }

    public void viewDoctorById() {
        System.out.print("Enter doctor ID: ");
        int id = sc.nextInt();
        sc.nextLine();
        Doctor d = repository.getDoctorById(id);
        if (d == null) {
            System.out.println("Doctor not found!");
        } else {
            System.out.println("ID: " + d.getDoctorId());
            System.out.println("Name: " + d.getName());
            System.out.println("Specialization: " + d.getSpecialization());
            System.out.println("Phone: " + d.getPhoneNumber());
            System.out.println("Fee: " + d.getConsultationFee());
        }
    }

    public void updateDoctor() {
        System.out.print("Enter doctor ID to update: ");
        int id = sc.nextInt();
        sc.nextLine();

        Doctor d = repository.getDoctorById(id);
        if (d == null) {
            System.out.println("Doctor not found!");
            return;
        }

        System.out.print("Enter new name (" + d.getName() + "): ");
        String name = sc.nextLine();
        if (!name.isBlank()) d.setName(name);

        System.out.print("Enter new specialization (" + d.getSpecialization() + "): ");
        String spec = sc.nextLine();
        if (!spec.isBlank()) d.setSpecialization(spec);

        System.out.print("Enter new phone number (" + d.getPhoneNumber() + "): ");
        String phone = sc.nextLine();
        if (!phone.isBlank()) d.setPhoneNumber(phone);

        System.out.print("Enter new consultation fee (" + d.getConsultationFee() + "): ");
        double fee = sc.nextDouble();
        sc.nextLine();
        if (fee >= 0) d.setConsultationFee(fee);

        repository.updateDoctor(d);
        System.out.println("Doctor updated successfully!");
    }

    public void deleteDoctor() {
        System.out.print("Enter doctor ID to delete: ");
        int id = sc.nextInt();
        sc.nextLine();
        repository.deleteDoctor(id);
        System.out.println("Doctor deleted successfully!");
    }


    public void bookAppointment() {
        Appointment appt = new Appointment();

        System.out.print("Enter patient ID: ");
        int patientId = sc.nextInt();
        sc.nextLine();
        if (repository.getPatientById(patientId) == null) {
            System.out.println("Patient does not exist!");
            return;
        }
        appt.setPatientId(patientId);

        System.out.print("Enter doctor ID: ");
        int doctorId = sc.nextInt();
        sc.nextLine();
        if (repository.getDoctorById(doctorId) == null) {
            System.out.println("Doctor does not exist!");
            return;
        }
        appt.setDoctorId(doctorId);

        System.out.print("Enter appointment date (yyyy-mm-dd): ");
        LocalDate date = LocalDate.parse(sc.nextLine());
        appt.setAppointmentDate(date);
        appt.setStatus("BOOKED");

        repository.addAppointment(appt);
        System.out.println("Appointment booked successfully!");
    }

    public void viewAllAppointments() {
        List<Appointment> list = repository.getAllAppointments();
        if (list.isEmpty()) {
            System.out.println("No appointments found!");
        } else {
            System.out.println("AppointmentID | PatientID | DoctorID | Date | Status");
            for (Appointment a : list) {
                System.out.println(a.getAppointmentId() + " | " + a.getPatientId() + " | " + a.getDoctorId()
                        + " | " + a.getAppointmentDate() + " | " + a.getStatus());
            }
        }
    }

    public void viewAppointmentsByPatient() {
        System.out.print("Enter patient ID: ");
        int id = sc.nextInt();
        sc.nextLine();
        List<Appointment> list = repository.getAppointmentsByPatient(id);
        if (list.isEmpty()) {
            System.out.println("No appointments found for this patient!");
        } else {
            System.out.println("AppointmentID | DoctorID | Date | Status");
            for (Appointment a : list) {
                System.out.println(a.getAppointmentId() + " | " + a.getDoctorId() + " | " + a.getAppointmentDate() + " | " + a.getStatus());
            }
        }
    }

    public void viewAppointmentsByDoctor() {
        System.out.print("Enter doctor ID: ");
        int id = sc.nextInt();
        sc.nextLine();
        List<Appointment> list = repository.getAppointmentsByDoctor(id);
        if (list.isEmpty()) {
            System.out.println("No appointments found for this doctor!");
        } else {
            System.out.println("AppointmentID | PatientID | Date | Status");
            for (Appointment a : list) {
                System.out.println(a.getAppointmentId() + " | " + a.getPatientId() + " | " + a.getAppointmentDate() + " | " + a.getStatus());
            }
        }
    }

    public void cancelAppointment() {
        System.out.print("Enter appointment ID to cancel: ");
        int id = sc.nextInt();
        sc.nextLine();
        repository.cancelAppointment(id);
        System.out.println("Appointment cancelled successfully!");
    }
}
