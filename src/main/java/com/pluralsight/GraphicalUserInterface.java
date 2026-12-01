package com.pluralsight;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class GraphicalUserInterface extends Application {

    @Override
    public void start(Stage stage) {

        Label welcomeLabel =
                new Label("Welcome to Stack'd Sliders!");

        Button newOrderButton = new Button("New Order");
        Button exitButton = new Button("Exit");

        VBox root = new VBox(15);

        root.setAlignment(Pos.CENTER);
        root.setPadding(new Insets(30));

        root.getChildren().addAll(
                welcomeLabel,
                newOrderButton,
                exitButton
        );

        newOrderButton.setOnAction(event -> {
            welcomeLabel.setText("Your new order has started!");
        });

        exitButton.setOnAction(event -> {
            stage.close();
        });

        Scene scene = new Scene(root, 1000, 700);

        stage.setTitle("Stack'd Sliders");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}