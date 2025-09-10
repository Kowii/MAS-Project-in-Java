package org.medicalcentre.Models;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MedicineAllergenTest {

    Allergen allergen;
    Medicine med1;
    Medicine med2;

    @BeforeEach
    void setup() {
        allergen = new Allergen("Penicillin","Works super fast");
        med1 = new Medicine("Amoxicillin");
        med2 = new Medicine("Augmentin");
    }

    @Test
    void addMedicineTest() {
        allergen.addMedicine(med1);

        assertTrue(allergen.getMedicines().contains(med1), "Medicine not added");
        assertTrue(med1.getAllergens().containsValue(allergen), "Allergen as value not visible in medicine");
        assertTrue(med1.getAllergens().containsKey(allergen.getName()), "Allergen as key not visible in medicine");
    }

    @Test
    void addMedicineTwiceTest() {
        allergen.addMedicine(med1);
        allergen.addMedicine(med1);

        assertEquals(1, allergen.getMedicines().size(), "Duplicate medicines should not be added");
    }

    @Test
    void addMultipleMedicinesTest() {
        allergen.addMedicine(med1);
        allergen.addMedicine(med2);

        assertEquals(2, allergen.getMedicines().size(), "Both medicines should be added");
        assertTrue(med1.getAllergens().containsValue(allergen), "Allergen not visible in first medicine");
        assertTrue(med2.getAllergens().containsValue(allergen), "Allergen not visible in second medicine");
    }
}