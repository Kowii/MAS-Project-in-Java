package org.medicalcentre.Controllers;


import javafx.animation.PauseTransition;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.util.Duration;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.medicalcentre.Models.Doctor;
import org.medicalcentre.Models.Patient;
import org.medicalcentre.Models.Speciality;
import org.medicalcentre.Models.Visit;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Set;

public class CreateVisitController {

    @FXML
    private ComboBox<Patient> pickPatient;
    @FXML
    private Button newPatient;
    @FXML
    private ComboBox<Speciality> pickSpeciality;
    @FXML
    private ComboBox<Doctor> pickMedicalWorker;
    @FXML
    private Slider pickPrice;
    @FXML
    private TextField priceTextValue;
    @FXML
    private Label priceValue;
    @FXML
    private DatePicker pickDate;
    @FXML
    private TextField pickTime;

    @FXML
    private Label warning;

    @FXML
    private Button saveVisit;

    private SessionFactory sessionFactory = MySessionFactory.getSessionFactory();

    @FXML
    public void initialize() {
        System.out.println("Initializing session");
        Session session = sessionFactory.openSession();
        session.beginTransaction();
        List<Patient> patients = session.createQuery("from Patient", Patient.class).list();
        List<Speciality> specialities = session.createQuery("from Speciality", Speciality.class).list();
        session.getTransaction().commit();
        session.close();
        System.out.println("Patients found: " + patients.size());
        System.out.println("specialities found: " + specialities.size());
        ObservableList<Patient> patientObservableList = FXCollections.observableList(patients);
        pickPatient.setItems(patientObservableList);
        pickPatient.setOnAction(event ->  pickedPatient());
        ObservableList<Speciality> specialityObservableList = FXCollections.observableList(specialities);
        pickSpeciality.setItems(specialityObservableList);
        pickSpeciality.setOnAction(event ->  pickedSpeciality());
        pickPrice.valueProperty().addListener((observable, oldValue, newValue) ->
            changedPriceSlider());
        pickTime.setOnKeyReleased(event -> changedTime());
        priceTextValue.setOnKeyTyped(event -> changedPriceText());
        newPatient.setOnMousePressed(event -> newPatientEvent() );
        saveVisit.setOnMouseClicked(event -> visitSaveEvent());
        System.out.println("Done");

    }

    private void visitSaveEvent() {
        LocalTime time = null;
        if(pickPatient.getValue() == null || pickSpeciality.getValue() == null || pickMedicalWorker.getValue() == null
        || pickDate.getValue() == null || pickTime.getText().isBlank()) {

            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Error");
            alert.setHeaderText(null);
            alert.setContentText("Uzupełnij wszystkie pola");
            alert.showAndWait();
        }
        else {
            String inputTime = pickTime.getText();
            try{
                DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm");
                time = LocalTime.parse(inputTime, formatter);
            }
            catch(DateTimeParseException e){
                e.printStackTrace();
                Alert alert = new Alert(Alert.AlertType.INFORMATION);
                alert.setTitle("Error");
                alert.setHeaderText(null);
                alert.setContentText("Nieprawidłowa wartość w polu godzina");
                alert.showAndWait();
                return;
            }

        }
        int finalPrice = (int)(pickPrice.getValue()*100);
        Session session = sessionFactory.openSession();
        session.beginTransaction();
        Patient patient = session.find(Patient.class, pickPatient.getValue().getId());
        Doctor doctor = session.find(Doctor.class, pickMedicalWorker.getValue().getId());
        Speciality speciality = session.find(Speciality.class, pickSpeciality.getValue().getName());
        Visit newVisit = new Visit(finalPrice, pickDate.getValue(), time, speciality, patient, doctor);
        Alert confirm = new Alert(Alert.AlertType.CONFIRMATION);
        confirm.setTitle("Confirm");
        confirm.setHeaderText("Czy chcesz utworzyć podaną wizytę?");
        confirm.setContentText(newVisit.toString());
        Optional<ButtonType> result = confirm.showAndWait();
        if (result.isPresent() && result.get() == ButtonType.OK) {
            session.persist(newVisit);
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Success");
            alert.setHeaderText("Skutecznie dodano wizytę");
            alert.showAndWait();
        }
        List<Visit> visits = session.createQuery("from Visit",Visit.class).list();
        for(Visit visit : visits) {
            System.out.println("Visit: " + visit);
        }
        session.getTransaction().commit();
        session.close();
    }

    private void newPatientEvent() {
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle("New Patient");
        alert.setHeaderText("Patient creation use case");
        alert.setContentText("To be added :)");
        alert.showAndWait();
    }

    private void changedTime() {
        String inputTime = pickTime.getText();
        boolean validTime = false;
        try{
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm");
            LocalTime.parse(inputTime, formatter);
            validTime = true;
        }
        catch(DateTimeParseException e){
            e.printStackTrace();
            pickTime.setStyle("-fx-border-color: red");
        }
        if(validTime){
            pickTime.setStyle("-fx-border-color: green");
        }
    }

    private void changedPriceSlider() {
        priceValue.setText(String.format("%.2f", pickPrice.getValue())+"zł");
        priceTextValue.setText(String.format("%.2f", pickPrice.getValue()));
    }


    private void changedPriceText() {
        PauseTransition pauseTransition = new PauseTransition();
        pauseTransition.setDuration(Duration.seconds(2));
        pauseTransition.play();
        pauseTransition.setOnFinished(event -> changedPriceTextAction());

    }

    private void changedPriceTextAction()  {
        if(priceTextValue.getText().isBlank()){
            return;
        }
        priceTextValue.setText(priceTextValue.getText().replace(',','.'));
        try{
            double price = Double.parseDouble(priceTextValue.getText());
            if(price < 0||price > 1000){
                throw new NumberFormatException();
            }
            pickPrice.setValue(price);
            priceValue.setText(String.format("%.2f",price)+"zł");
            priceTextValue.setStyle("-fx-border-color: green");
        } catch (NumberFormatException e) {
            e.printStackTrace();
            priceTextValue.setStyle("-fx-border-color: red");
        }



    }

    private void pickedPatient() {
        Patient patient = pickPatient.getValue();
        if(patient!=null){
            warning.setVisible(!patient.isAdult());
        }
    }


    private void pickedSpeciality() {
        System.out.println("Initializing session");
        Speciality speciality = pickSpeciality.getValue();
        Session session = sessionFactory.openSession();
        session.beginTransaction();
        Set<Doctor> doctors = speciality.getDoctors();
        System.out.println("doctors found: " + doctors.size());
        session.getTransaction().commit();
        session.close();
        List<Doctor> doctorList = new ArrayList<>(doctors);
        ObservableList<Doctor> doctorObservableList = FXCollections.observableList(doctorList);
        pickMedicalWorker.setItems(doctorObservableList);
        System.out.println("Done");
    }

}
