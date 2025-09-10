package org.medicalcentre.Models;

import jakarta.persistence.Entity;

import java.time.LocalDate;


@Entity
public class EMedicalLeave extends EDocument{



    private LocalDate startDate;
    private LocalDate endDate;

    public EMedicalLeave() {

    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public void setStartDate(LocalDate startDate) {
        if (startDate == null)
            throw new IllegalArgumentException("startDate cannot be null");
        this.startDate = startDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public void setEndDate(LocalDate endDate) {
        if (endDate == null)
            throw new IllegalArgumentException("endDate cannot be null");
        this.endDate = endDate;
    }

    public EMedicalLeave(Visit visit, LocalDate startDate, LocalDate endDate) {
        super(visit);
        setStartDate(startDate);
        setEndDate(endDate);
    }
}
