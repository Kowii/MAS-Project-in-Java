package org.medicalcentre.Models;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class EPrescriptionMedicineTest {

    Medicine medicine;
    Visit visit;
    EPrescription prescription;

    @BeforeEach
    void setup() {
        visit = new Visit();
        medicine = new Medicine("Ibuprofen");
    }

    @Test
    void addEPrescriptionTest() {
        prescription = new EPrescription(visit, medicine);

        assertTrue(medicine.getEPrescriptions().contains(prescription), "Prescription not added to medicine");
        assertEquals(medicine, prescription.getMedicine(), "Medicine not set in prescription");
    }

    @Test
    void nullTest() {
        assertThrows(IllegalArgumentException.class, () -> {medicine.addEPrescription(null);},"null should not be added");
        assertThrows(IllegalArgumentException.class, () -> {prescription = new EPrescription(null,null);},"null should not be added");
    }

    @Test
    void duplicatePrescriptionTest() {
        prescription = new EPrescription(visit, medicine);
        medicine.addEPrescription(prescription);

        assertEquals(1, medicine.getEPrescriptions().size(), "Should not add duplicates");
    }
}