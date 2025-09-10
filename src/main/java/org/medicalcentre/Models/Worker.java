package org.medicalcentre.Models;

import jakarta.persistence.Entity;

import java.time.LocalDate;

@Entity
public class Worker extends Person {



    private int salary;
    private String bankAccountNumber;
    private LocalDate hiringDate;
    private LocalDate firingDate = null;
    private boolean isMale;
    private LocalDate militaryTrainingLeaveStart = null;
    private LocalDate militaryTrainingLeaveEnd = null;
    private LocalDate maternityLeaveStart = null;
    private LocalDate maternityLeaveEnd = null;

    public int getSalary() {
        return salary;
    }

    public String getBankAccountNumber() {
        return bankAccountNumber;
    }

    public LocalDate getHiringDate() {
        return hiringDate;
    }

    public LocalDate getFiringDate() {
        return firingDate;
    }

    public boolean getIsMale() {
        return isMale;
    }

    public LocalDate getMilitaryTrainingLeaveStart() {
        return militaryTrainingLeaveStart;
    }

    public LocalDate getMilitaryTrainingLeaveEnd() {
        return militaryTrainingLeaveEnd;
    }

    public LocalDate getMaternityLeaveStart() {
        return maternityLeaveStart;
    }

    public LocalDate getMaternityLeaveEnd() {
        return maternityLeaveEnd;
    }

    public Worker() {
    }

    public void fire(){
        setFiringDate(LocalDate.now());
    }

    public void fire(LocalDate date){
        setFiringDate(date);
    }

    public boolean isFired() {
        return firingDate != null;
    }
    public void setFiringDate(LocalDate firingDate) {
        if (firingDate!=null&&firingDate.isBefore(hiringDate)) {
            throw new IllegalArgumentException("Firing date must be after the Hiring date");
        }
        this.firingDate = firingDate;
    }
    public void setHiringDate(LocalDate hiringDate) {
        if (firingDate != null&&firingDate.isBefore(hiringDate)) {
            throw new IllegalArgumentException("Firing date must be after the Hiring date");
        }
        this.hiringDate = hiringDate;
    }
    public void setSalary(int salary) {
        if(salary<0){
            throw new IllegalArgumentException("Salary must be positive");
        }
        this.salary = salary;
    }
    public void setBankAccountNumber(String bankAccountNumber) {
        if (bankAccountNumber == null || bankAccountNumber.isBlank()) {
            throw new IllegalArgumentException("Bank account number must not be null");
        }
        this.bankAccountNumber = bankAccountNumber;
    }
    public void setMilitaryTrainingLeaveStart(LocalDate date) {
        if(date==null){
            militaryTrainingLeaveEnd = null;
            return;
        }
        else if(!isMale){
            throw new IllegalArgumentException("Military training leave haver must be male");
        }
        else if(militaryTrainingLeaveEnd!=null && militaryTrainingLeaveEnd.isBefore(date)){
            throw new IllegalArgumentException("start must be before end");
        }
        militaryTrainingLeaveStart = date;
    }
    public void setMilitaryTrainingLeaveEnd(LocalDate date) {
        if(date==null){
            militaryTrainingLeaveEnd = null;
        }
        else if(!isMale){
            throw new IllegalArgumentException("Military training leave haver must be male");
        }
        else if(militaryTrainingLeaveStart!=null&&date.isBefore(militaryTrainingLeaveStart)){
            throw new IllegalArgumentException("military training must end after start");
        }else{
            militaryTrainingLeaveEnd = date;
        }
    }
    public void setMaternityLeaveStart(LocalDate date) {
        if(date==null){
            maternityLeaveStart = null;
            return;
        }
        else if(isMale){
            throw new IllegalArgumentException("MaternityLeave haver must be female");
        }
        else if(maternityLeaveEnd!=null && maternityLeaveEnd.isBefore(date)){
            throw new IllegalArgumentException("start must be before end");
        }
        maternityLeaveStart = date;
    }
    public void setMaternityLeaveEnd(LocalDate date) {
        if(date==null){
            maternityLeaveEnd = null;
            return;
        }
        if(isMale){
            throw new IllegalArgumentException("maternity leave haver must be female");
        }
        if(maternityLeaveStart!=null&&date.isAfter(maternityLeaveStart)){
            maternityLeaveEnd = date;
        }else{
            throw new IllegalArgumentException("maternity must end after start");
        }
    }

    public Worker(String firstName, String lastName, String address,
                  String phone, int salary, String bankAccountNumber,
                  LocalDate hiringDate, LocalDate firingDate, boolean isMale,
                  LocalDate startDate, LocalDate endDate) {
        super(firstName, lastName, address, phone);
        setSalary(salary);
        setBankAccountNumber(bankAccountNumber);
        setHiringDate(hiringDate);
        setFiringDate(firingDate);
        this.isMale = isMale;
        if(isMale){
            setMilitaryTrainingLeaveStart(startDate);
            setMilitaryTrainingLeaveEnd(endDate);
        }
        else {
            setMaternityLeaveStart(startDate);
            setMaternityLeaveEnd(endDate);
        }
    }

    public Worker(String firstName, String lastName, String address,
                  String phone, int salary, String bankAccountNumber,
                  LocalDate hiringDate, LocalDate firingDate, boolean isMale) {
        super(firstName, lastName, address, phone);
        setSalary(salary);
        setBankAccountNumber(bankAccountNumber);
        setHiringDate(hiringDate);
        setFiringDate(firingDate);
        this.isMale = isMale;
    }
}
