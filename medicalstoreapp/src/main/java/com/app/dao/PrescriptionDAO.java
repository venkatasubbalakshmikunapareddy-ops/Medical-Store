package com.app.dao;

import java.util.List;

import com.app.model.Prescription;

public interface PrescriptionDAO {
    boolean uploadPrescription(Prescription prescription);
    List<Prescription> getPrescriptionsByCustomer(int customerId);
}