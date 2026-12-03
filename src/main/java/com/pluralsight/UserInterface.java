package com.pluralsight;
import com.pluralsight.order.*;

import java.util.List;
import java.util.Scanner;

public class UserInterface {
    private static Order newOrder;
    private static Scanner scan = new Scanner(System.in);

    public static void display(){
        displayHomeMenu();
    }

    public static void displayHomeMenu(){
        boolean condition = true;
        System.out.println("\n--- Welcome to Stack'd Sliders ---");

        while(condition){
            System.out.println("\n1) New Order");
            System.out.println("0) Exit");
            System.out.print("\nYour choice: ");;

            String choice = scan.nextLine();

            switch (choice){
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

    public static void displayOrderMenu(){

        boolean condition = true;

            while(condition){
                System.out.println("\n1) Add Burger");
                System.out.println("2) Add Drink");
                System.out.println("3) Add Side");
                System.out.println("4) Checkout");
                System.out.println("0) Cancel Order");
                System.out.print("\nYour choice: ");

                String choice = scan.nextLine();

                switch (choice){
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
                        displayCheckoutMenu();
                        condition = false;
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

    public static void displayAddBurgerMenu(){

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
        switch(choice){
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

    public static void displayAddDrinkMenu(){
        boolean condition = true;
        boolean condition2 = true;
        String drinkSize = "";
        String drinkType = "";

        while(condition){
            System.out.println("\nWhat type of drink would you like?");
            System.out.println("\n1) Soda");
            System.out.println("2) Iced Tea");
            System.out.println("3) Lemonade");
            System.out.println("4) Beer");
            System.out.println("5) Cocktail");
            System.out.println("0) Cancel");
            System.out.print("\nYour choice: ");

            String choice = scan.nextLine();

            switch(choice){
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
        boolean created = false;
        while(condition2){
            System.out.println("\nWhat size of drink would you like?");
            System.out.println("\n1) Small (12oz)");
            System.out.println("2) Medium (16oz)");
            System.out.println("3) Large (24oz)");
            System.out.println("0) Cancel");
            System.out.print("\nYour choice: ");

            String choice2 = scan.nextLine();

            switch(choice2){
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
        if(created){
            Drink newDrink = new Drink(drinkSize, drinkType);
            newOrder.addItem(newDrink);
            System.out.println("\nA " + drinkSize + " " + drinkType + " has been" +
                    " added to your order.");
        }

    }

    public static void displayAddSideMenu(){
        boolean condition = true;
        boolean created = false;
        String sideType = "";

        while(condition){
            System.out.println("\nWhat type of side would you like?");
            System.out.println("\n1) Regular Fries");
            System.out.println("2) Curly Fries");
            System.out.println("3) Tater Tots");
            System.out.println("4) Onion Rings");
            System.out.println("5) Pub Chips");
            System.out.println("0) Cancel");
            System.out.print("\nYour choice: ");

            String choice = scan.nextLine();

            switch(choice){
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
        if(created){
            Side newSide = new Side(sideType);
            newOrder.addItem(newSide);
            System.out.println("\nAdded " + newSide.getSideType() + " to your order.");
        }
    }

    public static void displayCheckoutMenu() {
        boolean condition = true;

        if (!newOrder.isEmpty()) {
            while (condition) {
                System.out.println("\nYour order: \n");
                System.out.println(newOrder.toString());

                System.out.println("\nCheck out?");
                System.out.println("\n1) Confirm");
                System.out.println("2) Edit Order");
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
                        newOrder = null;
                        condition = false;
                        break;
                    case "2":
                        editOrder();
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
    }

    private static void editOrder(){
        List<Item> items;
        items = newOrder.getItems();
        System.out.println("\n");
        for (int i = 0; i < items.size(); i++) {
            System.out.print(i + ") ");
            System.out.print(items.get(i) + "\n\n");
        }

        System.out.println("\nPlease select the item number you'd like to remove");
        System.out.print("Your choice: ");
        int choice = scan.nextInt();
        scan.nextLine();

        System.out.println("\nRemoved: " + items.get(choice).toString());
        newOrder.removeItem(choice);
    }

    public static Topping proteinInput(){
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
                    condition = false;
                    break;
                case "3":
                    proteinInput = "Grilled Chicken";
                    proteinExtra = extraInput();
                    condition = false;
                    break;
                case "4":
                    proteinInput = "Impossible";
                    proteinExtra = extraInput();
                    condition = false;
                    break;
                case "5":
                    proteinInput = "Veggie";
                    proteinExtra = extraInput();
                    condition = false;
                    break;
                case "0":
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

    public static Topping cheeseInput(){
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
                    condition = false;
                    break;
                case "2":
                    cheeseInput = "Cheddar";
                    cheeseExtra = extraInput();
                    condition = false;
                    break;
                case "3":
                    cheeseInput = "Pepperjack";
                    cheeseExtra = extraInput();
                    condition = false;
                    break;
                case "4":
                    cheeseInput = "Provolone";
                    cheeseExtra = extraInput();
                    condition = false;
                    break;
                case "5":
                    cheeseInput = "Gouda";
                    cheeseExtra = extraInput();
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

    public static boolean extraInput(){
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

    public static String bunType(){

        boolean condition = true;
        String bunType = "";

        while(condition){
            System.out.println("\nPlease select your bun type");
            System.out.println("1) Kaiser");
            System.out.println("2) Sesame");
            System.out.println("3) Potato");
            System.out.println("4) Texas Toast");
            System.out.println("5) Pretzel");
            System.out.println("6) Gluten Free");
            System.out.print("\nYour Choice: ");

            String choice = scan.nextLine();
            switch (choice){
                case "1":
                    bunType = "Kaiser";
                    condition = false;
                    break;
                case "2":
                    bunType = "Sesame";
                    condition = false;
                    break;
                case "3":
                    bunType = "Potato";
                    condition = false;
                    break;
                case "4":
                    bunType = "Texas Toast";
                    condition = false;
                    break;
                case "5":
                    bunType = "Pretzel";
                    condition = false;
                    break;
                case "6":
                    bunType = "Gluten Free";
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
                    condition = false;
                    break;
                case "2":
                    numOfSliders = 2;
                    condition = false;
                    break;
                case "3":
                    numOfSliders = 3;
                    condition = false;
                    break;
                default:
                    System.out.println("\nInvalid input, please try again.");
                    break;
            }
        }
        return numOfSliders;
    }

    public static void addProtein(Burger burger){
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

    private static void addCheese(Burger burger) {

        boolean condition = true;
        while (condition) {
            System.out.println("\nCheeeeeeeese?");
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

    public static void addRegularTopping(Burger burger){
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
                    Topping regTopping = new RegularTopping(name);
                    burger.addTopping(regTopping);
                    break;
                case "2":
                    name = "Tomato";
                    regTopping = new RegularTopping(name);
                    burger.addTopping(regTopping);
                    break;
                case "3":
                    name = "Onions";
                    regTopping = new RegularTopping(name);
                    burger.addTopping(regTopping);
                    break;
                case "4":
                    name = "Mushrooms";
                    regTopping = new RegularTopping(name);
                    burger.addTopping(regTopping);
                    break;
                case "5":
                    name = "Pickles";
                    regTopping = new RegularTopping(name);
                    burger.addTopping(regTopping);
                    break;
                case "6":
                    name = "Jalapenos";
                    regTopping = new RegularTopping(name);
                    burger.addTopping(regTopping);
                    break;
                case "7":
                    name = "Spinach";
                    regTopping = new RegularTopping(name);
                    burger.addTopping(regTopping);
                    break;
                case "8":
                    name = "Bell Peppers";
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
                    Topping sauce = new Sauce(name);
                    burger.addTopping(sauce);
                    break;
                case "2":
                    name = "Mustard";
                    sauce = new Sauce(name);
                    burger.addTopping(sauce);
                    break;
                case "3":
                    name = "Mayo";
                    sauce = new Sauce(name);
                    burger.addTopping(sauce);
                    break;
                case "4":
                    name = "BBQ Sauce";
                    sauce = new Sauce(name);
                    burger.addTopping(sauce);
                    break;
                case "5":
                    name = "Buffalo";
                    sauce = new Sauce(name);
                    burger.addTopping(sauce);
                    break;
                case "6":
                    name = "Ranch";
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
}
