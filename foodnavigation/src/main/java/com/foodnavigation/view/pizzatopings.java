package com.foodnavigation.view;


import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.VBox;

public class pizzatopings {

    public Scene getpizzatopingsscene(Runnable callBackAction){
    Button backtoformButton=new Button("Back");   
    backtoformButton.setOnAction(e->{
        callBackAction.run();

    }); 
    VBox vb =new VBox(backtoformButton);
    return new Scene(vb);

    }

}
