package com.foodnavigation.view;


import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class Homepage extends Application {

    public static Stage stage;
    private Scene homeScene;

    @Override
    public void start(Stage primaryStage) {

        stage = primaryStage;

        Button formBtn = new Button("Go To Form Page");

        formBtn.setOnAction(e -> {
            Formpage form = new Formpage();
            Runnable callbackAction=new Runnable(){
                public void run(){
                    backToHomepage();
                }
            };
            stage.setScene(form.getformpagescene(callbackAction));
 
        });
        

        VBox root = new VBox(20, formBtn);

        homeScene = new Scene(root, 400, 300);

        stage.setScene(homeScene);
        stage.setTitle("Homepage");
        stage.show();
    }
    public void backToHomepage(){
        stage.setScene(homeScene);
    }
}