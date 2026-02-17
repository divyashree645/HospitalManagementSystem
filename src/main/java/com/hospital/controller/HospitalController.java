package com.hospital.controller;

import com.hospital.service.HospitalService;
import java.util.Scanner;

public class HospitalController {

    public static void main(String[] args) {
        HospitalService service = new HospitalService();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n---- Hospital Management System ----");
            System.out.println("1. Add Patient");
            System.out.println("2. View All Patients");
            System.out.println("3. View Patient by ID");
            System.out.println("4. Update Patient");
            System.out.println("5. Delete Patient");
            System.out.println("6. Add Doctor");
            System.out.println("7. View All Doctors");
            System.out.println("8. View Doctor by ID");
            System.out.println("9. Update Doctor");
            System.out.println("10. Delete Doctor");
            System.out.println("11. Book Appointment");
            System.out.println("12. View All Appointments");
            System.out.println("13. View Appointments by Patient");
            System.out.println("14. View Appointments by Doctor");
            System.out.println("15. Cancel Appointment");
            System.out.println("16. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1 -> service.addPatient();
                case 2 -> service.viewAllPatients();
                case 3 -> service.viewPatientById();
                case 4 -> service.updatePatient();
                case 5 -> service.deletePatient();
                case 6 -> service.addDoctor();
                case 7 -> service.viewAllDoctors();
                case 8 -> service.viewDoctorById();
                case 9 -> service.updateDoctor();
                case 10 -> service.deleteDoctor();
                case 11 -> service.bookAppointment();
                case 12 -> service.viewAllAppointments();
                case 13 -> service.viewAppointmentsByPatient();
                case 14 -> service.viewAppointmentsByDoctor();
                case 15 -> service.cancelAppointment();
                case 16 -> {
                    System.out.println("Exiting...");
                    System.exit(0);
                }
                default -> System.out.println("Invalid choice!");
            }
        }
    }
}
