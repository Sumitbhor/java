package com.foodnavigation.view;



import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.VBox;

public class Formpage {
    private Scene scene;
    public Scene getformpagescene(Runnable callBackAction) {

        Button homeBtn = new Button("Back To Homepage");
        homeBtn.setOnAction(e->{
            callBackAction.run();
        });
        
        Button pizzaButton=new Button("View Toppings");
        pizzaButton.setOnAction(e->{
                pizzatopings pizza = new pizzatopings();
                Runnable callbackAction=new Runnable(){
                    @Override
                    public void run(){
                        backToFormpage();
                }

            };

            Homepage.stage.setScene(pizza.getpizzatopingsscene(callbackAction));
        });
        

        VBox root = new VBox(20, homeBtn,pizzaButton);
        Scene formScene =new Scene(root);
        scene=formScene;
        return formScene;


    }
    public void backToFormpage(){
        Homepage.stage.setScene(scene);
    }
}