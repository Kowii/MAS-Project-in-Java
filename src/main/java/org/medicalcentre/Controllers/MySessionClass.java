package org.medicalcentre.Controllers;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.medicalcentre.Models.Doctor;
import org.medicalcentre.Models.Patient;
import org.medicalcentre.Models.Speciality;
import org.medicalcentre.Models.Visit;

import java.time.LocalDate;
import java.util.List;

public class MySessionClass {


    private MySessionClass() {
        throw new IllegalAccessError("Utility class");
    }

    public static void listEntities(SessionFactory sf){
        Session session = null;
        try {
            session = sf.openSession();
            session.beginTransaction();
            List<Doctor> doctorsFromDb = session.createQuery("from Doctor", Doctor.class).list();
            for (var doctor : doctorsFromDb) {
                System.out.println(doctor);
            }
            List<Speciality> specialitiesFromDb = session.createQuery("from Speciality", Speciality.class).list();
            for (var spec : specialitiesFromDb) {
                System.out.println(spec);
            }
            List<Patient> patientsFromDb = session.createQuery("from Patient", Patient.class).list();
            for (var p : patientsFromDb) {
                System.out.println(p);
            }
            List<Visit> visitsFromDb = session.createQuery("from Visit", Visit.class).list();
            for (var v : visitsFromDb) {
                System.out.println(v);
            }
            session.getTransaction().commit();
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            if (session != null) {
                session.close();
            }
        }

    }

    public static void generateData(SessionFactory sessionFactory){
        Doctor doc1 = new Doctor("Jacek", "Kowalski", "ul Warszawska, 21-400 Łuków",
                "505500600", 7000, "100100100100100", LocalDate.of(2025, 1, 1),
                null, true, "Dr");
        Doctor doc2 = new Doctor("Marian", "Paździoch", "ul Ćwiartki 3/3, 99-400 Wrocław",
                "665500600", 37000, "100100100100100", LocalDate.of(2025, 1, 1),
                null, true, null, null, "Prof.");
        Doctor doc3 = new Doctor("Patryk", "Batman", "Kąkolewnica 15B, 21-500 Kąkolewnica",
                "500500500", 8999, "20002000443", LocalDate.of(2010, 10, 10), null, true, "Prof.");
        Doctor doc4 = new Doctor("Ryszard", "Gąski", "Kąkolewnica 15A, 21-500 Kąkolewnica",
                "500500500", 8999, "20444000443", LocalDate.of(2011, 10, 10), null, true, "Dr");

        Patient p1 = new Patient("Waldemar", "Kiepski", "Ćwiartki 3/4, 07-000 Wrocław", "+48700100100", LocalDate.of(2010, 6, 8));
        Patient p2 = new Patient("Ferdynand", "Kiepski", "Ćwiartki 3/4, 07-000 Wrocław", "+48700200100", LocalDate.of(1960, 6, 8));

        Speciality spec1 = new Speciality("Dermatologia");
        Speciality spec2 = new Speciality("Kardiologia");
        Speciality spec3 = new Speciality("Ginekologia");
        Speciality spec4 = new Speciality("Onkologia");
        Speciality spec5 = new Speciality("Urologia");

        doc1.addSpeciality(spec1);
        doc1.addSpeciality(spec2);
        doc3.addSpeciality(spec5);
        doc4.addSpeciality(spec4);
        doc4.addSpeciality(spec3);
        spec2.addDoctor(doc2);

        Session session = null;
        try {
            session = sessionFactory.openSession();
            session.beginTransaction();

            session.persist(doc1);
            session.persist(doc2);
            session.persist(doc3);
            session.persist(doc4);
            session.persist(spec1);
            session.persist(spec2);
            session.persist(spec3);
            session.persist(spec4);
            session.persist(spec5);
            session.persist(p1);
            session.persist(p2);

            session.getTransaction().commit();
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            if (session!=null) {
                session.close();
            }
        }
    }
}
