package org.medicalcentre.Models;

import jakarta.persistence.Entity;

import java.time.LocalDate;
@Entity
public class OfficeNurse extends Nurse implements IOfficeWorker{


    private boolean setupsHolter;
    private boolean worksFromHome;

    public OfficeNurse() {

    }

    public boolean isWorksFromHome() {
        return worksFromHome;
    }

    public void setWorksFromHome(boolean worksFromHome) {
        this.worksFromHome = worksFromHome;
    }

    public boolean isSetupsHolter() {
        return setupsHolter;
    }

    public void setSetupsHolter(boolean setupsHolter) {
        this.setupsHolter = setupsHolter;
    }

    public OfficeNurse(String firstName, String lastName, String address, String phone, int salary, String bankAccountNumber,
                       LocalDate hiringDate, LocalDate firingDate, boolean isMale, LocalDate startDate, LocalDate endDate,
                       LocalDate diplomaAttainingDate, boolean setupsHolter, boolean worksFromHome) {
        super(firstName, lastName, address, phone, salary, bankAccountNumber, hiringDate, firingDate, isMale, startDate, endDate, diplomaAttainingDate);
        this.setupsHolter = setupsHolter;
        this.worksFromHome = worksFromHome;
    }

    public OfficeNurse(String firstName, String lastName, String address, String phone, int salary, String bankAccountNumber,
                       LocalDate hiringDate, LocalDate firingDate, boolean isMale, LocalDate diplomaAttainingDate,
                       boolean setupsHolter, boolean worksFromHome) {
        super(firstName, lastName, address, phone, salary, bankAccountNumber, hiringDate, firingDate, isMale, diplomaAttainingDate);
        this.setupsHolter = setupsHolter;
        this.worksFromHome = worksFromHome;
    }

    @Override
    public boolean hasHomeOffice() {
        return worksFromHome;
    }
}
