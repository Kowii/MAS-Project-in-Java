package org.medicalcentre.Models;

import jakarta.persistence.*;

import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

@Entity
public class Speciality {
    @Id
    private String name;

    @ManyToMany(mappedBy = "specialities", fetch = FetchType.EAGER)
    private Set<Doctor> doctors = new HashSet<>();

    public Speciality() {

    }

    @Basic
    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null || name.isBlank())
            throw new IllegalArgumentException("Name cannot be null or empty");
        this.name = name;
    }


    public Set<Doctor> getDoctors() {
        return Collections.unmodifiableSet(doctors);
    }

    public void addDoctor(Doctor doctor) {
        if (doctor == null)
            throw new IllegalArgumentException("Doctor cannot be null");
        if (doctors.contains(doctor))
            throw new IllegalArgumentException("Doctor already added");
        doctors.add(doctor);
        doctor.addSpecialitySolo(this);
    }

    public void addDoctorSolo(Doctor doctor) {
        doctors.add(doctor);
    }

    @Override
    public String toString(){
        return name;
    }

    public Speciality(String name) {
        this.name = name;
    }
}

