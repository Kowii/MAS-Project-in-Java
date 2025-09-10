package org.medicalcentre.Models;

import jakarta.persistence.*;

@Entity
public class EPrescription extends EDocument{


    private boolean isUsed = false;
    @ManyToOne
    private Medicine medicine;

    public EPrescription() {

    }

    public boolean isUsed() {
        return isUsed;
    }

    public void setUsed(boolean used) {
        isUsed = used;
    }

    public Medicine getMedicine() {
        return medicine;
    }

    public void setMedicine(Medicine medicine) {
        if(medicine == null)
            throw new IllegalArgumentException("medicine is null");
        this.medicine = medicine;
        medicine.addEPrescriptionSolo(this);
    }

    public void setMedicineSolo(Medicine medicine) {
        if(medicine == null)
            throw new IllegalArgumentException("medicine is null");
        this.medicine = medicine;
    }

    public EPrescription(Visit visit, Medicine medicine) {
        super(visit);
        setMedicine(medicine);
    }
}
