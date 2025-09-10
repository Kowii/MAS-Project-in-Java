package org.medicalcentre.Models;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.OneToMany;

import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
@Entity
public class Allergen {
    @Id
    private String name;
    private String description;
    @OneToMany
    private Set<Allergy> allergies = new HashSet<>();
    @ManyToMany
    private Set<Medicine> medicines = new HashSet<>();

    public Allergen() {

    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Name cannot be null or empty");
        }
        this.name = name;
    }
    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        if (description == null || description.isBlank()) {
            throw new IllegalArgumentException("description cannot be null or empty");
        }
        this.description = description;
    }

    public Allergen(String name, String description) {
        setName(name);
        setDescription(description);
    }

    public Set<Allergy> getAllergies(){
        return Collections.unmodifiableSet(allergies);
    }
    public void addAllergy(Allergy allergy){
        if (allergy == null) {
            throw new IllegalArgumentException("allergy can't be null");
        }
        if(allergy.getAllergen()!= this){
            throw new IllegalArgumentException("Allergy has already been set to other Allergen");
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

    public void addMedicine(Medicine medicine){
        if (medicine == null) {
            throw new IllegalArgumentException("medicine can't be null");
        }
        this.medicines.add(medicine);
        medicine.addAllergenSolo(this);
    }

    public void addMedicineSolo(Medicine medicine){
        if (medicine == null) {
            throw new IllegalArgumentException("medicine can't be null");
        }
        this.medicines.add(medicine);
    }

    public Set<Medicine> getMedicines(){
        return Collections.unmodifiableSet(medicines);
    }

    public void removeMedicine(Medicine medicine) {
        if (medicine == null) {
            throw new IllegalArgumentException("medicine can't be null");
        }
        medicine.removeAllergenSolo(this);
        this.medicines.remove(medicine);
    }

    public void removeMedicineSolo(Medicine medicine) {
        if (medicine == null) {
            throw new IllegalArgumentException("medicine can't be null");
        }
        this.medicines.remove(medicine);
    }
}