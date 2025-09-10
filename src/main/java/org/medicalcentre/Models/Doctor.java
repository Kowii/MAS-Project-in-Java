package org.medicalcentre.Models;

import jakarta.persistence.*;

import java.time.LocalDate;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
@Entity
public class Doctor extends MedicalWorker {

    private String title;

    @ManyToMany(fetch = FetchType.EAGER)
    @JoinTable(
            name = "doctor_speciality",
            joinColumns = @JoinColumn(name = "doctor_id"),
            inverseJoinColumns = @JoinColumn(name = "speciality_id")
    )
    private Set<Speciality> specialities = new HashSet<>();

    public Doctor() {
        super();
    }


    @Basic
    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        if(title==null || title.isBlank())
            throw new IllegalArgumentException("Title cannot be null or empty");
        this.title = title;
    }


    public Set<Speciality> getSpecialities() {
        return Collections.unmodifiableSet(specialities);
    }

    public void addSpeciality(Speciality speciality) {
        if (speciality == null)
            throw new IllegalArgumentException("speciality cannot be null");
        if (specialities.contains(speciality))
            throw new IllegalArgumentException("speciality already added");
        specialities.add(speciality);
        speciality.addDoctorSolo(this);
    }


    public void addSpecialitySolo(Speciality speciality) {
        specialities.add(speciality);
    }


    @Override
    public String toString() {
        //return title+" "+getFirstName()+" "+getLastName()+" with "+specialities.size()+" specialities";
        return title+" "+getFirstName()+" "+getLastName();
    }

    public Doctor(String firstName, String lastName, String address, String phone, int salary, String bankAccountNumber,
                  LocalDate hiringDate, LocalDate firingDate, boolean isMale, LocalDate startDate, LocalDate endDate, String title) {
        super(firstName, lastName, address, phone, salary, bankAccountNumber, hiringDate, firingDate, isMale, startDate, endDate);
        setTitle(title);
    }

    public Doctor(String firstName, String lastName, String address, String phone, int salary, String bankAccountNumber,
                  LocalDate hiringDate, LocalDate firingDate, boolean isMale, LocalDate startDate, LocalDate endDate, String title, Speciality[] specialities) {
        super(firstName, lastName, address, phone, salary, bankAccountNumber, hiringDate, firingDate, isMale, startDate, endDate);
        setTitle(title);
        for(Speciality speciality : specialities)
            addSpeciality(speciality);
    }

    public Doctor(String firstName, String lastName, String address, String phone, int salary, String bankAccountNumber,
                  LocalDate hiringDate, LocalDate firingDate, boolean isMale, String title) {
        super(firstName, lastName, address, phone, salary, bankAccountNumber, hiringDate, firingDate, isMale);
        setTitle(title);
    }

    public Doctor(String firstName, String lastName, String address, String phone, int salary, String bankAccountNumber,
                  LocalDate hiringDate, LocalDate firingDate, boolean isMale, String title, Speciality[] specialities) {
        super(firstName, lastName, address, phone, salary, bankAccountNumber, hiringDate, firingDate, isMale);
        setTitle(title);
        for(Speciality speciality : specialities)
            addSpeciality(speciality);
    }
}
