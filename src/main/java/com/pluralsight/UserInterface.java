package com.pluralsight;
import com.pluralsight.order.*;
import java.util.Scanner;

public class UserInterface {
    private static Order newOrder;
    private static Scanner scan = new Scanner(System.in);

    public static void display(){
        displayHomeMenu();
    }

    public static void displayHomeMenu(){
        boolean condition = true;
        System.out.println("--- Welcome to Stack'd Sliders ---");

        while(condition){
            System.out.println("1) New Order");
            System.out.println("0) Exit");
            System.out.print("Your choice: ");;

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
                    System.out.println("Invalid choice, please try again.");
                    break;
            }
        }

    }

    public static void displayOrderMenu(){

        boolean condition = true;

        while(condition){
            System.out.println("1) Add Burger");
            System.out.println("2) Add Drink");
            System.out.println("3) Add Side");
            System.out.println("4) Checkout");
            System.out.println("0) Cancel Order");
            System.out.print("Your choice: ");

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
                    break;
                case "0":
                    condition = false;
                    break;
                default:
                    System.out.println("Invalid choice, please try again.");
                    break;
            }
        }
    }

    public static void displayAddBurgerMenu(){
        String bunType = "";
        int numOfSliders = 0;
        boolean condition = true;
        boolean condition2 = true;

        while(condition){
            System.out.println("Please select your bun type");
            System.out.println("1) Kaiser");
            System.out.println("2) Sesame");
            System.out.println("3) Potato");
            System.out.println("4) Texas Toast");
            System.out.println("5) Pretzel (+$0.65)");
            System.out.println("6) Gluten Free (+$1.00)");
            System.out.print("Your Choice: ");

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
                    System.out.println("Invalid input, please try again.");
                    break;
            }
        }
        while(condition2){
            System.out.println("How many sliders would you like? (1 / 2 / 3)");
            System.out.println("1) One slider");
            System.out.println("2) Two sliders");
            System.out.println("3) Three sliders");
            System.out.print("Your choice: ");

            String choice2 = scan.nextLine();

            switch(choice2){
                case "1":
                    numOfSliders = 1;
                    condition2 = false;
                    break;
                case "2":
                    numOfSliders = 2;
                    condition2 = false;
                    break;
                case "3":
                    numOfSliders = 3;
                    condition2 = false;
                    break;
                default:
                    System.out.println("Invalid input, please try again.");
                    break;
            }
        }
        Burger newBurger = new Burger(numOfSliders, bunType);

        newBurger.addTopping(proteinInput());

    }

    public static void displayAddDrinkMenu(){

    }

    public static void displayAddSideMenu(){

    }

    public static void displayCheckoutMenu(){

    }

    public static Topping proteinInput(){
        String proteinInput = "";
        boolean proteinExtra = false;
        boolean condition = true;

        while(condition){
            System.out.println("Please select your protein (minimum 1)");
            System.out.println("1) Beef");
            System.out.println("2) Turkey");
            System.out.println("3) Grilled Chicken");
            System.out.println("4) Impossible (Vegan)");
            System.out.println("5) Veggie");
            System.out.print("Your choice: ");

            String choice3 = scan.nextLine();
            switch(choice3){
                case "1":
                    proteinInput = "Beef";
                    proteinExtra = extraInput();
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
                default:
                    System.out.println("Invalid input, please try again.");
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
            System.out.println("Please select your cheese");
            System.out.println("1) American");
            System.out.println("2) Cheddar");
            System.out.println("3) Pepperjack");
            System.out.println("4) Provolone");
            System.out.println("5) Blue Cheese");
            System.out.print("Your choice: ");

            String choice3 = scan.nextLine();
            switch(choice3){
                case "1":
                    cheeseInput = "Beef";
                    cheeseExtra = extraInput();
                    condition = false;
                    break;
                case "2":
                    cheeseInput = "Turkey";
                    cheeseExtra = extraInput();
                    condition = false;
                    break;
                case "3":
                    cheeseInput = "Grilled Chicken";
                    cheeseExtra = extraInput();
                    condition = false;
                    break;
                case "4":
                    cheeseInput = "Impossible";
                    cheeseExtra = extraInput();
                    condition = false;
                    break;
                case "5":
                    cheeseInput = "Veggie";
                    cheeseExtra = extraInput();
                    condition = false;
                    break;
                default:
                    System.out.println("Invalid input, please try again.");
                    break;
            }
        }
        Topping newTopping = new Protein(proteinInput, proteinExtra);
        return newTopping;
    }

    public static boolean extraInput(){
        boolean condition = true;
        boolean extra = false;

        while(condition){
            System.out.println("Would you like extra?");
            System.out.println("1) Yes");
            System.out.println("2) No");
            System.out.print("Your choice: ");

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
                    System.out.println("Invalid input, please try again.");
                    break;
            }
        }
        return extra;
    }
}
