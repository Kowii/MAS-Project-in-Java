package org.medicalcentre.Models;

import jakarta.persistence.*;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.HashSet;
import java.util.Set;

@Entity
public class Visit {



    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    private int price;
    private LocalDate date;
    private LocalTime time;
    @ManyToOne
    private Speciality speciality;
    private String recommendations = "";
    private String state = "ready";
    @ManyToOne
    private Patient patient;
    @ManyToOne
    @JoinColumn(name = "medical_worker")
    private MedicalWorker medicalWorker;
    @OneToMany
    private Set<EDocument> eDocuments = new HashSet<>();

    public Visit() {

    }

    public int getPrice() {
        return price;
    }

    public void setPrice(int price) {
        if(price < 0)
            throw new IllegalArgumentException("Price cannot be negative");
        this.price = price;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        if(date == null)
            throw new IllegalArgumentException("Date cannot be null");
        this.date = date;
    }

    public LocalTime getTime() {
        return time;
    }

    public void setTime(LocalTime time) {
        if(time == null)
            throw new IllegalArgumentException("Time cannot be null");
        this.time = time;
    }

    public Speciality getSpeciality() {
        return speciality;
    }

    public void setSpeciality(Speciality speciality) {
        if(speciality == null)
            throw new IllegalArgumentException("Speciality cannot be null");
        this.speciality = speciality;
    }

    public String getRecommendations() {
        return recommendations;
    }

    public void setRecommendations(String recommendations) {
        if(recommendations == null)
            throw new IllegalArgumentException("Recommendations cannot be null");
        this.recommendations = recommendations;
    }

    public String getState() {
        return state;
    }

    public void setState(String state) {
        if(state == null || state.isBlank())
            throw new IllegalArgumentException("State cannot be null or empty");
        if(state.equals("ready")||state.equals("done")||state.equals("archived"))
            this.state = state;
        else
            throw new IllegalArgumentException("State must be 'ready' or 'done' or 'archived'");
    }

    public Patient getPatient() {
        return patient;
    }

    public void setPatient(Patient patient) {
        if (patient == null)
            throw new IllegalArgumentException("Patient cannot be null");
        this.patient = patient;
        patient.addVisitSolo(this);
    }

    public MedicalWorker getMedicalWorker() {
        return medicalWorker;
    }

    public void setMedicalWorker(MedicalWorker medicalWorker) {
        if(medicalWorker == null)
            throw new IllegalArgumentException("MedicalWorker cannot be null");
        this.medicalWorker = medicalWorker;
        medicalWorker.addVisitSolo(this);
    }

    public void setMedicalWorkerSolo(MedicalWorker medicalWorker) {
        if(medicalWorker == null)
            throw new IllegalArgumentException("MedicalWorker cannot be null");
        this.medicalWorker = medicalWorker;
    }

    public void setPatientSolo(Patient patient) {
        if(patient == null)
            throw new IllegalArgumentException("Patient cannot be null");
        this.patient = patient;
    }

    public void addEDocument(EDocument eDocument) {
        if (eDocument == null)
            throw new IllegalArgumentException("EDocument cannot be null");
        eDocuments.add(eDocument);
    }

    public Visit(int price, LocalDate date, LocalTime time, Speciality speciality, Patient patient, MedicalWorker medicalWorker) {
        setPrice(price);
        setDate(date);
        setTime(time);
        setSpeciality(speciality);
        setPatient(patient);
        setMedicalWorker(medicalWorker);
    }

    @Override
    public String toString() {
        return "Visit:" +
                "\n price(in grosz)=" + price +
                "\n date=" + date +
                "\n time=" + time +
                "\n speciality=" + speciality +
                "\n patient=" + patient +
                "\n medicalWorker=" + medicalWorker;
    }
}
