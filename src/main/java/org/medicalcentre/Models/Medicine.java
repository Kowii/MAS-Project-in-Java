package org.medicalcentre.Models;

import jakarta.persistence.*;

import java.util.*;
@Entity
public class Medicine {
    @Id
    private String name;
    @ManyToMany
    @MapKey(name="name")
    private Map<String,Allergen> allergens = new HashMap<>();
    @OneToMany(
            mappedBy = "medicine",
            cascade = CascadeType.ALL,
            orphanRemoval = true
    )
    private Set<EPrescription> ePrescriptions = new HashSet<>();

    public Medicine() {

    }


    public Medicine(String name){
        setName(name);
    }

    public void setName(String name) {
        if(name==null || name.isBlank()){
            throw new IllegalArgumentException("Medicine name cannot be blank or null");
        }
        this.name = name;
    }

    public String getName(){
        return this.name;
    }

    public void addAllergen(Allergen allergen){
        if(allergen==null){
            throw new IllegalArgumentException("Allergen cannot be null");
        }
        allergens.put(allergen.getName(), allergen);
        allergen.addMedicineSolo(this);
    }
    public void addAllergenSolo(Allergen allergen){
        if(allergen==null){
            throw new IllegalArgumentException("Allergen cannot be null");
        }
        allergens.put(allergen.getName(), allergen);
    }


    public Map<String,Allergen> getAllergens() {
        return Collections.unmodifiableMap(allergens);
    }

    public Allergen getAllergenByName(String name){
        if(name==null || name.isBlank()){
            throw new IllegalArgumentException("Medicine name cannot be blank or null");
        }
        return allergens.get(name);}

    public void removeAllergen(Allergen allergen){
        if(allergen==null){
            throw new IllegalArgumentException("Allergen cannot be null");
        }
        allergen.removeMedicineSolo(this);
        allergens.remove(allergen.getName());
    }

    public void removeAllergenSolo(Allergen allergen) {
        if (allergen == null) {
            throw new IllegalArgumentException("Allergen cannot be null");
        }
        allergens.remove(allergen.getName());
    }

    public Set<EPrescription> getEPrescriptions(){
        return Collections.unmodifiableSet(ePrescriptions);
    }
    public void addEPrescription(EPrescription ePrescription){
        if (ePrescription == null) {
            throw new IllegalArgumentException("ePrescription can't be null");
        }
        if(ePrescription.getMedicine()!= this){
            throw new IllegalArgumentException("ePrescription has already been set to other Medicine");
        }
        this.ePrescriptions.add(ePrescription);
        ePrescription.setMedicineSolo(this);
    }



    public void addEPrescriptionSolo(EPrescription ePrescription) {
        if(ePrescription==null){
            throw new IllegalArgumentException("ePrescription can't be null");
        }
        this.ePrescriptions.add(ePrescription);
    }


}
