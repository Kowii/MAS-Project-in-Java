package org.medicalcentre.Models;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class SpecialityDoctorTest {

    Speciality cardio;
    Doctor doctor;

    @BeforeEach
    void setup() {
        cardio = new Speciality("Cardiology");
        doctor = new Doctor();
    }

    @Test
    void addDoctorTest() {
        cardio.addDoctor(doctor);

        assertTrue(cardio.getDoctors().contains(doctor), "Doctor not added to speciality");
        assertTrue(doctor.getSpecialities().contains(cardio), "Speciality not visible in doctor");
    }

    @Test
    void avoidDuplicateDoctorTest() {
        cardio.addDoctor(doctor);

        assertThrows(IllegalArgumentException.class, () -> cardio.addDoctor(doctor),"Doctor should not be duplicated");
        assertEquals(1, cardio.getDoctors().size(), "Duplicate doctors should not be added");
    }
}