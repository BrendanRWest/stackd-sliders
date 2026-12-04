package com.pluralsight;
import com.pluralsight.order.*;
import com.pluralsight.order.toppings.*;

import java.awt.*;
import java.util.List;
import java.util.Scanner;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;

public class UserInterface {
    private static Order newOrder;
    private static Scanner scan = new Scanner(System.in);
    private static final String RESET = "\u001B[0m";
    private static final String GREEN = "\u001B[32m";
    private static final String GOLD = "\u001B[38;5;214m";
    private static final String BOLD = "\u001B[1m";

    public static void display() {
        displayHomeMenu();
    }

    private static void displayHomeMenu() {
        displayBanner();

        boolean condition = true;
        System.out.println("\n--- Welcome to Stack'd Sliders ---");

        while (condition) {
            System.out.println("\n1) New Order");
            System.out.println("0) Exit");
            System.out.print("\nYour choice: ");
            ;

            String choice = scan.nextLine();

            switch (choice) {
                case "1":
                    newOrder = new Order();
                    displayOrderMenu();
                    break;
                case "0":
                    condition = false;
                    break;
                default:
                    System.out.println("\nInvalid choice, please try again.");
                    break;
            }
        }

    }

    private static void displayOrderMenu() {
        printHeader("GET STACK'D");

        System.out.printf(
                GREEN + BOLD + "Current Total: $%.2f%n" + RESET,
                newOrder.getTotal()
        );

        boolean condition = true;

        while (condition) {
            System.out.println("\n1) Add Burger");
            System.out.println("2) Add Drink");
            System.out.println("3) Add Side");
            System.out.println("4) Checkout");
            System.out.println("0) Cancel Order");
            System.out.print("\nYour choice: ");

            String choice = scan.nextLine();

            switch (choice) {
                case "1":
                    displayAddBurgerMenu();
                    break;
                case "2":
                    displayAddDrinkMenu();
                    break;
                case "3":
                    displayAddSideMenu();
                    break;
                case "4":
                    if (displayCheckoutMenu()) {
                        condition = false;
                    }
                    break;
                case "0":
                    newOrder = null;
                    condition = false;
                    break;
                default:
                    System.out.println("\nInvalid choice, please try again.");
                    break;
            }
        }

    }

    private static void displayAddBurgerMenu() {
        printHeader("HAVE IT YOUR WAY");
        boolean nonSignature = true;

        System.out.println("\n1) Choose a Signature Burger");
        System.out.println("2) Create a Custom Burger");
        System.out.print("\nYour choice: ");
        String selection = scan.nextLine();

        switch (selection) {
            case "1":
                signatureBurgerMenu();
                nonSignature = false;
                break;
            case "2":
                break;
            default:
                System.out.println("\nInvalid input, please try again.");
        }

        if (nonSignature) {


            String bunType = bunType();
            int numOfSliders = numOfSlidersInput();

            Burger newBurger = new Burger(numOfSliders, bunType);

            addProtein(newBurger);
            addCheese(newBurger);
            addRegularTopping(newBurger);
            addSauce(newBurger);
            newBurger.setWellDone(wellDoneInput());

            System.out.println("\nYour burger:\n");
            System.out.println(newBurger);
            System.out.println("\nIs everything correct?");
            System.out.println("\n1) Yes, confirm and add to order");
            System.out.println("2) Cancel burger order");
            System.out.print("\nYour choice: ");

            String choice = scan.nextLine();
            switch (choice) {
                case "1":
                    newOrder.addItem(newBurger);
                    System.out.println("\nYour burger has been added to your order!");
                    break;
                case "2":
                    System.out.println("Burger order canceled.");
                    break;
                default:
                    System.out.println("Invalid input, please try again.");
                    break;
            }
        }

    }

    private static void signatureBurgerMenu() {
        printHeader("THE SIGNATURES");

        boolean condition = true;
        while (condition) {
            System.out.println(GOLD + BOLD + "\n[1] The Beefington (Beef)" + RESET);
            System.out.println("Beef, American cheese, lettuce, tomato, " +
                    "pickles, ketchup and mustard.\n");
            System.out.println(GOLD + BOLD + "[2] The Turkington (Turkey)" + RESET);
            System.out.println("Turkey, American cheese, lettuce, tomato, " +
                    "pickles, ketchup and mustard.\n");
            System.out.println(GOLD + BOLD + "[3] The Chickington (Grilled Chicken)" + RESET);
            System.out.println("Grilled Chicken, American cheese, lettuce, tomato, " +
                    "pickles, ketchup and mustard.\n");
            System.out.print("\nYour choice: ");

            String choice = scan.nextLine();
            switch (choice) {
                case "1":
                    int numOfSliders = numOfSlidersInput();
                    String bunType = bunType();

                    Burger signatureBurger = new SignatureBurger(numOfSliders, bunType, "Beef");
                    customizeSignatureBurger(signatureBurger);
                    condition = false;
                    break;
                case "2":
                    numOfSliders = numOfSlidersInput();
                    bunType = bunType();

                    signatureBurger = new SignatureBurger(numOfSliders, bunType, "Turkey");
                    customizeSignatureBurger(signatureBurger);
                    condition = false;
                    break;
                case "3":
                    numOfSliders = numOfSlidersInput();
                    bunType = bunType();

                    signatureBurger = new SignatureBurger(numOfSliders, bunType, "Grilled Chicken");
                    customizeSignatureBurger(signatureBurger);
                    condition = false;
                    break;
                default:
                    System.out.println("\nInvalid input, please try again.");
                    break;
            }
        }
    }

    private static void customizeSignatureBurger(Burger signatureBurger) {
        boolean condition = true;
        boolean condition2 = false;


        while(condition){
            System.out.println("\nCustomize your signature burger?");
            System.out.println("\n1) Yes");
            System.out.println("2) No");
            System.out.print("Your choice: ");

            String choice = scan.nextLine();
            switch (choice){
                case "1":
                    condition2 = true;
                    condition = false;
                    break;
                case "2":
                    System.out.println("\nSignature added:\n\n" +
                            signatureBurger.toString());
                    newOrder.addItem(signatureBurger);
                    condition = false;
                    break;
                default:
                    System.out.println("Invalid input, please try again.");
                    break;
            }
        }

        while (condition2) {
            System.out.println("\n1) Add Protein");
            System.out.println("2) Add Cheese");
            System.out.println("3) Add Regular Toppings");
            System.out.println("4) Add Sauce");
            System.out.println("5) Remove Topping");
            System.out.println("6) View Burger");
            System.out.println("0) Done");

            String choice2 = scan.nextLine();

            switch (choice2) {
                case "1":
                    addProtein(signatureBurger);
                    break;
                case "2":
                    addCheese(signatureBurger);
                    break;
                case "3":
                    addRegularTopping(signatureBurger);
                    break;
                case "4":
                    addSauce(signatureBurger);
                    break;
                case "5":
                    removeToppings(signatureBurger);
                    break;
                case "6":
                    System.out.println("\n" + signatureBurger);
                    break;
                case "0":
                    System.out.println("\nSignature added: \n\n" + signatureBurger.toString());
                    newOrder.addItem(signatureBurger);
                    condition2 = false;
                    break;
            }
        }
    }

    private static void displayAddDrinkMenu() {
        printHeader("YOU THIRSTY?");

        boolean condition = true;
        boolean condition2 = true;
        String drinkSize = "";
        String drinkType = "";

        while (condition) {
            System.out.println("\nWhat type of drink would you like?");
            System.out.println("\n1) Soda");
            System.out.println("2) Iced Tea");
            System.out.println("3) Lemonade");
            System.out.println("4) Beer");
            System.out.println("5) Cocktail");
            System.out.println("0) Cancel");
            System.out.print("\nYour choice: ");

            String choice = scan.nextLine();

            switch (choice) {
                case "1":
                    drinkType = "Soda";
                    condition = false;
                    break;
                case "2":
                    drinkType = "Iced Tea";
                    condition = false;
                    break;
                case "3":
                    drinkType = "Lemonade";
                    condition = false;
                    break;
                case "4":
                    drinkType = "Beer";
                    condition = false;
                    break;
                case "5":
                    drinkType = "Cocktail";
                    condition = false;
                    break;
                case "0":
                    System.out.println("Drink order canceled.");
                    condition = false;
                    break;
                default:
                    System.out.println("\nInvalid choice, please try again.");
                    break;
            }
        }

        if (drinkType.isEmpty()) {
            return;
        }

        if (drinkType.equals("Beer") || drinkType.equals("Cocktail")) {
            if (!ageVerification()) {
                return;
            }
        }

        boolean created = false;
        while (condition2) {
            System.out.println("\nWhat size of drink would you like?");
            System.out.println("\n1) Small (12oz)");
            System.out.println("2) Medium (16oz)");
            System.out.println("3) Large (24oz)");
            System.out.println("0) Cancel");
            System.out.print("\nYour choice: ");

            String choice2 = scan.nextLine();

            switch (choice2) {
                case "1":
                    drinkSize = "Small";
                    created = true;
                    condition2 = false;
                    break;
                case "2":
                    drinkSize = "Medium";
                    created = true;
                    condition2 = false;
                    break;
                case "3":
                    drinkSize = "Large";
                    created = true;
                    condition2 = false;
                    break;
                case "0":
                    System.out.println("Drink order canceled");
                    condition2 = false;
                    break;
                default:
                    System.out.println("\nInvalid choice, please try again.");
                    break;
            }
        }
        if (created) {
            Drink newDrink = new Drink(drinkSize, drinkType);
            newOrder.addItem(newDrink);
            System.out.println("\nA " + drinkSize + " " + drinkType + " has been" +
                    " added to your order.");
        }

    }

    private static void displayAddSideMenu() {
        printHeader("LIL SUMN SUMN");

        boolean condition = true;
        boolean created = false;
        String sideType = "";

        while (condition) {
            System.out.println("\nWhat type of side would you like?");
            System.out.println("\n1) Regular Fries");
            System.out.println("2) Curly Fries");
            System.out.println("3) Tater Tots");
            System.out.println("4) Onion Rings");
            System.out.println("5) Pub Chips");
            System.out.println("0) Cancel");
            System.out.print("\nYour choice: ");

            String choice = scan.nextLine();

            switch (choice) {
                case "1":
                    sideType = "Regular Fries";
                    created = true;
                    condition = false;
                    break;
                case "2":
                    sideType = "Curly Fries";
                    created = true;
                    condition = false;
                    break;
                case "3":
                    sideType = "Tater Tots";
                    created = true;
                    condition = false;
                    break;
                case "4":
                    sideType = "Onion Rings";
                    created = true;
                    condition = false;
                    break;
                case "5":
                    sideType = "Pub Chips";
                    created = true;
                    condition = false;
                    break;
                case "0":
                    System.out.println("Side order canceled.");
                    condition = false;
                    break;
                default:
                    System.out.println("\nInvalid choice, please try again.");
                    break;
            }
        }
        if (created) {
            Side newSide = new Side(sideType);
            newOrder.addItem(newSide);
            System.out.println("\nAdded " + newSide.getSideType() + " to your order.");
        }
    }

    private static boolean displayCheckoutMenu() {
        printHeader("HOW WE LOOKING?");

        boolean condition = true;
        boolean returnValue = true;

        if (!newOrder.isEmpty()) {
            while (condition) {
                System.out.println("\nYour order: \n");
                System.out.println(newOrder.toString());

                System.out.println("\nCheck out?");
                System.out.println("\n1) Confirm");
                System.out.println("2) Remove Items");
                System.out.println("3) Add More Items");
                System.out.println("0) Cancel Order");
                System.out.print("\nYour choice: ");

                String choice = scan.nextLine();

                switch (choice) {
                    case "1":
                        System.out.println("\nYou have successfully ordered:\n");
                        System.out.println(newOrder);
                        System.out.println("\nPrice: ");
                        System.out.println(newOrder.getTotal().setScale(2));
                        ReceiptManager.createReceipt(newOrder);
                        displayOrderAnimation();
                        displayThankYou();
                        newOrder = null;
                        condition = false;
                        break;
                    case "2":
                        editOrderRemove();
                        if (newOrder.isEmpty()) {
                            System.out.println("\nYour order is now empty.");
                            condition = false;
                        }
                        break;
                    case "3":
                        returnValue = false;
                        condition = false;
                        break;
                    case "0":
                        newOrder = null;
                        condition = false;
                        break;
                    default:
                        System.out.println("\nInvalid input, please try again.");
                        break;
                }
            }
        } else {
            System.out.println("\nYour order is empty. Please at least add" +
                    " a drink or a side before checking out.");
        }
        return returnValue;
    }

    private static void editOrderRemove() {

        List<Item> items = newOrder.getItems();

        if (items.isEmpty()) {
            System.out.println("\nYour order is empty...");
            return;
        }

        for (int i = 0; i < items.size(); i++) {
            System.out.println((i + 1) + ") " + items.get(i) + "\n");
        }

        System.out.println("\n0) Cancel");
        System.out.print("\nSelect an item number to remove: ");
        int choice = Integer.parseInt(scan.nextLine());

        try {

            if (choice == 0) {
                return;
            }

            if (choice > 0 && choice <= items.size()) {
                items.remove(choice - 1);
                System.out.println("\nItem removed!");
            } else {
                System.out.println("\nInvalid selection.");
            }

        } catch (NumberFormatException e) {
            System.out.println("\nPlease enter a valid number.");
        }
    }

    private static void removeToppings(Burger signatureBurger) {

        List<Topping> toppings = signatureBurger.getToppings();

        if (toppings.isEmpty()) {
            System.out.println("\bThere are no topping to remove.");
            return;
        }

        for (int i = 0; i < toppings.size(); i++) {
            System.out.println((i + 1) + ") " + toppings.get(i) + "\n");
        }

        System.out.println("\b0) Cancel");
        System.out.print("\nSelect a topping to remove: ");

        try {

            int choice = Integer.parseInt(scan.nextLine());

            if (choice == 0) {
                return;
            }

            if (choice > 0 && choice <= toppings.size()) {
                signatureBurger.removeTopping(choice - 1);
                System.out.println("\nTopping removed!");
            } else {
                System.out.println("\nInvalid selection.");
            }

        } catch (NumberFormatException e) {
            System.out.println("\nPlease enter a valid number.");
        }
    }

    private static String bunType(){
        printHeader("THE FOUNDATION");
        boolean condition = true;
        String bunType = "";

        while(condition){
            System.out.println("\nPlease select your bun type");
            System.out.println("\n1) Kaiser");
            System.out.println("2) Sesame");
            System.out.println("3) Potato");
            System.out.println("4) Pretzel");
            System.out.println("5) Gluten Free");
            System.out.print("\nYour Choice: ");

            String choice = scan.nextLine();
            switch (choice){
                case "1":
                    bunType = "Kaiser";
                    System.out.println("\nYou selected a kaiser bun");
                    condition = false;
                    break;
                case "2":
                    bunType = "Sesame";
                    System.out.println("\nYou selected a sesame bun");
                    condition = false;
                    break;
                case "3":
                    bunType = "Potato";
                    System.out.println("\nYou selected a potato bun");
                    condition = false;
                    break;
                case "4":
                    bunType = "Pretzel";
                    System.out.println("\nYou selected a pretzel bun");
                    condition = false;
                    break;
                case "5":
                    bunType = "Gluten Free";
                    System.out.println("\nYou selected a gluten free bun");
                    condition = false;
                    break;
                default:
                    System.out.println("\nInvalid input, please try again.");
                    break;
            }
        }
        return bunType;
    }

    private static int numOfSlidersInput(){
        boolean condition = true;
        int numOfSliders = 0;

        while(condition){
            System.out.println("\nHow many sliders would you like? (1 / 2 / 3)");
            System.out.println("\n1) One slider");
            System.out.println("2) Two sliders");
            System.out.println("3) Three sliders");
            System.out.print("\nYour choice: ");

            String choice2 = scan.nextLine();

            switch(choice2){
                case "1":
                    numOfSliders = 1;
                    System.out.println("\nYou selected 1 slider");
                    condition = false;
                    break;
                case "2":
                    numOfSliders = 2;
                    System.out.println("\nYou selected 2 sliders");
                    condition = false;
                    break;
                case "3":
                    numOfSliders = 3;
                    System.out.println("\nYou selected 3 sliders");
                    condition = false;
                    break;
                default:
                    System.out.println("\nInvalid input, please try again.");
                    break;
            }
        }
        return numOfSliders;
    }

    private static void addProtein(Burger burger){
        burger.addTopping(proteinInput());

        boolean condition = true;

        while(condition){
            System.out.println("\nWould you like to add another protein?");
            System.out.println("\n1) Yes");
            System.out.println("2) No");
            System.out.print("\nYour choice: ");

            String choice3 = scan.nextLine();
            switch (choice3){
                case "1":
                    burger.addTopping(proteinInput());
                    break;
                case "2":
                    condition = false;
                    break;
                default:
                    System.out.println("\nInvalid input, please try again.");
                    break;
            }
        }
    }

    private static Topping proteinInput(){
        printHeader("LET'S GET STACK'N");

        String proteinInput = "";
        boolean proteinExtra = false;
        boolean condition = true;

        while(condition){
            System.out.println("\nPlease select your protein");
            System.out.println("\n1) Beef");
            System.out.println("2) Turkey");
            System.out.println("3) Grilled Chicken");
            System.out.println("4) Impossible (Vegan)");
            System.out.println("5) Veggie");
            System.out.print("\nYour choice: ");

            String choice3 = scan.nextLine();
            switch(choice3){
                case "1":
                    proteinInput = "Beef";
                    proteinExtra = extraInput();
                    if(proteinExtra){
                        System.out.println("\nAdded beef (w/ extra) to your burger.");
                    } else{
                        System.out.println("\nAdded beef to your burger.");
                    }
                    condition = false;
                    break;
                case "2":
                    proteinInput = "Turkey";
                    proteinExtra = extraInput();
                    if(proteinExtra){
                        System.out.println("\nAdded turkey (w/ extra) to your burger.");
                    } else{
                        System.out.println("\nAdded turkey to your burger.");
                    }
                    condition = false;
                    break;
                case "3":
                    proteinInput = "Grilled Chicken";
                    proteinExtra = extraInput();
                    if(proteinExtra){
                        System.out.println("\nAdded grilled chicken (w/ extra) to your burger.");
                    } else{
                        System.out.println("\nAdded grilled chicken to your burger.");
                    }
                    condition = false;
                    break;
                case "4":
                    proteinInput = "Impossible";
                    proteinExtra = extraInput();
                    if(proteinExtra){
                        System.out.println("\nAdded impossible (w/ extra) to your burger.");
                    } else{
                        System.out.println("\nAdded impossible to your burger.");
                    }
                    condition = false;
                    break;
                case "5":
                    proteinInput = "Veggie";
                    proteinExtra = extraInput();
                    if(proteinExtra){
                        System.out.println("\nAdded veggie (w/ extra) to your burger.");
                    } else{
                        System.out.println("\nAdded veggie to your burger.");
                    }
                    condition = false;
                    break;
                default:
                    System.out.println("\nInvalid input, please try again.");
                    break;
            }
        }
        Topping newTopping = new Protein(proteinInput, proteinExtra);
        return newTopping;
    }

    private static void addCheese(Burger burger) {

        boolean condition = true;
        while (condition) {
            printHeader("CHEEEEEEESE?");
            System.out.println("\n1) Yes");
            System.out.println("2) No");
            System.out.print("\nYour choice: ");

            String choice = scan.nextLine();

            switch (choice) {
                case "1":
                    burger.addTopping(cheeseInput());
                    break;
                case "2":
                    condition = false;
                    break;
                default:
                    System.out.println("\nInvalid input, please try again.");
                    break;
            }
        }
    }

    private static Topping cheeseInput(){
        String cheeseInput = "";
        boolean cheeseExtra = false;
        boolean condition = true;

        while(condition){
            System.out.println("\nWhat kind?");
            System.out.println("\n1) American");
            System.out.println("2) Cheddar");
            System.out.println("3) Pepperjack");
            System.out.println("4) Provolone");
            System.out.println("5) Gouda");
            System.out.print("\nYour choice: ");

            String choice3 = scan.nextLine();
            switch(choice3){
                case "1":
                    cheeseInput = "American";
                    cheeseExtra = extraInput();
                    if(cheeseExtra){
                        System.out.println("\nAdded american (w/ extra) to your burger.");
                    } else{
                        System.out.println("\nAdded american to your burger.");
                    }
                    condition = false;
                    break;
                case "2":
                    cheeseInput = "Cheddar";
                    cheeseExtra = extraInput();
                    if(cheeseExtra){
                        System.out.println("\nAdded cheddar (w/ extra) to your burger.");
                    } else{
                        System.out.println("\nAdded cheddar to your burger.");
                    }
                    condition = false;
                    break;
                case "3":
                    cheeseInput = "Pepperjack";
                    cheeseExtra = extraInput();
                    if(cheeseExtra){
                        System.out.println("\nAdded pepperjack (w/ extra) to your burger.");
                    } else{
                        System.out.println("\nAdded pepperjack to your burger.");
                    }
                    condition = false;
                    break;
                case "4":
                    cheeseInput = "Provolone";
                    cheeseExtra = extraInput();
                    if(cheeseExtra){
                        System.out.println("\nAdded provolone (w/ extra) to your burger.");
                    } else{
                        System.out.println("\nAdded provolone to your burger.");
                    }
                    condition = false;
                    break;
                case "5":
                    cheeseInput = "Gouda";
                    cheeseExtra = extraInput();
                    if(cheeseExtra){
                        System.out.println("\nAdded gouda (w/ extra) to your burger.");
                    } else{
                        System.out.println("\nAdded gouda to your burger.");
                    }
                    condition = false;
                    break;
                default:
                    System.out.println("\nInvalid input, please try again.");
                    break;
            }
        }
        Topping newTopping = new Cheese(cheeseInput, cheeseExtra);
        return newTopping;
    }

    private static boolean extraInput(){
        boolean condition = true;
        boolean extra = false;

        while(condition){
            System.out.println("\nWould you like extra?");
            System.out.println("\n1) Yes");
            System.out.println("2) No");
            System.out.print("\nYour choice: ");

            String choice = scan.nextLine();

            switch(choice){
                case "1":
                    extra = true;
                    condition = false;
                    break;
                case "2":
                    extra = false;
                    condition = false;
                    break;
                default:
                    System.out.println("\nInvalid input, please try again.");
                    break;
            }
        }
        return extra;
    }

    private static void addRegularTopping(Burger burger){
        printHeader("MMMMMMM THE GOOD STUFF");

        boolean condition = true;
        String name;

        while(condition){
            System.out.println("\nToppings?");
            System.out.println("\n1) Lettuce");
            System.out.println("2) Tomato");
            System.out.println("3) Onions");
            System.out.println("4) Mushrooms");
            System.out.println("5) Pickles");
            System.out.println("6) Jalapenos");
            System.out.println("7) Spinach");
            System.out.println("8) Bell Peppers");
            System.out.println("\n0) Done");
            System.out.print("\nYour choice: ");

            String choice = scan.nextLine();

            switch(choice){
                case "1":
                    name = "Lettuce";
                    System.out.println("\nAdded lettuce to your burger.");
                    Topping regTopping = new RegularTopping(name);
                    burger.addTopping(regTopping);
                    break;
                case "2":
                    name = "Tomato";
                    System.out.println("\nAdded tomato to your burger.");
                    regTopping = new RegularTopping(name);
                    burger.addTopping(regTopping);
                    break;
                case "3":
                    name = "Onions";
                    System.out.println("\nAdded onions to your burger.");
                    regTopping = new RegularTopping(name);
                    burger.addTopping(regTopping);
                    break;
                case "4":
                    name = "Mushrooms";
                    System.out.println("\nAdded mushrooms to your burger.");
                    regTopping = new RegularTopping(name);
                    burger.addTopping(regTopping);
                    break;
                case "5":
                    name = "Pickles";
                    System.out.println("\nAdded pickles to your burger.");
                    regTopping = new RegularTopping(name);
                    burger.addTopping(regTopping);
                    break;
                case "6":
                    name = "Jalapenos";
                    System.out.println("\nAdded jalapenos to your burger.");
                    regTopping = new RegularTopping(name);
                    burger.addTopping(regTopping);
                    break;
                case "7":
                    name = "Spinach";
                    System.out.println("\nAdded spinach to your burger.");
                    regTopping = new RegularTopping(name);
                    burger.addTopping(regTopping);
                    break;
                case "8":
                    name = "Bell Peppers";
                    System.out.println("\nAdded bell peppers to your burger.");
                    regTopping = new RegularTopping(name);
                    burger.addTopping(regTopping);
                    break;
                case "0":
                    condition = false;
                    break;
                default:
                    System.out.println("\nInvalid input, please try again.");
                    break;
            }
        }
    }

    private static void addSauce(Burger burger){
        printHeader("SAUCE IT UP");

        boolean condition = true;
        String name;

        while(condition){
            System.out.println("\nLet's Get Sauced!");
            System.out.println("\n1) Ketchup");
            System.out.println("2) Mustard");
            System.out.println("3) Mayo");
            System.out.println("4) BBQ Sauce");
            System.out.println("5) Buffalo");
            System.out.println("6) Ranch");
            System.out.println("\n0) Done");
            System.out.print("\nYour choice: ");

            String choice = scan.nextLine();

            switch(choice){
                case "1":
                    name = "Ketchup";
                    System.out.println("\nAdded ketchup to your burger.");
                    Topping sauce = new Sauce(name);
                    burger.addTopping(sauce);
                    break;
                case "2":
                    name = "Mustard";
                    System.out.println("\nAdded mustard to your burger.");
                    sauce = new Sauce(name);
                    burger.addTopping(sauce);
                    break;
                case "3":
                    name = "Mayo";
                    System.out.println("\nAdded mayo to your burger.");
                    sauce = new Sauce(name);
                    burger.addTopping(sauce);
                    break;
                case "4":
                    name = "BBQ Sauce";
                    System.out.println("\nAdded bbq sauce to your burger.");
                    sauce = new Sauce(name);
                    burger.addTopping(sauce);
                    break;
                case "5":
                    name = "Buffalo";
                    System.out.println("\nAdded buffalo to your burger.");
                    sauce = new Sauce(name);
                    burger.addTopping(sauce);
                    break;
                case "6":
                    name = "Ranch";
                    System.out.println("\nAdded ranch to your burger.");
                    sauce = new Sauce(name);
                    burger.addTopping(sauce);
                    break;
                case "0":
                    condition = false;
                    break;
                default:
                    System.out.println("\nInvalid input, please try again.");
                    break;
            }
        }
    }

    private static boolean wellDoneInput(){
        boolean condition = true;
        boolean wellDone = false;

        while(condition){
            System.out.println("\nWould you like your burger well done?");
            System.out.println("\n1) Yes");
            System.out.println("2) No");
            System.out.print("\nYour choice: ");

            String choice = scan.nextLine();

            switch (choice){
                case "1":
                    wellDone = true;
                    condition = false;
                    break;
                case "2":
                    wellDone = false;
                    condition = false;
                    break;
                default:
                    System.out.println("\nInvalid input, please try again.");
                    break;
            }
        }
        return wellDone;
    }

    private static boolean ageVerification(){
        while (true) {

            printHeader("--- AGE VERIFICATION ---");
            System.out.println("You must be 21 or older to order alcohol.");
            System.out.print("Enter your DOB (YYYY-MM-DD) or 0 to cancel: ");

            String input = scan.nextLine();

            if (input.equals("0")) {
                return false;
            }

            try {
                LocalDate dob = LocalDate.parse(input);

                if (dob.isAfter(LocalDate.now())) {
                    System.out.println("\nInvalid date of birth.");
                    continue;
                }

                if (AgeVerification.isLegalAge(dob)) {
                    System.out.println("\nWow, you're old!");
                    return true;
                }

                System.out.println("\nYou must be 21 or older to order booze");
                return false;

            } catch (DateTimeParseException e) {
                System.out.println("\nInvalid date. Please try again.");
            }
        }
    }

    private static void displayBanner() {

        System.out.println(GOLD + BOLD + """
          ____ _____  _    ____ _  __ _ ____
         / ___|_   _|/ \\  / ___| |/ /(_)  _ \\
         \\___ \\ | | / _ \\| |   | ' /  | | | |
          ___) || |/ ___ \\ |___| . \\  | |_| |
         |____/ |_/_/   \\_\\____|_|\\_\\ |____/

                    S L I D E R S
        =====================================

                     ___________
                   / .  .  .  .  \\
                  /_______________\\
                  ~~~~~~~~~~~~~~~~~
                  =================
                  ~~~~~~~~~~~~~~~~~
                   \\_____________/

               PITTSBURGH, PENNSYLVANIA

             Have it Your Way. You Rule!
        =====================================
        """ + RESET);
    }

    private static void printHeader(String title) {

        System.out.println();
        System.out.println(GOLD + BOLD +
                "============================================");

        System.out.printf("  %s%n", title);

        System.out.println(
                "============================================" + RESET);
    }

    private static void displayOrderAnimation() {

        System.out.println();

        System.out.print(GOLD + "Preparing your order... " + RESET);

        try {

            System.out.print("[");

            for (int i = 0; i < 20; i++) {
                Thread.sleep(65);
                System.out.print(GREEN + "#" + RESET);
                System.out.flush();
            }

            System.out.println("]");

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        System.out.println();
    }

    private static void displayThankYou() {

        printHeader("YOU'RE GETTING STACK'D!");

        System.out.println(GREEN + "Order successfully placed!" + RESET);
        System.out.println("Thank you for choosing Stack'd Sliders.");
        System.out.println("We hope to see you again!");
        System.out.println();
    }
}
