/* 
 * Fallout Coffee Machine ☕💥
 * Author: Hnatyshyn Volodymyr
 * © 2026 All rights reserved
 *
 * Console-based coffee machine simulator in Java
 */

package graduation_project;

import java.util.Scanner;

class Coffee {
    String name;    // drink name
    int water;      // required water (ml)
    int milk;       // required milk (ml)
    int beans;      // required coffee beans (g)
    int price;      // cost in caps

    Coffee(String name, int water, int milk, int beans, int price) {
        this.name = name;
        this.water = water;
        this.milk = milk;
        this.beans = beans;
        this.price = price;
    }
}

class CoffeeMachine {
    private int water;
    private int milk;
    private int beans;
    private int cups;
    private int money;

    private final Scanner scanner = new Scanner(System.in);

    // Menu of available drinks
    private final Coffee[] drinks = {
            new Coffee("Nuka Espresso", 250, 0, 16, 4),
            new Coffee("Rad Latte", 350, 75, 20, 7),
            new Coffee("Rad-Cappuccino", 200, 100, 12, 6)
    };

    public CoffeeMachine(int water, int milk, int beans, int cups, int money) {
        this.water = water;
        this.milk = milk;
        this.beans = beans;
        this.cups = cups;
        this.money = money;
    }

    // Main loop for user interaction
    public void start() {
        System.out.println("=== Welcome to Vault Coffee Machine 101! ===");
        System.out.println("Pip-Boy says: 'Let's brew some atomic energy!'");

        while (true) {
            System.out.println("\nWrite action (buy, fill, take, remaining, exit):");
            String action = scanner.next();
            switch (action) {
                case "buy" -> buy();                // serve a coffee
                case "fill" -> fill();              // refill supplies
                case "take" -> take();              // collect money
                case "remaining" -> remaining();    // show remaining supplies
                case "exit" -> {                    // exit the program
                    System.out.println("Signing off. May your caps be plentiful!");
                    return;
                }
                default -> System.out.println("Vault says: 'Command unknown, try again, wanderer!'");
            }
        }
    }

    // Handle coffee purchase
    private void buy() {
        System.out.println("\nVault Menu - What brew suits your mutation today?");
        for (int i = 0; i < drinks.length; i++) {
            System.out.println((i + 1) + " - " + drinks[i].name);
        }
        System.out.println("back - to Vault main menu");

        String choice = scanner.next();
        if (choice.equals("back")) return;

        try {
            int idx = Integer.parseInt(choice) - 1;
            if (idx < 0 || idx >= drinks.length) {
                System.out.println("Vault says: 'That brew doesn't exist in this wasteland.'");
                return;
            }

            Coffee coffee = drinks[idx];

            System.out.println("How many cups do you want?");
            int quantity = scanner.nextInt();

            for (int i = 0; i < quantity; i++) {
                if (!hasResources(coffee)) break;
                makeCoffee(coffee);
            }

            // Ask for a tip after serving
            System.out.println("Would you like to leave a tip? (enter amount in caps, 0 for none):");
            int tip = scanner.nextInt();
            if (tip > 0) {
                money += tip;
                System.out.println("Thank you! The robot bartender appreciates your generosity.");
            }

        } catch (NumberFormatException e) {
            System.out.println("Vault says: 'Numbers only, Vault dweller!'");
        }
    }
    
    // Check if enough resources are available for the selected coffee
    private boolean hasResources(Coffee coffee) {
        if (water < coffee.water) {
            System.out.println("Oops! No water left. Even a Nuka-Cola can't fix this!");
            return false;
        }
        if (milk < coffee.milk) {
            System.out.println("Milk shortage! Looks like your Power Armor can't help.");
            return false;
        }
        if (beans < coffee.beans) {
            System.out.println("Not enough coffee beans! Blame the wasteland traders.");
            return false;
        }
        if (cups < 1) {
            System.out.println("No cups left! Use a Vault helmet if you must.");
            return false;
        }
        return true;
    }

    // Deduct resources and serve the coffee
    private void makeCoffee(Coffee coffee) {
        water -= coffee.water;
        milk -= coffee.milk;
        beans -= coffee.beans;
        cups--;
        money += coffee.price;
        System.out.println("Brew complete! Your " + coffee.name + " is radiating energy!");
    }

    // Refill supplies
    private void fill() {
        System.out.println("Vault Engineer: How much water are you adding?");
        water += scanner.nextInt();
        System.out.println("Milk to refill?");
        milk += scanner.nextInt();
        System.out.println("Coffee beans incoming?");
        beans += scanner.nextInt();
        System.out.println("Disposable cups? (Vault standard)");
        cups += scanner.nextInt();
        System.out.println("Vault says: Supplies updated. Ready for wasteland adventures!");
    }

    // Collect money earned from coffee sales
    private void take() {
        System.out.println("You took $" + money + ". Spend wisely in the Wasteland!");
        money = 0;
    }

    // Display remaining supplies
    private void remaining() {
        System.out.println("\n=== Vault Coffee Machine Status ===");
        System.out.println(water + " ml of water");
        System.out.println(milk + " ml of milk");
        System.out.println(beans + " g of coffee beans");
        System.out.println(cups + " disposable cups");
        System.out.println("$" + money + " of caps (money)");
        System.out.println("Keep your Pip-Boy handy!");
    }
}

// Main class to run the coffee machine
public class FalloutCoffeeMachine {
    public static void main(String[] args) {
        CoffeeMachine machine = new CoffeeMachine(400, 540, 120, 9, 550);
        machine.start();
    }
}