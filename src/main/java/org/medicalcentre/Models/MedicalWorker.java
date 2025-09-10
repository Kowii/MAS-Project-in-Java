package org.medicalcentre.Models;

import jakarta.persistence.*;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.HashSet;
import java.util.Set;
@Entity
public class MedicalWorker extends Worker{

    @OneToMany(mappedBy = "medicalWorker")
    private Set<Visit> visits = new HashSet<>();

    public MedicalWorker() {
        super();
    }

    public Set<Visit> getVisits() {
        return visits;
    }

    public void setVisits(Set<Visit> visits) {
        this.visits = visits;
    }

    public Set<Visit> getFutureVisits() {
        Set<Visit> futureVisits = new HashSet<>();
        for (Visit visit : visits) {
            if (visit.getDate().isAfter(LocalDate.now())){
                futureVisits.add(visit);
            }
            if(visit.getDate().isBefore(LocalDate.now())) {
                continue;
            }
            if(visit.getTime().isAfter(LocalTime.now())){
                futureVisits.add(visit);
            }
        }
        return futureVisits;
    }

    public MedicalWorker(String firstName, String lastName, String address, String phone, int salary, String bankAccountNumber,
                         LocalDate hiringDate, LocalDate firingDate, boolean isMale, LocalDate startDate, LocalDate endDate) {
        super(firstName, lastName, address, phone, salary, bankAccountNumber, hiringDate, firingDate, isMale, startDate, endDate);
    }

    public MedicalWorker(String firstName, String lastName, String address, String phone, int salary, String bankAccountNumber,
                         LocalDate hiringDate, LocalDate firingDate, boolean isMale) {
        super(firstName, lastName, address, phone, salary, bankAccountNumber, hiringDate, firingDate, isMale);
    }

    public void addVisit(Visit visit) {
        if(visit == null)
            throw new IllegalArgumentException("Visit cannot be null");
        visits.add(visit);
        visit.setMedicalWorkerSolo(this);
    }

    public void addVisitSolo(Visit visit) {
        if(visit == null)
            throw new IllegalArgumentException("Visit cannot be null");
        visits.add(visit);
    }


}
