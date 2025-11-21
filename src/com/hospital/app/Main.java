package com.hospital.app;

import java.util.*;
import com.hospital.service.PatientService;
import com.hospital.model.Patient;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        PatientService service = new PatientService();

        while (true) {
            System.out.println("1. Add Patient");
            System.out.println("2. View Patients");
            System.out.println("3. Exit");
            System.out.print("Enter choice: ");
            int ch;
            try {
                ch = Integer.parseInt(sc.nextLine().trim());
            } catch (Exception e) {
                System.out.println("Invalid input. Try again.");
                continue;
            }

            if (ch == 1) {
                try {
                    System.out.print("Name: ");
                    String name = sc.nextLine();
                    System.out.print("Age: ");
                    int age = Integer.parseInt(sc.nextLine().trim());
                    System.out.print("Disease: ");
                    String dis = sc.nextLine();
                    service.addPatient(name, age, dis);
                    System.out.println("Inserted!");
                } catch (Exception e) {
                    System.out.println("Failed to add patient: " + e.getMessage());
                }
            } else if (ch == 2) {
                try {
                    for (Patient p : service.getAllPatients()) {
                        System.out.println(p.id + " | " + p.name + " | " + p.age + " | " + p.disease);
                    }
                } catch (Exception e) {
                    System.out.println("Failed to retrieve patients: " + e.getMessage());
                }
            } else break;
        }
    }
}
