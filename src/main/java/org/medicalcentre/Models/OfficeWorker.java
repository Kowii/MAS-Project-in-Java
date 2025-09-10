package org.medicalcentre.Models;

import jakarta.persistence.Entity;
import java.time.LocalDate;
@Entity
public class OfficeWorker extends Worker implements IOfficeWorker{

    private boolean worksFromHome;

    public OfficeWorker() {

    }

    public boolean isWorksFromHome() {
        return worksFromHome;
    }

    public void setWorksFromHome(boolean worksFromHome) {
        this.worksFromHome = worksFromHome;
    }

    public OfficeWorker(String firstName, String lastName, String address, String phone,
                        int salary, String bankAccountNumber, LocalDate hiringDate, LocalDate firingDate,
                        boolean isMale, LocalDate startDate, LocalDate endDate, boolean worksFromHome) {
        super(firstName, lastName, address, phone, salary, bankAccountNumber, hiringDate, firingDate, isMale, startDate, endDate);
        this.worksFromHome = worksFromHome;
    }

    public OfficeWorker(String firstName, String lastName, String address, String phone, int salary,
                        String bankAccountNumber, LocalDate hiringDate, LocalDate firingDate, boolean isMale,boolean worksFromHome) {
        super(firstName, lastName, address, phone, salary, bankAccountNumber, hiringDate, firingDate, isMale);
        this.worksFromHome = worksFromHome;
    }

    @Override
    public boolean hasHomeOffice() {
        return worksFromHome;
    }
}
