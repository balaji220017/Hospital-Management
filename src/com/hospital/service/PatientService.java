package com.hospital.service;

import java.sql.*;
import java.util.*;
import java.io.IOException;
import com.hospital.db.DBConnection;
import com.hospital.model.Patient;
import com.hospital.store.LocalPatientStore;

/**
 * PatientService tries to use the MySQL database if available. If the
 * database is not reachable (missing server or JDBC driver), it falls
 * back to a simple file-based store (patients.csv) so the program can
 * run without external dependencies.
 */
public class PatientService {

    private final boolean useDb;
    private final LocalPatientStore fallback;

    public PatientService() {
        boolean dbOk = false;
        try {
            Connection con = DBConnection.getConnection();
            con.close();
            dbOk = true;
        } catch (Throwable t) {
            // DB not available — we'll use fallback store
            dbOk = false;
        }
        this.useDb = dbOk;
        this.fallback = new LocalPatientStore();
    }

    public void addPatient(String name, int age, String disease) throws Exception {
        if (useDb) {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement("INSERT INTO patients(name, age, disease) VALUES (?, ?, ?)");
            ps.setString(1, name);
            ps.setInt(2, age);
            ps.setString(3, disease);
            ps.executeUpdate();
            con.close();
        } else {
            try {
                fallback.addPatient(name, age, disease);
            } catch (IOException e) {
                throw new Exception("Failed to write to local store: " + e.getMessage(), e);
            }
        }
    }

    public List<Patient> getAllPatients() throws Exception {
        if (useDb) {
            Connection con = DBConnection.getConnection();
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM patients");
            List<Patient> list = new ArrayList<>();
            while (rs.next()) {
                list.add(new Patient(rs.getInt(1), rs.getString(2), rs.getInt(3), rs.getString(4)));
            }
            con.close();
            return list;
        } else {
            try {
                return fallback.getAllPatients();
            } catch (IOException e) {
                throw new Exception("Failed to read local store: " + e.getMessage(), e);
            }
        }
    }
}
