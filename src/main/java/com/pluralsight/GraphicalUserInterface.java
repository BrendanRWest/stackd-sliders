
package com.pluralsight;

import com.pluralsight.order.Order;

import com.pluralsight.order.*;
import com.pluralsight.order.toppings.*;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Priority;

public class GraphicalUserInterface extends Application {

    private Stage stage;
    private Order newOrder;
    private BorderPane orderLayout;
    private Label cartTotal;
    private VBox cartItems;
    private Button checkoutButton;
    private int orderNumber = 1;

    @Override
    public void start(Stage stage) {

        this.stage = stage;
        stage.setTitle("Stack'd Sliders");

        showHomeScreen();
        stage.show();
    }

    // Home screen
    private void showHomeScreen() {

        Label city = new Label("PITTSBURGH, PENNSYLVANIA");
        city.getStyleClass().add("home-city");

        Label title = new Label("STACK'D SLIDERS");
        title.getStyleClass().add("home-title");

        Label slogan = new Label("There's A New King, And It's You");
        slogan.getStyleClass().add("home-slogan");

        Label description = new Label("You Rule!");

        Button newOrderButton = new Button("Start Your Order");
        Button exitButton = new Button("Exit");

        newOrderButton.setPrefSize(260, 55);
        exitButton.setPrefSize(260, 45);

        newOrderButton.getStyleClass().add("confirm-button");

        newOrderButton.setOnAction(event -> {
            newOrder = new Order();
            showOrderScreen();
        });

        exitButton.setOnAction(event -> {
            stage.close();
        });

        VBox welcome = new VBox(20);

        welcome.setAlignment(Pos.CENTER_LEFT);
        welcome.setPadding(new Insets(40));

        welcome.getChildren().addAll(
                city,
                title,
                slogan,
                description,
                newOrderButton,
                exitButton
        );

        Image image = new Image(
                getClass().getResource("/images/triple.jpg")
                        .toExternalForm()
        );

        ImageView hero = new ImageView(image);

        hero.setFitWidth(500);
        hero.setFitHeight(550);
        hero.setPreserveRatio(true);
        hero.setSmooth(true);

        HBox main = new HBox(40, welcome, hero);
        main.setAlignment(Pos.CENTER);

        Label footer = new Label(
                "CUSTOM BURGERS  |  SIGNATURE SLIDERS  |  DRINKS  |  SIDES"
        );

        footer.getStyleClass().add("home-footer");
        footer.setMaxWidth(Double.MAX_VALUE);
        footer.setAlignment(Pos.CENTER);

        BorderPane root = new BorderPane();

        root.setCenter(main);
        root.setBottom(footer);

        Scene scene = new Scene(root, 1200, 800);

        scene.getStylesheets().add(
                getClass().getResource("/styles.css").toExternalForm()
        );

        stage.setScene(scene);
    }

    // Order Screen
    private void showOrderScreen() {

        orderLayout = new BorderPane();
        orderLayout.setPadding(new Insets(20));

        // Header
        Label title = new Label("STACK'D SLIDERS");
        title.getStyleClass().add("brand-title");

        HBox header = new HBox(20);

        header.setAlignment(Pos.CENTER);
        header.setPadding(new Insets(20));

        header.getChildren().add(title);
        orderLayout.setTop(header);


        // Navigation

        Button burgersButton = new Button("Custom Burgers");
        Button signatureButton = new Button("Signature Burgers");
        Button drinksButton = new Button("Drinks");
        Button sidesButton = new Button("Sides");

        burgersButton.setPrefSize(190, 50);
        drinksButton.setPrefSize(190, 50);
        sidesButton.setPrefSize(190, 50);
        signatureButton.setPrefSize(190, 50);

        VBox navigation = new VBox(15);

        navigation.setPadding(new Insets(20));

        navigation.getChildren().addAll(
                burgersButton,
                signatureButton,
                drinksButton,
                sidesButton
        );

        orderLayout.setLeft(navigation);


        // Cart

        Label cartTitle = new Label("Your Order");

        cartTotal = new Label("Total: $0.00");

        checkoutButton = new Button("Checkout");

        checkoutButton.setOnAction(event -> {
            checkoutMenu();
        });

        cartItems = new VBox(10);

        ScrollPane cartScroll = new ScrollPane(cartItems);

        cartScroll.setFitToWidth(true);
        cartScroll.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);

        VBox.setVgrow(cartScroll, Priority.ALWAYS);

        VBox cart = new VBox(15);

        cart.setPadding(new Insets(20));
        cart.setPrefWidth(290);

        cart.getChildren().addAll(
                cartTitle,
                cartScroll,
                cartTotal,
                checkoutButton
        );

        cartTitle.getStyleClass().add("cart-title");
        cartTotal.getStyleClass().add("cart-total");
        cartScroll.getStyleClass().add("cart-scroll");

        checkoutButton.getStyleClass().add("confirm-button");
        checkoutButton.setMaxWidth(Double.MAX_VALUE);

        updateCart();
        orderLayout.setRight(cart);


        // Footer

        Button cancelButton = new Button("Cancel Order");
        cancelButton.getStyleClass().add("cancel-button");

        HBox footer = new HBox(15);

        footer.setAlignment(Pos.CENTER_LEFT);
        footer.setPadding(new Insets(20));

        footer.getChildren().add(cancelButton);

        orderLayout.setBottom(footer);

        burgersButton.setOnAction(event -> {
            showBurgerMenu();
        });

        signatureButton.setOnAction(event -> {
            showSignatureMenu();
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

        header.getStyleClass().add("header");
        navigation.getStyleClass().add("navigation");
        cart.getStyleClass().add("cart");
        footer.getStyleClass().add("footer");

        showBurgerMenu();

        Scene scene = new Scene(orderLayout, 1200, 800);

        scene.getStylesheets().add(
                getClass().getResource("/styles.css").toExternalForm()
        );

        stage.setScene(scene);
    }

    private void showSignatureMenu() {

        Label title = new Label("Signature Burgers");
        title.getStyleClass().add("title");

        Button beef = new Button("Signature Beef");
        Button turkey = new Button("Signature Turkey");
        Button chicken = new Button("Signature Chicken");

        beef.setPrefSize(180, 100);
        turkey.setPrefSize(180, 100);
        chicken.setPrefSize(180, 100);

        Label beefName = new Label("Beefington");

        Label beefPrice = new Label(
                String.format(
                        "Starting at $%.2f",
                        new SignatureBurger(1, "Kaiser", "Beef")
                                .getPrice()
                )
        );

        Image beefImage = new Image(
                getClass().getResource("/images/signature-beef.jpg")
                        .toExternalForm()
        );

        ImageView beefView = new ImageView(beefImage);

        beefView.setFitWidth(160);
        beefView.setFitHeight(120);
        beefView.setPreserveRatio(true);
        beefView.setSmooth(true);

        beef.setText("Choose Size");
        beef.setPrefSize(160, 40);

        VBox beefCard = new VBox(12);

        beefCard.setAlignment(Pos.CENTER);

        beefCard.getChildren().addAll(
                beefView,
                beefName,
                beefPrice,
                beef
        );

        beefCard.getStyleClass().add("product-card");
        beefName.getStyleClass().add("product-name");
        beefPrice.getStyleClass().add("product-price");

        Label turkeyName = new Label("Turkington");

        Label turkeyPrice = new Label(
                String.format(
                        "Starting at $%.2f",
                        new SignatureBurger(1, "Kaiser", "Turkey")
                                .getPrice()
                )
        );

        Image turkeyImage = new Image(
                getClass().getResource("/images/signature-turkey.jpg")
                        .toExternalForm()
        );

        ImageView turkeyView = new ImageView(turkeyImage);

        turkeyView.setFitWidth(160);
        turkeyView.setFitHeight(120);
        turkeyView.setPreserveRatio(true);
        turkeyView.setSmooth(true);

        turkey.setText("Choose Size");
        turkey.setPrefSize(160, 40);

        VBox turkeyCard = new VBox(12);

        turkeyCard.setAlignment(Pos.CENTER);

        turkeyCard.getChildren().addAll(
                turkeyView,
                turkeyName,
                turkeyPrice,
                turkey
        );

        turkeyCard.getStyleClass().add("product-card");
        turkeyName.getStyleClass().add("product-name");
        turkeyPrice.getStyleClass().add("product-price");

        Label chickenName = new Label("Chickington");

        Label chickenPrice = new Label(
                String.format(
                        "Starting at $%.2f",
                        new SignatureBurger(1, "Kaiser", "Grilled Chicken")
                                .getPrice()
                )
        );

        Image chickenImage = new Image(
                getClass().getResource("/images/signature-chicken.jpg")
                        .toExternalForm()
        );

        ImageView chickenView = new ImageView(chickenImage);

        chickenView.setFitWidth(160);
        chickenView.setFitHeight(120);
        chickenView.setPreserveRatio(true);
        chickenView.setSmooth(true);

        chicken.setText("Choose Size");
        chicken.setPrefSize(160, 40);

        VBox chickenCard = new VBox(12);

        chickenCard.setAlignment(Pos.CENTER);

        chickenCard.getChildren().addAll(
                chickenView,
                chickenName,
                chickenPrice,
                chicken
        );

        chickenCard.getStyleClass().add("product-card");
        chickenName.getStyleClass().add("product-name");
        chickenPrice.getStyleClass().add("product-price");

        beef.setOnAction(event -> {
            signatureSizeMenu("Beef");
        });

        turkey.setOnAction(event -> {
            signatureSizeMenu("Turkey");
        });

        chicken.setOnAction(event -> {
            signatureSizeMenu("Grilled Chicken");
        });

        GridPane menu = new GridPane();
        menu.setHgap(20);
        menu.setVgap(20);
        menu.setAlignment(Pos.CENTER);

        menu.add(beefCard, 0, 0);
        menu.add(turkeyCard, 1, 0);
        menu.add(chickenCard, 0, 1);

        VBox content = new VBox(20);
        content.setAlignment(Pos.CENTER);
        content.setPadding(new Insets(20));

        content.getChildren().addAll(title, menu);

        orderLayout.setCenter(content);
    }

    private void signatureCustomizationMenu(Burger burger) {

        Label title = new Label("Customize Your Signature");
        title.getStyleClass().add("title");

        VBox ingredients = new VBox(10);

        for (int i = 0; i < burger.getToppings().size(); i++) {

            int index = i;

            Label ingredient = new Label(
                    burger.getToppings().get(i).toString()
            );

            Button remove = new Button("Remove");
            remove.getStyleClass().add("remove-button");

            remove.setOnAction(event -> {
                burger.removeTopping(index);
                signatureCustomizationMenu(burger);
            });

            HBox row = new HBox(20, ingredient, remove);
            row.setAlignment(Pos.CENTER);

            ingredients.getChildren().add(row);
        }

        Label price = new Label(
                String.format("Burger Price: $%.2f", burger.getPrice())
        );

        price.getStyleClass().add("burger-price");

        Button add = new Button("Add Ingredients");
        Button finish = new Button("Finish Customizing");

        finish.getStyleClass().add("confirm-button");

        add.setOnAction(event -> {
            proteinMenu(burger);
        });

        finish.setOnAction(event -> {
            wellDoneMenu(burger);
        });

        VBox content = new VBox(
                20, title, ingredients, price, add, finish
        );

        content.setAlignment(Pos.CENTER);
        content.setPadding(new Insets(20));

        ScrollPane scroll = new ScrollPane(content);
        scroll.setFitToWidth(true);
        scroll.getStyleClass().add("cart-scroll");

        orderLayout.setCenter(scroll);
    }

    private void signatureSizeMenu(String protein) {

        Label title = new Label("Choose Your Size");
        title.getStyleClass().add("title");

        Button single = new Button("Single");
        Button aDouble = new Button("Double");
        Button triple = new Button("Triple");

        single.setPrefSize(180, 100);
        aDouble.setPrefSize(180, 100);
        triple.setPrefSize(180, 100);

        single.setOnAction(event -> {
            bunMenu(1, protein);
        });

        aDouble.setOnAction(event -> {
            bunMenu(2, protein);
        });

        triple.setOnAction(event -> {
            bunMenu(3, protein);
        });

        GridPane options = new GridPane();
        options.setHgap(20);
        options.setVgap(20);
        options.setAlignment(Pos.CENTER);

        options.add(single, 0, 0);
        options.add(aDouble, 1, 0);
        options.add(triple, 0, 1);

        VBox content = new VBox(20);
        content.setAlignment(Pos.CENTER);
        content.setPadding(new Insets(20));

        content.getChildren().addAll(title, options);

        orderLayout.setCenter(content);
    }

    private void checkoutMenu(){

        Label title = new Label("Your Receipt");
        title.getStyleClass().add("title");

        Button confirm = new Button("Place Order");
        Button back = new Button("Add Another Item");

        confirm.getStyleClass().add("confirm-button");

        confirm.setPrefWidth(200);
        back.setPrefWidth(200);

        back.setOnAction(event -> {
            showBurgerMenu();
        });

        confirm.setOnAction(event -> {
            if (newOrder.isEmpty()) {
                showBurgerMenu();
                return;
            }

            ReceiptManager.createReceipt(newOrder);

            Alert alert = new Alert(Alert.AlertType.INFORMATION);

            alert.setTitle("Order Successful");
            alert.setHeaderText("Order #" + orderNumber);
            alert.setContentText(
                    "Your order is being prepared"
            );
            orderNumber += 1;

            alert.showAndWait();

            newOrder = null;
            showHomeScreen();
        });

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

        content.getChildren().addAll(title, order, confirm, back);

        orderLayout.setCenter(content);
    }

    // Burgers
    private void showBurgerMenu() {

        Label title = new Label("Build Your Burger");
        title.getStyleClass().add("title");
        Label burgerPrice = new Label("Burger Price: $0.00");
        burgerPrice.getStyleClass().add("burger-price");

        Label singleName = new Label("The Single");
        Label singlePrice = new Label("Starting at $4.50");
        Button single = new Button("Build Yours");

        Image singleImage = new Image(
                getClass().getResource("/images/single.jpg")
                        .toExternalForm()
        );
        ImageView singleView = new ImageView(singleImage);
        singleView.setFitWidth(160);
        singleView.setFitHeight(120);
        singleView.setPreserveRatio(true);
        singleView.setSmooth(true);

        Label doubleName = new Label("The Double");
        Label doublePrice = new Label("Starting at $7.50");
        Button aDouble = new Button("Build Yours");

        Image doubleImage = new Image(
                getClass().getResource("/images/double.jpg")
                        .toExternalForm()
        );
        ImageView doubleView = new ImageView(doubleImage);
        doubleView.setFitWidth(160);
        doubleView.setFitHeight(120);
        doubleView.setPreserveRatio(true);
        doubleView.setSmooth(true);

        Label tripleName = new Label("The Triple");
        Label triplePrice = new Label("Starting at $9.50");
        Button triple = new Button("Build Yours");

        Image tripleImage = new Image(
                getClass().getResource("/images/triple.jpg")
                        .toExternalForm()
        );
        ImageView tripleView = new ImageView(tripleImage);
        tripleView.setFitWidth(160);
        tripleView.setFitHeight(120);
        tripleView.setPreserveRatio(true);
        tripleView.setSmooth(true);

        single.setOnAction(event -> {
            bunMenu(1);
        });

        aDouble.setOnAction(event -> {
            bunMenu(2);
        });

        triple.setOnAction(event -> {
            bunMenu(3);
        });

        VBox singleCard = new VBox(12);
        singleCard.setAlignment(Pos.CENTER);
        singleCard.getChildren().addAll(
                singleView,
                singleName,
                singlePrice,
                single
        );
        singleCard.getStyleClass().add("product-card");
        singleName.getStyleClass().add("product-name");
        singlePrice.getStyleClass().add("product-price");

        VBox doubleCard = new VBox(12);
        doubleCard.setAlignment(Pos.CENTER);
        doubleCard.getChildren().addAll(
                doubleView,
                doubleName,
                doublePrice,
                aDouble
        );
        doubleCard.getStyleClass().add("product-card");
        doubleName.getStyleClass().add("product-name");
        doublePrice.getStyleClass().add("product-price");

        VBox tripleCard = new VBox(12);
        tripleCard.setAlignment(Pos.CENTER);
        tripleCard.getChildren().addAll(
                tripleView,
                tripleName,
                triplePrice,
                triple
        );
        tripleCard.getStyleClass().add("product-card");
        tripleName.getStyleClass().add("product-name");
        triplePrice.getStyleClass().add("product-price");

        GridPane menu = new GridPane();

        menu.setHgap(20);
        menu.setVgap(20);
        menu.setAlignment(Pos.CENTER);

        menu.add(singleCard, 0, 0);
        menu.add(doubleCard, 1, 0);
        menu.add(tripleCard, 0, 1);

        VBox content = new VBox(20);

        content.setAlignment(Pos.CENTER);
        content.setPadding(new Insets(20));

        content.getChildren().addAll(
                title, menu, burgerPrice
        );

        orderLayout.setCenter(content);
    }

    private void bunMenu(int numOfSliders) {
        bunMenu(numOfSliders, null);
    }

    private void bunMenu(int numOfSliders, String protein){

        Label title = new Label("Please select your bun type");
        title.getStyleClass().add("title");

        Label burgerPrice = new Label("");
        burgerPrice.getStyleClass().add("burger-price");

        Burger previewBurger;
        if (protein == null) {
            previewBurger = new Burger(numOfSliders, "Kaiser");
        } else {
            previewBurger = new SignatureBurger(
                    numOfSliders, "Kaiser", protein
            );
        }
        burgerPrice.setText(
                String.format(
                        "Burger Price: $%.2f",
                        previewBurger.getPrice()
                )
        );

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
            if (protein == null) {
                Burger newBurger = new Burger(
                        numOfSliders, "Kaiser"
                );
                proteinMenu(newBurger);
            } else {
                Burger newBurger = new SignatureBurger(
                        numOfSliders, "Kaiser", protein
                );
                signatureCustomizationMenu(newBurger);
            }
        });

        sesame.setOnAction(event -> {
            if (protein == null) {
                Burger newBurger = new Burger(
                        numOfSliders, "Sesame"
                );
                proteinMenu(newBurger);
            } else {
                Burger newBurger = new SignatureBurger(
                        numOfSliders, "Sesame", protein
                );
                signatureCustomizationMenu(newBurger);
            }
        });

        potato.setOnAction(event -> {
            if (protein == null) {
                Burger newBurger = new Burger(
                        numOfSliders, "Potato"
                );
                proteinMenu(newBurger);
            } else {
                Burger newBurger = new SignatureBurger(
                        numOfSliders, "Potato", protein
                );
                signatureCustomizationMenu(newBurger);
            }
        });

        pretzel.setOnAction(event -> {
            if (protein == null) {
                Burger newBurger = new Burger(
                        numOfSliders, "Pretzel"
                );
                proteinMenu(newBurger);
            } else {
                Burger newBurger = new SignatureBurger(
                        numOfSliders, "Pretzel", protein
                );
                signatureCustomizationMenu(newBurger);
            }
        });

        glutenFree.setOnAction(event -> {
            if (protein == null) {
                Burger newBurger = new Burger(
                        numOfSliders, "Gluten Free"
                );
                proteinMenu(newBurger);
            } else {
                Burger newBurger = new SignatureBurger(
                        numOfSliders, "Gluten Free", protein
                );
                signatureCustomizationMenu(newBurger);
            }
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

        content.getChildren().addAll(title, options, burgerPrice);

        orderLayout.setCenter(content);
    }

    private void proteinMenu(Burger newBurger){

        Label title = new Label("Please select your protein");
        title.getStyleClass().add("title");

        Label burgerPrice = new Label("Burger Price: " +
                "$" + newBurger.getPrice().setScale(2));

        burgerPrice.getStyleClass().add("burger-price");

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
            beefExtra.setDisable(!beef.isSelected());

            if (!beef.isSelected()) {
                beefExtra.setSelected(false);
            }
        });

        turkey.setOnAction(event -> {
            turkeyExtra.setDisable(!turkey.isSelected());

            if (!turkey.isSelected()) {
                turkeyExtra.setSelected(false);
            }
        });

        chicken.setOnAction(event -> {
            chickenExtra.setDisable(!chicken.isSelected());

            if (!chicken.isSelected()) {
                chickenExtra.setSelected(false);
            }
        });

        impossible.setOnAction(event -> {
            impossibleExtra.setDisable(!impossible.isSelected());

            if (!impossible.isSelected()) {
                impossibleExtra.setSelected(false);
            }
        });

        veggie.setOnAction(event -> {
            veggieExtra.setDisable(!veggie.isSelected());

            if (!veggie.isSelected()) {
                veggieExtra.setSelected(false);
            }
        });

        next.setOnAction(event -> {
            if (beef.isSelected()) {
                newBurger.addTopping(new Protein("Beef", beefExtra.isSelected()));
            }

            if (turkey.isSelected()) {
                newBurger.addTopping(new Protein("Turkey", turkeyExtra.isSelected()));
            }

            if (chicken.isSelected()) {
                newBurger.addTopping(new Protein("Grilled Chicken", chickenExtra.isSelected()));
            }

            if (impossible.isSelected()) {
                newBurger.addTopping(new Protein("Impossible", impossibleExtra.isSelected()));
            }

            if (veggie.isSelected()) {
                newBurger.addTopping(new Protein("Veggie", veggieExtra.isSelected()));
            }

            cheeseMenu(newBurger);
        });

        if (!(newBurger instanceof SignatureBurger)) {

            next.disableProperty().bind(
                    beef.selectedProperty()
                            .or(turkey.selectedProperty())
                            .or(chicken.selectedProperty())
                            .or(impossible.selectedProperty())
                            .or(veggie.selectedProperty())
                            .not()
            );
        }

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

        content.getChildren().addAll(title, options, next, burgerPrice);

        orderLayout.setCenter(content);


    }

    private void cheeseMenu(Burger newBurger){
        Label title = new Label("Would you like cheese?");
        title.getStyleClass().add("title");

        Label burgerPrice = new Label("Burger Price: " +
                "$" + newBurger.getPrice().setScale(2));

        burgerPrice.getStyleClass().add("burger-price");

        CheckBox american = new CheckBox("American");
        CheckBox cheddar = new CheckBox("Cheddar");
        CheckBox pepperjack = new CheckBox("Pepperjack");
        CheckBox provolone = new CheckBox("Provolone");
        CheckBox gouda = new CheckBox("Gouda");

        Button next = new Button("Next");

        CheckBox americanExtra = new CheckBox("Extra");
        CheckBox cheddarExtra = new CheckBox("Extra");
        CheckBox pepperjackExtra = new CheckBox("Extra");
        CheckBox provoloneExtra = new CheckBox("Extra");
        CheckBox goudaExtra = new CheckBox("Extra");

        americanExtra.setDisable(true);
        cheddarExtra.setDisable(true);
        pepperjackExtra.setDisable(true);
        provoloneExtra.setDisable(true);
        goudaExtra.setDisable(true);

        american.setOnAction(event -> {
            americanExtra.setDisable(!american.isSelected());

            if (!american.isSelected()) {
                americanExtra.setSelected(false);
            }
        });

        cheddar.setOnAction(event -> {
            cheddarExtra.setDisable(!cheddar.isSelected());

            if (!cheddar.isSelected()) {
                cheddarExtra.setSelected(false);
            }
        });

        pepperjack.setOnAction(event -> {
            pepperjackExtra.setDisable(!pepperjack.isSelected());

            if (!pepperjack.isSelected()) {
                pepperjackExtra.setSelected(false);
            }
        });

        provolone.setOnAction(event -> {
            provoloneExtra.setDisable(!provolone.isSelected());

            if (!provolone.isSelected()) {
                provoloneExtra.setSelected(false);
            }
        });

        gouda.setOnAction(event -> {
            goudaExtra.setDisable(!gouda.isSelected());

            if (!gouda.isSelected()) {
                goudaExtra.setSelected(false);
            }
        });

        next.setOnAction(event -> {
            if (american.isSelected()) {
                newBurger.addTopping(new Cheese("American", americanExtra.isSelected()));
            }
            if (cheddar.isSelected()) {
                newBurger.addTopping(new Cheese("Cheddar", cheddarExtra.isSelected()));
            }

            if (pepperjack.isSelected()) {
                newBurger.addTopping(new Cheese("Pepperjack", pepperjackExtra.isSelected()));
            }

            if (provolone.isSelected()) {
                newBurger.addTopping(new Cheese("Provolone", provoloneExtra.isSelected()));
            }

            if (gouda.isSelected()) {
                newBurger.addTopping(new Cheese("Gouda", goudaExtra.isSelected()));
            }
            regularToppingMenu(newBurger);
        });

        american.setPrefWidth(120);
        cheddar.setPrefWidth(120);
        pepperjack.setPrefWidth(120);
        provolone.setPrefWidth(120);
        gouda.setPrefWidth(120);

        americanExtra.setPrefWidth(120);
        cheddarExtra.setPrefWidth(120);
        pepperjackExtra.setPrefWidth(120);
        provoloneExtra.setPrefWidth(120);
        goudaExtra.setPrefWidth(120);

        GridPane options = new GridPane();
        options.setAlignment(Pos.CENTER);
        options.setVgap(10);

        options.add(american, 0, 0);
        options.add(americanExtra, 1, 0);
        options.add(cheddar, 0, 1);
        options.add(cheddarExtra, 1, 1);
        options.add(pepperjack, 0, 2);
        options.add(pepperjackExtra, 1, 2);
        options.add(provolone, 0, 3);
        options.add(provoloneExtra, 1, 3);
        options.add(gouda, 0, 4);
        options.add(goudaExtra, 1, 4);

        VBox content = new VBox(10);
        content.setAlignment(Pos.CENTER);
        content.setPadding(new Insets(20));

        content.getChildren().addAll(title, options, next, burgerPrice);

        orderLayout.setCenter(content);
    }

        private void regularToppingMenu(Burger newBurger){
            Label title = new Label("Please select your toppings");
            title.getStyleClass().add("title");

            Label burgerPrice = new Label("Burger Price: " +
                    "$" + newBurger.getPrice().setScale(2));

            burgerPrice.getStyleClass().add("burger-price");

            CheckBox lettuce = new CheckBox("Lettuce");
            CheckBox tomato = new CheckBox("Tomato");
            CheckBox onions = new CheckBox("Onions");
            CheckBox mushrooms = new CheckBox("Mushrooms");
            CheckBox pickles = new CheckBox("Pickles");
            CheckBox jalapenos = new CheckBox("Jalapenos");
            CheckBox spinach = new CheckBox("Spinach");
            CheckBox bellPeppers = new CheckBox("Bell Peppers");

            Button next = new Button("Next");


            next.setOnAction(event -> {
                if(lettuce.isSelected()){
                    Topping newTopping = new RegularTopping("Lettuce");
                    newBurger.addTopping(newTopping);
                }
                if(tomato.isSelected()){
                    Topping newTopping = new RegularTopping("Tomato");
                    newBurger.addTopping(newTopping);
                }
                if(onions.isSelected()){
                    Topping newTopping = new RegularTopping("Onions");
                    newBurger.addTopping(newTopping);
                }
                if(mushrooms.isSelected()){
                    Topping newTopping = new RegularTopping("Mushrooms");
                    newBurger.addTopping(newTopping);
                }
                if(pickles.isSelected()){
                    Topping newTopping = new RegularTopping("Pickles");
                    newBurger.addTopping(newTopping);
                }
                if(jalapenos.isSelected()){
                    Topping newTopping = new RegularTopping("Jalapenos");
                    newBurger.addTopping(newTopping);
                }
                if(spinach.isSelected()){
                    Topping newTopping = new RegularTopping("Spinach");
                    newBurger.addTopping(newTopping);
                }
                if(bellPeppers.isSelected()){
                    Topping newTopping = new RegularTopping("Bell Peppers");
                    newBurger.addTopping(newTopping);
                }
                sauceMenu(newBurger);

            });

            lettuce.setPrefWidth(120);
            tomato.setPrefWidth(120);
            onions.setPrefWidth(120);
            mushrooms.setPrefWidth(120);
            pickles.setPrefWidth(120);
            jalapenos.setPrefWidth(120);
            spinach.setPrefWidth(120);
            bellPeppers.setPrefWidth(120);

            GridPane options = new GridPane();
            options.setAlignment(Pos.CENTER);
            options.setVgap(10);

            options.add(lettuce, 0, 0);
            options.add(tomato, 0, 1);
            options.add(onions, 0, 2);
            options.add(mushrooms, 0, 3);
            options.add(pickles, 0, 4);
            options.add(jalapenos, 0, 5);
            options.add(spinach, 0, 6);
            options.add(bellPeppers, 0, 7);

            VBox content = new VBox(10);
            content.setAlignment(Pos.CENTER);
            content.setPadding(new Insets(20));

            content.getChildren().addAll(title, options, next, burgerPrice);

            orderLayout.setCenter(content);
        }

        private void sauceMenu(Burger newBurger){
            Label title = new Label("Please select your sauces");
            title.getStyleClass().add("title");

            Label burgerPrice = new Label("Burger Price: " +
                    "$" + newBurger.getPrice().setScale(2));

            burgerPrice.getStyleClass().add("burger-price");

            CheckBox ketchup = new CheckBox("Ketchup");
            CheckBox mustard = new CheckBox("Mustard");
            CheckBox mayo = new CheckBox("Mayo");
            CheckBox bbqSauce = new CheckBox("BBQ Sauce");
            CheckBox buffalo = new CheckBox("Buffalo");
            CheckBox ranch = new CheckBox("Ranch");

            Button next = new Button("Next");


            next.setOnAction(event -> {
                if(ketchup.isSelected()){
                    Topping newSauce = new Sauce("Ketchup");
                    newBurger.addTopping(newSauce);
                }
                if(mustard.isSelected()){
                    Topping newSauce = new Sauce("Mustard");
                    newBurger.addTopping(newSauce);
                }
                if(mayo.isSelected()){
                    Topping newSauce = new Sauce("Mayo");
                    newBurger.addTopping(newSauce);
                }
                if(bbqSauce.isSelected()){
                    Topping newSauce = new Sauce("BBQ Sauce");
                    newBurger.addTopping(newSauce);
                }
                if(buffalo.isSelected()){
                    Topping newSauce = new Sauce("Buffalo");
                    newBurger.addTopping(newSauce);
                }
                if(ranch.isSelected()){
                    Topping newSauce = new Sauce("Ranch");
                    newBurger.addTopping(newSauce);
                }
                if (newBurger instanceof SignatureBurger) {
                    signatureCustomizationMenu(newBurger);
                } else {
                    wellDoneMenu(newBurger);
                }

            });

            ketchup.setPrefWidth(120);
            mustard.setPrefWidth(120);
            mayo.setPrefWidth(120);
            bbqSauce.setPrefWidth(120);
            buffalo.setPrefWidth(120);
            ranch.setPrefWidth(120);

            GridPane options = new GridPane();
            options.setAlignment(Pos.CENTER);
            options.setVgap(10);

            options.add(ketchup, 0, 0);
            options.add(mustard, 0, 1);
            options.add(mayo, 0, 2);
            options.add(bbqSauce, 0, 3);
            options.add(buffalo, 0, 4);
            options.add(ranch, 0, 5);

            VBox content = new VBox(10);
            content.setAlignment(Pos.CENTER);
            content.setPadding(new Insets(20));

            content.getChildren().addAll(title, options, next, burgerPrice);

            orderLayout.setCenter(content);
        }

        private void wellDoneMenu(Burger newBurger){
            Label title = new Label("Would you like your burger well done?");
            title.getStyleClass().add("title");

            Label burgerPrice = new Label("Burger Price: " +
                    "$" + newBurger.getPrice().setScale(2));

            burgerPrice.getStyleClass().add("burger-price");

            Button yes = new Button("Yes");
            Button no = new Button("No");

            yes.setOnAction(event -> {
                newBurger.setWellDone(true);
                confirmScreen(newBurger);
            });

            no.setOnAction(event -> {
                newBurger.setWellDone(false);
                confirmScreen(newBurger);
            });

            yes.setPrefSize(100, 60);
            no.setPrefSize(100, 60);

            VBox content = new VBox(10);
            content.setAlignment(Pos.CENTER);
            content.setPadding(new Insets(20));

            content.getChildren().addAll(title, yes, no, burgerPrice);

            orderLayout.setCenter(content);
        }

        private void confirmScreen(Burger newBurger){
            Label title = new Label("Your burger");
            title.getStyleClass().add("title");

            TextArea burger = new TextArea(newBurger.toString());
            burger.setEditable(false);

            Label burgerPrice = new Label("Burger Price: $" + newBurger.getPrice()
                    .setScale(2));

            burgerPrice.getStyleClass().add("burger-price");

            Button confirm = new Button("Confirm");
            Button cancel = new Button("Cancel");

            confirm.getStyleClass().add("confirm-button");
            cancel.getStyleClass().add("cancel-button");

            confirm.setOnAction(event -> {
                newOrder.addItem(newBurger);
                updateCart();
                showBurgerMenu();
            });

            cancel.setOnAction(event -> {
                showBurgerMenu();
            });

            VBox content = new VBox(10);
            content.setAlignment(Pos.CENTER);
            content.setPadding(new Insets(20));

            content.getChildren().addAll(title, burger, burgerPrice, confirm, cancel);

            orderLayout.setCenter(content);
        }

    // Drinks
    private void showDrinkMenu() {

        Label title = new Label("Choose Your Drink");
        title.getStyleClass().add("title");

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
            ageVerification("Beer");
        });

        cocktail.setOnAction(event -> {
            ageVerification("Cocktail");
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
        title.getStyleClass().add("title");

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
        title.getStyleClass().add("title");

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

        cartItems.getChildren().clear();
        for (int i = 0; i < newOrder.getItems().size(); i++) {

            int index = i;
            Label itemDetails = new Label(newOrder.getItems().get(i).toString());
            itemDetails.setWrapText(true);

            Button remove = new Button("Remove");

            remove.getStyleClass().add("remove-button");

            remove.setOnAction(event -> {
                newOrder.removeItem(index);
                updateCart();
            });

            VBox itemCard = new VBox(5);
            itemCard.getChildren().addAll(itemDetails, remove);

            itemCard.getStyleClass().add("cart-item");

            cartItems.getChildren().add(itemCard);
        }

        if (newOrder.isEmpty()) {
            Label emptyCart = new Label("Your cart is empty.");
            cartItems.getChildren().add(emptyCart);
        }

        checkoutButton.setDisable(newOrder.isEmpty());

        cartTotal.setText(
                String.format("Total: $%.2f", newOrder.getTotal())
        );
    }

    private void ageVerification(String drinkType) {

        Label title = new Label("Age Verification");
        title.getStyleClass().add("title");

        Label instructions = new Label(
                "You must be 21 or older to order alcohol."
        );

        DatePicker dob = new DatePicker();
        dob.setPromptText("Date of Birth");
        dob.setEditable(false);

        Label message = new Label();

        Button verify = new Button("Verify Age");
        Button cancel = new Button("Cancel");

        verify.getStyleClass().add("confirm-button");
        cancel.getStyleClass().add("cancel-button");

        verify.setOnAction(event -> {

            if (dob.getValue() == null) {
                message.setText("Please select your date of birth.");
                return;
            }

            if (AgeVerification.isLegalAge(dob.getValue())) {
                drinkSizeMenu(drinkType);
            } else {
                message.setText("You must be 21 or older.");
            }
        });

        cancel.setOnAction(event -> {
            showDrinkMenu();
        });

        VBox content = new VBox(20);

        content.setAlignment(Pos.CENTER);
        content.setPadding(new Insets(20));

        content.getChildren().addAll(
                title, instructions, dob, verify, cancel, message
        );

        orderLayout.setCenter(content);
    }

    // Main
    public static void main(String[] args) {
        launch(args);
    }
}

