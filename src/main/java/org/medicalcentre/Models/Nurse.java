package org.medicalcentre.Models;

import jakarta.persistence.Entity;
import java.time.LocalDate;

@Entity
public class Nurse extends MedicalWorker{

    private LocalDate diplomaAttainingDate;

    public Nurse() {

    }

    public LocalDate getDiplomaAttainingDate() {
        return diplomaAttainingDate;
    }

    public void setDiplomaAttainingDate(LocalDate diplomaAttainingDate) {
        if (diplomaAttainingDate == null)
            throw new IllegalArgumentException("Diploma attaining date cannot be null");
        this.diplomaAttainingDate = diplomaAttainingDate;
    }

    public boolean hasDiploma() {
        return diplomaAttainingDate != null;
    }

    public Nurse(String firstName, String lastName, String address, String phone, int salary, String bankAccountNumber,
                 LocalDate hiringDate, LocalDate firingDate, boolean isMale, LocalDate startDate, LocalDate endDate, LocalDate diplomaAttainingDate) {
        super(firstName, lastName, address, phone, salary, bankAccountNumber, hiringDate, firingDate, isMale, startDate, endDate);
        setDiplomaAttainingDate(diplomaAttainingDate);
    }

    public Nurse(String firstName, String lastName, String address, String phone, int salary, String bankAccountNumber,
                 LocalDate hiringDate, LocalDate firingDate, boolean isMale, LocalDate diplomaAttainingDate) {
        super(firstName, lastName, address, phone, salary, bankAccountNumber, hiringDate, firingDate, isMale);
        setDiplomaAttainingDate(diplomaAttainingDate);
    }
}
