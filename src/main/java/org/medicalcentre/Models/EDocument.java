package org.medicalcentre.Models;

import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
@Inheritance(strategy = InheritanceType.JOINED)
public abstract class EDocument {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @ManyToOne
    private Visit visit;

    protected EDocument() {

    }

    public Visit getVisit() {
        return visit;
    }

    private void setVisit(Visit visit) {
        if(visit == null)
            throw new IllegalArgumentException("Visit cannot be null");
        this.visit = visit;
        visit.addEDocument(this);
    }
    public Patient getPatient(){
        return visit.getPatient();
    }
    public MedicalWorker getIssuer(){
        return visit.getMedicalWorker();
    }
    public LocalDate getDate(){
        return visit.getDate();
    }

    protected EDocument(Visit visit) {
        setVisit(visit);
    }
}
