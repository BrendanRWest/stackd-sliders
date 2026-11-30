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

    }

    public static void displayAddDrinkMenu(){

    }

    public static void displayAddSideMenu(){

    }

    public static void displayCheckoutMenu(){

    }
}
