package com.hospital.store;

import java.io.*;
import java.util.*;
import com.hospital.model.Patient;

/**
 * Simple CSV-backed local patient store. Each line is:
 * id|name|age|disease
 */
public class LocalPatientStore {
    private final File file;

    public LocalPatientStore() {
        this.file = new File("patients.csv");
    }

    public synchronized void addPatient(String name, int age, String disease) throws IOException {
        int nextId = 1;
        List<String> lines = new ArrayList<>();
        if (file.exists()) {
            try (BufferedReader r = new BufferedReader(new FileReader(file))) {
                String line;
                while ((line = r.readLine()) != null) {
                    lines.add(line);
                    String[] parts = line.split("\\|", -1);
                    if (parts.length >= 1) {
                        try {
                            int id = Integer.parseInt(parts[0]);
                            if (id >= nextId) nextId = id + 1;
                        } catch (NumberFormatException e) {
                            // ignore
                        }
                    }
                }
            }
        }

        String safeName = name.replace("|", " ");
        String safeDisease = disease.replace("|", " ");
        String newline = String.format("%d|%s|%d|%s", nextId, safeName, age, safeDisease);

        try (BufferedWriter w = new BufferedWriter(new FileWriter(file, true))) {
            if (file.length() > 0) w.newLine();
            w.write(newline);
        }
    }

    public synchronized List<Patient> getAllPatients() throws IOException {
        List<Patient> list = new ArrayList<>();
        if (!file.exists()) return list;
        try (BufferedReader r = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = r.readLine()) != null) {
                String[] parts = line.split("\\|", -1);
                if (parts.length >= 4) {
                    try {
                        int id = Integer.parseInt(parts[0]);
                        String name = parts[1];
                        int age = Integer.parseInt(parts[2]);
                        String disease = parts[3];
                        list.add(new Patient(id, name, age, disease));
                    } catch (NumberFormatException e) {
                        // skip malformed line
                    }
                }
            }
        }
        return list;
    }
}
