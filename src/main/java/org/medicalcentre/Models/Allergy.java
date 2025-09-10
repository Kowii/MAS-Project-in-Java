package org.medicalcentre.Models;

import jakarta.persistence.*;

import java.util.HashSet;
import java.util.Set;
@Entity
public class Allergy  {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long idWorker;

    private int degree;
    @ManyToOne
    private Patient patient;
    @ManyToOne
    private Allergen allergen;
    private static Set<String> hash = new HashSet<>();

    public Allergy() {

    }

    public void setDegree(int degree){
        if(degree >= 1 && degree <= 10){
            this.degree = degree;
        }
        else{
            throw new IllegalArgumentException("Degree must be between 1 and 10");
        }
    }

    public int getDegree(){
        return this.degree;
    }

    private void setAllergen(Allergen allergen){
        if(allergen == null){
            throw new IllegalArgumentException("allergen cant be null");
        }
        this.allergen = allergen;
    }
    private void setPatient(Patient patient){
        if(patient == null){
            throw new IllegalArgumentException("patient cant be null");
        }
        this.patient = patient;
    }
    public Patient getPatient(){
        return this.patient;
    }
    public Allergen getAllergen(){
        return this.allergen;
    }

    public Allergy(int degree, Patient patient, Allergen allergen){
        if(allergen == null){
            throw new IllegalArgumentException("allergen cant be null");
        }
        if(patient == null){
            throw new IllegalArgumentException("patient cant be null");
        }
        String hashy = (degree+patient.toString()+allergen.toString());
        if(hash.contains(hashy)){
            throw new IllegalArgumentException("Allergy already exists");
        }
        setDegree(degree);
        setPatient(patient);
        setAllergen(allergen);
        patient.addAllergy(this);
        allergen.addAllergy(this);
        hash.add(hashy);
    }
    public void removeAllergy(){
        String hashy = (degree+patient.toString()+allergen.toString());
        hash.remove(hashy);
        allergen.removeAllergySolo(this);
        patient.removeAllergySolo(this);
        degree = -1;
        patient = null;
        allergen = null;
    }
}
