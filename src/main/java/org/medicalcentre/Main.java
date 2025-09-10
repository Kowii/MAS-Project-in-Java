package org.medicalcentre;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import org.hibernate.SessionFactory;
import org.medicalcentre.Controllers.MySessionFactory;

import static org.medicalcentre.Controllers.MySessionClass.generateData;
import static org.medicalcentre.Controllers.MySessionClass.listEntities;


public class Main extends Application {

    @Override
    public void start(Stage primaryStage) throws Exception {
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("newVisit.fxml"));
        Parent root = fxmlLoader.load();
        Scene scene = new Scene(root);
        primaryStage.setScene(scene);
        primaryStage.setTitle("Nowa Wizyta");
        primaryStage.setMinWidth(800);
        primaryStage.setMinHeight(600);
        primaryStage.show();
    }
    public static void main(String[] args) {

        SessionFactory sessionFactory = null;
        try {
            sessionFactory = MySessionFactory.getSessionFactory();

            //create and add to database sample data
            //generateData(sessionFactory);

            //list specialites doctors and visits read from database
            listEntities(sessionFactory);

            launch(args);

        } catch (Exception e) {
            e.printStackTrace();
            MySessionFactory.destroyRegistry();
        } finally {
            if (sessionFactory != null) {
                sessionFactory.close();
            }
        }


    }




}