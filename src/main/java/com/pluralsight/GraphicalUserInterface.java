package com.pluralsight;

import com.pluralsight.order.Order;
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

        Label orderLabel = new Label("Place an order:");

        Button newOrderButton = new Button("New Order");
        Button exitButton = new Button("Exit");
        Button viewMenu = new Button("Menu");

        VBox root = new VBox(30);

        root.setAlignment(Pos.CENTER);
        root.setPadding(new Insets(30));

        root.getChildren().addAll(
                welcomeLabel,
                orderLabel,
                newOrderButton,
                exitButton,
                viewMenu
        );

        newOrderButton.setOnAction(event -> {
            welcomeLabel.setText("Your new order has started!");
            Order order = new Order();
        });

        exitButton.setOnAction(event -> {
            stage.close();
        });

        viewMenu.setOnAction(event -> {
            welcomeLabel.setText("What would you like?");
        });

        Scene scene = new Scene(root, 1200, 800);

        stage.setTitle("Stack'd Sliders");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}