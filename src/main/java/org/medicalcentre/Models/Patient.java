package org.medicalcentre.Models;

import jakarta.persistence.*;

import java.time.LocalDate;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
@Entity
public class Patient extends Person {

    private LocalDate birthDate;
    private static int minAge = 12;
    @OneToMany(mappedBy = "patient")
    private Set<Visit> visits = new HashSet<>();
    @OneToMany
    private Set<Allergy> allergies = new HashSet<>();

    public Patient() {

    }

    public LocalDate getBirthDate() {
        return birthDate;
    }

    public void setBirthDate(LocalDate birthDate) {
        if(birthDate == null)
            throw new IllegalArgumentException("birthDate cannot be null");
        if(!hasReachedAge(birthDate,minAge))
            throw new IllegalArgumentException("Patient is too young");
        this.birthDate = birthDate;
    }

    public static void setMinAge(int minAge) {
        Patient.minAge = minAge;
    }

    public boolean isAdult(){
        return hasReachedAge(birthDate,18);
    }


    public static boolean hasReachedAge(LocalDate birth, int age){
        LocalDate now = LocalDate.now();
        if(now.getYear() - birth.getYear() > age){
            return true;
        }
        if(now.getYear() - birth.getYear() < age){
            return false;
        }
        if(now.getMonth().getValue() < birth.getMonthValue()){
            return true;
        }
        if(now.getMonth().getValue() > birth.getMonthValue()){
            return true;
        }
        if(now.getDayOfMonth() >= birth.getDayOfMonth()){
            return true;
        }
        return false;
    }

    public void addVisit(Visit visit){
        if(visit == null)
            throw new IllegalArgumentException("visit cannot be null");
        if(visits.contains(visit))
            throw new IllegalArgumentException("Visit already exists");
        visits.add(visit);
        visit.setPatientSolo(this);
    }

    public void addVisitSolo(Visit visit) {
        if(visit == null)
            throw new IllegalArgumentException("visit cannot be null");
        visits.add(visit);
    }



    public void setAllergies(Set<Allergy> allergies) {
        this.allergies = allergies;
    }


    public Set<Allergy> getAllergies(){
        return Collections.unmodifiableSet(allergies);
    }
    public void addAllergy(Allergy allergy){
        if (allergy == null) {
            throw new IllegalArgumentException("allergy can't be null");
        }
        if(allergy.getPatient()!= this){
            throw new IllegalArgumentException("Allergy has already been set to other Patient");
        }
        this.allergies.add(allergy);
    }
    public void removeAllergySolo(Allergy allergy){
        if (allergy == null) {
            throw new IllegalArgumentException("allergy can't be null");
        }
        this.allergies.remove(allergy);
    }

    public void removeAllergy(Allergy allergy){
        if (allergy == null) {
            throw new IllegalArgumentException("allergy can't be null");
        }
        allergy.removeAllergy();
    }

    public Patient(String firstName, String lastName, String address, String phone, LocalDate birthDate) {
        super(firstName, lastName, address, phone);
        setBirthDate(birthDate);
    }

    @Override
    public String toString() {
        return getFirstName()+" "+getLastName()+" ur. "+getBirthDate().toString();
    }
}

