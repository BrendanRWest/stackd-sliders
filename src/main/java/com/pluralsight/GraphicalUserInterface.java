
package com.pluralsight;

import com.pluralsight.order.Order;

import com.pluralsight.order.*;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.scene.control.TextArea;

import java.awt.*;

public class GraphicalUserInterface extends Application {

    private Stage stage;
    private Order newOrder;
    private BorderPane orderLayout;
    private Label cartTotal;

    @Override
    public void start(Stage stage) {

        this.stage = stage;
        stage.setTitle("Stack'd Sliders");

        showHomeScreen();
        stage.show();
    }

    // Home screen
    private void showHomeScreen() {

        Label title = new Label("Welcome to Stack'd Sliders!");

        Button newOrderButton = new Button("New Order");
        Button exitButton = new Button("Exit");

        VBox root = new VBox(20);

        root.setAlignment(Pos.CENTER);
        root.setPadding(new Insets(30));

        root.getChildren().addAll(
                title,
                newOrderButton,
                exitButton
        );

        newOrderButton.setOnAction(event -> {
            newOrder = new Order();
            showOrderScreen();
        });

        exitButton.setOnAction(event -> {
            stage.close();
        });

        Scene scene = new Scene(root, 1200, 800);
        stage.setScene(scene);
    }

    // Order Screen
    private void showOrderScreen() {

        orderLayout = new BorderPane();
        orderLayout.setPadding(new Insets(20));

        // Header
        Label title = new Label("STACK'D SLIDERS");

        HBox header = new HBox(20);

        header.setAlignment(Pos.CENTER);
        header.setPadding(new Insets(20));

        header.getChildren().add(title);
        orderLayout.setTop(header);


        // Navigation

        Button burgersButton = new Button("Burgers");
        Button drinksButton = new Button("Drinks");
        Button sidesButton = new Button("Sides");

        burgersButton.setPrefWidth(150);
        drinksButton.setPrefWidth(150);
        sidesButton.setPrefWidth(150);

        VBox navigation = new VBox(15);

        navigation.setPadding(new Insets(20));

        navigation.getChildren().addAll(
                burgersButton,
                drinksButton,
                sidesButton
        );

        orderLayout.setLeft(navigation);


        // Cart

        Label cartTitle = new Label("Your Order");

        cartTotal = new Label("Total: $0.00");

        Button checkoutButton = new Button("Checkout");

        checkoutButton.setOnAction(event -> {
            checkoutMenu();
        });

        VBox cart = new VBox(15);

        cart.setPadding(new Insets(20));
        cart.setPrefWidth(250);

        cart.getChildren().addAll(
                cartTitle,
                cartTotal,
                checkoutButton
        );

        orderLayout.setRight(cart);


        // Footer

        Button cancelButton = new Button("Cancel Order");

        HBox footer = new HBox(15);

        footer.setAlignment(Pos.CENTER_LEFT);
        footer.setPadding(new Insets(20));

        footer.getChildren().add(cancelButton);

        orderLayout.setBottom(footer);

        burgersButton.setOnAction(event -> {
            showBurgerMenu();
        });

        drinksButton.setOnAction(event -> {
            showDrinkMenu();
        });

        sidesButton.setOnAction(event -> {
            showSideMenu();
        });

        cancelButton.setOnAction(event -> {
            newOrder = null;
            showHomeScreen();
        });

        showBurgerMenu();

        Scene scene = new Scene(orderLayout, 1200, 800);

        stage.setScene(scene);
    }

    private void checkoutMenu(){

        Label title = new Label("Your Receipt");

        TextArea orderSummary = new TextArea();
        orderSummary.setEditable(false);
        orderSummary.setText(newOrder.toString());

        GridPane order = new GridPane();

        order.setHgap(20);
        order.setVgap(20);
        order.setAlignment(Pos.CENTER);

        order.add(orderSummary, 0, 0);

        VBox content = new VBox(20);

        content.setAlignment(Pos.CENTER);
        content.setPadding(new Insets(20));

        content.getChildren().addAll(title, order);

        orderLayout.setCenter(content);
    }

    // Burgers
    private void showBurgerMenu() {

        Label title = new Label("Build Your Burger");

        Button single = new Button("Single");
        Button aDouble = new Button("Double");
        Button triple = new Button("Triple");

        single.setOnAction(event -> {
            bunMenu(1);
        });

        aDouble.setOnAction(event -> {
            bunMenu(2);
        });

        triple.setOnAction(event -> {
            bunMenu(3);
        });

        single.setPrefSize(180, 100);
        aDouble.setPrefSize(180, 100);
        triple.setPrefSize(180, 100);

        GridPane menu = new GridPane();

        menu.setHgap(20);
        menu.setVgap(20);
        menu.setAlignment(Pos.CENTER);

        menu.add(single, 0, 0);
        menu.add(aDouble, 1, 0);
        menu.add(triple, 0, 1);

        VBox content = new VBox(20);

        content.setAlignment(Pos.CENTER);
        content.setPadding(new Insets(20));

        content.getChildren().addAll(
                title,
                menu
        );

        orderLayout.setCenter(content);
    }

    private void bunMenu(int numOfSliders){

        Label title = new Label("Please select your bun type");

        Button kaiser = new Button("Kaiser");
        Button sesame = new Button("Sesame");
        Button potato = new Button("Potato");
        Button pretzel = new Button("Pretzel");
        Button glutenFree = new Button("Gluten Free");

        kaiser.setPrefSize(180, 100);
        sesame.setPrefSize(180, 100);
        potato.setPrefSize(180, 100);
        pretzel.setPrefSize(180, 100);
        glutenFree.setPrefSize(180, 100);

        kaiser.setOnAction(event -> {
            Burger newBurger = new Burger(numOfSliders, "Kaiser");
            proteinMenu(newBurger);
        });

        sesame.setOnAction(event -> {
            Burger newBurger = new Burger(numOfSliders, "Sesame");
            proteinMenu(newBurger);
        });

        potato.setOnAction(event -> {
            Burger newBurger = new Burger(numOfSliders, "Potato");
            proteinMenu(newBurger);
        });

        pretzel.setOnAction(event -> {
            Burger newBurger = new Burger(numOfSliders, "Pretzel");
            proteinMenu(newBurger);
        });

        glutenFree.setOnAction(event -> {
            Burger newBurger = new Burger(numOfSliders, "Gluten Free");
            proteinMenu(newBurger);
        });

        GridPane options = new GridPane();
        options.setAlignment(Pos.CENTER);
        options.setVgap(20);
        options.setHgap(20);

        options.add(kaiser, 0, 0);
        options.add(sesame, 1, 0);
        options.add(potato, 0, 1);
        options.add(pretzel, 1, 1);
        options.add(glutenFree, 0, 2);

        VBox content = new VBox(20);
        content.setAlignment(Pos.CENTER);
        content.setPadding(new Insets(20));

        content.getChildren().addAll(title, options);

        orderLayout.setCenter(content);
    }

    private void proteinMenu(Burger newBurger){

        Label title = new Label("Please select your protein");

        CheckBox beef = new CheckBox("Beef");
        CheckBox turkey = new CheckBox("Turkey");
        CheckBox chicken = new CheckBox("Grilled Chicken");
        CheckBox impossible = new CheckBox("Impossible");
        CheckBox veggie = new CheckBox("Veggie");

        Button next = new Button("Next");

        CheckBox beefExtra = new CheckBox("Extra");
        CheckBox turkeyExtra = new CheckBox("Extra");
        CheckBox chickenExtra = new CheckBox("Extra");
        CheckBox impossibleExtra = new CheckBox("Extra");
        CheckBox veggieExtra = new CheckBox("Extra");

        beefExtra.setDisable(true);
        turkeyExtra.setDisable(true);
        chickenExtra.setDisable(true);
        impossibleExtra.setDisable(true);
        veggieExtra.setDisable(true);

        beef.setOnAction(event -> {
            if(beef.isSelected()){
                beefExtra.setDisable(false);
                beefExtra.setSelected(false);
            }

            if(!beef.isSelected()){
                beefExtra.setDisable(true);
                beefExtra.setSelected(false);
            }
        });

        turkey.setOnAction(event -> {
            if(turkey.isSelected()){
                turkeyExtra.setDisable(false);
                turkeyExtra.setSelected(false);
            }

            if(!turkey.isSelected()){
                turkeyExtra.setDisable(true);
                turkeyExtra.setSelected(false);
            }
        });

        chicken.setOnAction(event -> {
            if(chicken.isSelected()){
                chickenExtra.setDisable(false);
                chickenExtra.setSelected(false);
            }

            if(!chicken.isSelected()){
                chickenExtra.setDisable(true);
                chickenExtra.setSelected(false);
            }
        });

        impossible.setOnAction(event -> {
            if(impossible.isSelected()){
                impossibleExtra.setDisable(false);
                impossibleExtra.setSelected(false);
            }

            if(!impossible.isSelected()){
                impossibleExtra.setDisable(true);
                impossibleExtra.setSelected(false);
            }
        });

        veggie.setOnAction(event -> {
            if(veggie.isSelected()){
                veggieExtra.setDisable(false);
                veggieExtra.setSelected(false);
            }

            if(!veggie.isSelected()){
                veggieExtra.setDisable(true);
                veggieExtra.setSelected(false);
            }
        });

        next.setOnAction(event -> {
            if(beef.isSelected()){
                Topping newTopping = new Protein("Beef", beefExtra.isSelected());
                newBurger.addTopping(newTopping);
            }
            if(turkey.isSelected()){
                Topping newTopping = new Protein("Turkey", turkeyExtra.isSelected());
                newBurger.addTopping(newTopping);
            }
            if(chicken.isSelected()){
                Topping newTopping = new Protein("Chicken Breast", chickenExtra.isSelected());
                newBurger.addTopping(newTopping);
            }
            if(impossible.isSelected()){
                Topping newTopping = new Protein("Impossible", impossibleExtra.isSelected());
                newBurger.addTopping(newTopping);
            }
            if(veggie.isSelected()){
                Topping newTopping = new Protein("Veggie", veggieExtra.isSelected());
                newBurger.addTopping(newTopping);
            }
            cheeseMenu(newBurger);

        });

        beef.setPrefWidth(120);
        turkey.setPrefWidth(120);
        chicken.setPrefWidth(120);
        impossible.setPrefWidth(120);
        veggie.setPrefWidth(120);

        beefExtra.setPrefWidth(120);
        turkeyExtra.setPrefWidth(120);
        chickenExtra.setPrefWidth(120);
        impossibleExtra.setPrefWidth(120);
        veggieExtra.setPrefWidth(120);

        GridPane options = new GridPane();
        options.setAlignment(Pos.CENTER);
        options.setVgap(10);

        options.add(beef, 0, 0);
        options.add(beefExtra, 1, 0);
        options.add(turkey, 0, 1);
        options.add(turkeyExtra, 1, 1);
        options.add(chicken, 0, 2);
        options.add(chickenExtra, 1, 2);
        options.add(impossible, 0, 3);
        options.add(impossibleExtra, 1, 3);
        options.add(veggie, 0, 4);
        options.add(veggieExtra, 1, 4);

        VBox content = new VBox(10);
        content.setAlignment(Pos.CENTER);
        content.setPadding(new Insets(20));

        content.getChildren().addAll(title, options, next);

        orderLayout.setCenter(content);


    }

    private void cheeseMenu(Burger newBurger){
        Label title = new Label("Would you like cheese?");

        CheckBox american = new CheckBox("American");
        CheckBox cheddar = new CheckBox("");
        CheckBox pepperjack = new CheckBox("Grilled Chicken");
        CheckBox provolone = new CheckBox("Impossible");
        CheckBox gouda = new CheckBox("Veggie");

        Button next = new Button("Next");

        CheckBox beefExtra = new CheckBox("Extra");
        CheckBox turkeyExtra = new CheckBox("Extra");
        CheckBox chickenExtra = new CheckBox("Extra");
        CheckBox impossibleExtra = new CheckBox("Extra");
        CheckBox veggieExtra = new CheckBox("Extra");

        beefExtra.setDisable(true);
        turkeyExtra.setDisable(true);
        chickenExtra.setDisable(true);
        impossibleExtra.setDisable(true);
        veggieExtra.setDisable(true);

        beef.setOnAction(event -> {
            if(beef.isSelected()){
                beefExtra.setDisable(false);
                beefExtra.setSelected(false);
            }

            if(!beef.isSelected()){
                beefExtra.setDisable(true);
                beefExtra.setSelected(false);
            }
        });

        turkey.setOnAction(event -> {
            if(turkey.isSelected()){
                turkeyExtra.setDisable(false);
                turkeyExtra.setSelected(false);
            }

            if(!turkey.isSelected()){
                turkeyExtra.setDisable(true);
                turkeyExtra.setSelected(false);
            }
        });

        chicken.setOnAction(event -> {
            if(chicken.isSelected()){
                chickenExtra.setDisable(false);
                chickenExtra.setSelected(false);
            }

            if(!chicken.isSelected()){
                chickenExtra.setDisable(true);
                chickenExtra.setSelected(false);
            }
        });

        impossible.setOnAction(event -> {
            if(impossible.isSelected()){
                impossibleExtra.setDisable(false);
                impossibleExtra.setSelected(false);
            }

            if(!impossible.isSelected()){
                impossibleExtra.setDisable(true);
                impossibleExtra.setSelected(false);
            }
        });

        veggie.setOnAction(event -> {
            if(veggie.isSelected()){
                veggieExtra.setDisable(false);
                veggieExtra.setSelected(false);
            }

            if(!veggie.isSelected()){
                veggieExtra.setDisable(true);
                veggieExtra.setSelected(false);
            }
        });

        next.setOnAction(event -> {
            if(beef.isSelected()){
                Topping newTopping = new Protein("Beef", beefExtra.isSelected());
                newBurger.addTopping(newTopping);
            }
            if(turkey.isSelected()){
                Topping newTopping = new Protein("Turkey", turkeyExtra.isSelected());
                newBurger.addTopping(newTopping);
            }
            if(chicken.isSelected()){
                Topping newTopping = new Protein("Chicken Breast", chickenExtra.isSelected());
                newBurger.addTopping(newTopping);
            }
            if(impossible.isSelected()){
                Topping newTopping = new Protein("Impossible", impossibleExtra.isSelected());
                newBurger.addTopping(newTopping);
            }
            if(veggie.isSelected()){
                Topping newTopping = new Protein("Veggie", veggieExtra.isSelected());
                newBurger.addTopping(newTopping);
            }
            cheeseMenu(newBurger);

        });

        beef.setPrefWidth(120);
        turkey.setPrefWidth(120);
        chicken.setPrefWidth(120);
        impossible.setPrefWidth(120);
        veggie.setPrefWidth(120);

        beefExtra.setPrefWidth(120);
        turkeyExtra.setPrefWidth(120);
        chickenExtra.setPrefWidth(120);
        impossibleExtra.setPrefWidth(120);
        veggieExtra.setPrefWidth(120);

        GridPane options = new GridPane();
        options.setAlignment(Pos.CENTER);
        options.setVgap(10);

        options.add(beef, 0, 0);
        options.add(beefExtra, 1, 0);
        options.add(turkey, 0, 1);
        options.add(turkeyExtra, 1, 1);
        options.add(chicken, 0, 2);
        options.add(chickenExtra, 1, 2);
        options.add(impossible, 0, 3);
        options.add(impossibleExtra, 1, 3);
        options.add(veggie, 0, 4);
        options.add(veggieExtra, 1, 4);

        VBox content = new VBox(10);
        content.setAlignment(Pos.CENTER);
        content.setPadding(new Insets(20));

        content.getChildren().addAll(title, options, next);

        orderLayout.setCenter(content);
    }

    // Drinks
    private void showDrinkMenu() {

        Label title = new Label("Choose Your Drink");

        Button soda = new Button("Soda");
        Button icedTea = new Button("Iced Tea");
        Button lemonade = new Button("Lemonade");
        Button beer = new Button("Beer");
        Button cocktail = new Button("Cocktail");

        soda.setOnAction(event -> {
            drinkSizeMenu("Soda");
        });

        icedTea.setOnAction(event -> {
            drinkSizeMenu("Iced Tea");
        });

        lemonade.setOnAction(event -> {
            drinkSizeMenu("Lemonade");
        });

        beer.setOnAction(event -> {
            drinkSizeMenu("Beer");
        });

        cocktail.setOnAction(event -> {
            drinkSizeMenu("Cocktail");
        });

        soda.setPrefSize(180, 100);
        icedTea.setPrefSize(180, 100);
        lemonade.setPrefSize(180, 100);
        beer.setPrefSize(180, 100);
        cocktail.setPrefSize(180, 100);

        GridPane menu = new GridPane();

        menu.setHgap(20);
        menu.setVgap(20);
        menu.setAlignment(Pos.CENTER);

        menu.add(soda, 0, 0);
        menu.add(icedTea, 1, 0);
        menu.add(lemonade, 0, 1);
        menu.add(beer, 1, 1);
        menu.add(cocktail, 0, 2);

        VBox content = new VBox(20);

        content.setAlignment(Pos.CENTER);
        content.setPadding(new Insets(20));

        content.getChildren().addAll(title, menu);

        orderLayout.setCenter(content);
    }

    private void drinkSizeMenu(String type){

        Label title = new Label("Please select the size you want");

        Button small = new Button("Small (12 oz)");
        Button medium = new Button("Medium (16 oz)");
        Button large = new Button("Large (24 oz)");

        small.setOnAction(event -> {
            Drink newDrink = new Drink("Small", type);
            newOrder.addItem(newDrink);
            updateCart();
            showBurgerMenu();
        });

        medium.setOnAction(event -> {
            Drink newDrink = new Drink("Medium", type);
            newOrder.addItem(newDrink);
            updateCart();
            showBurgerMenu();
        });

        large.setOnAction(event -> {
            Drink newDrink = new Drink("Large", type);
            newOrder.addItem(newDrink);
            updateCart();
            showBurgerMenu();
        });



        small.setPrefSize(180, 100);
        medium.setPrefSize(180, 100);
        large.setPrefSize(180, 100);

        GridPane options = new GridPane();
        options.setHgap(20);
        options.setVgap(20);
        options.setAlignment(Pos.CENTER);

        options.add(small, 0, 0);
        options.add(medium, 1, 0);
        options.add(large, 0, 1);

        VBox content = new VBox(20);

        content.setAlignment(Pos.CENTER);
        content.setPadding(new Insets(20));

        content.getChildren().addAll(title, options);

        orderLayout.setCenter(content);


    }

    // Sides
    private void showSideMenu() {

        Label title = new Label("Choose Your Side");

        Button regFries = new Button("Regular Fries");
        Button curlyFries = new Button("Curly Fries");
        Button taterTots = new Button("Tater Tots");
        Button onionRings = new Button("Onion Rings");
        Button pubChips = new Button("Pub Chips");

        regFries.setPrefSize(180, 100);
        curlyFries.setPrefSize(180, 100);
        taterTots.setPrefSize(180, 100);
        onionRings.setPrefSize(180, 100);
        pubChips.setPrefSize(180, 100);

        regFries.setOnAction(event -> {
            Side newSide = new Side("Regular Fries");
            newOrder.addItem(newSide);
            updateCart();
            showBurgerMenu();
        });

        curlyFries.setOnAction(event -> {
            Side newSide = new Side("Curly Fries");
            newOrder.addItem(newSide);
            updateCart();
            showBurgerMenu();
        });

        taterTots.setOnAction(event -> {
            Side newSide = new Side("Tater Tots");
            newOrder.addItem(newSide);
            updateCart();
            showBurgerMenu();
        });

        onionRings.setOnAction(event -> {
            Side newSide = new Side("Onion Rings");
            newOrder.addItem(newSide);
            updateCart();
            showBurgerMenu();
        });

        pubChips.setOnAction(event -> {
            Side newSide = new Side("Pub Chips");
            newOrder.addItem(newSide);
            updateCart();
            showBurgerMenu();
        });

        GridPane menu = new GridPane();

        menu.setHgap(20);
        menu.setVgap(20);
        menu.setAlignment(Pos.CENTER);

        menu.add(regFries, 0, 0);
        menu.add(curlyFries, 1, 0);
        menu.add(taterTots, 0, 1);
        menu.add(onionRings, 1, 1);
        menu.add(pubChips, 0, 2);

        VBox content = new VBox(20);

        content.setAlignment(Pos.CENTER);
        content.setPadding(new Insets(20));

        content.getChildren().addAll(title, menu);

        orderLayout.setCenter(content);
    }

    // Update cart
    private void updateCart() {

        cartTotal.setText(
                String.format("Total: $%.2f", newOrder.getTotal())
        );
    }

    // Main
    public static void main(String[] args) {
        launch(args);
    }
}
