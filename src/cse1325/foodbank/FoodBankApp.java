package cse1325.foodbank;

import java.util.InputMismatchException;
import java.util.Scanner;
import java.io.IOException;

/**
 * The main application for the Food Bank Inventory Management System.
 * This class handles the user interface and orchestrates all operations.
 *
 * @author [Your Name]
 * @version 1.0
 */
public class FoodBankApp {
    private Scanner scanner = new Scanner(System.in);
    private Inventory inventory = new Inventory();
    private final String INVENTORY_FILE = "inventory.txt";

    public static void main(String[] args) {
        FoodBankApp app = new FoodBankApp();
        app.runApp();
    }

    public void runApp() {
        System.out.println("Welcome to the Food Bank Inventory Management System!");
        try {
            inventory.loadInventory(INVENTORY_FILE);
            System.out.println("Inventory loaded from " + INVENTORY_FILE);
        } catch (IOException e) {
            System.out.println("No existing inventory file found. Starting with an empty inventory.");
        }

        boolean running = true;
        while (running) {
            displayMenu();
            try {
                int choice = scanner.nextInt();
                scanner.nextLine(); // Consume newline

                switch (choice) {
                    case 1:
                        addFoodItem();
                        break;
                    case 2:
                        displayInventory();
                        break;
                    case 3:
                        checkLowStockAlerts();
                        break;
                    case 4:
                        logDonation();
                        break;
                    case 5:
                        trackDistribution();
                        break;
                    case 6:
                        try {
                            inventory.saveInventory(INVENTORY_FILE);
                            System.out.println("Inventory saved to " + INVENTORY_FILE);
                        } catch (IOException e) {
                            System.err.println("Error saving inventory: " + e.getMessage());
                        }
                        running = false;
                        System.out.println("Exiting the application. Goodbye!");
                        break;
                    default:
                        System.out.println("Invalid choice. Please enter a number between 1 and 6.");
                }
            } catch (InputMismatchException e) {
                System.out.println("Invalid input. Please enter a valid number.");
                scanner.nextLine(); // Clear the invalid input
            } catch (Exception e) {
                System.err.println("An unexpected error occurred: " + e.getMessage());
            }
        }
    }

    private void displayMenu() {
        System.out.println("\n--- Main Menu ---");
        System.out.println("1. Add a new food item");
        System.out.println("2. Display current inventory");
        System.out.println("3. Check for low stock alerts");
        System.out.println("4. Log a new donation");
        System.out.println("5. Track a distribution");
        System.out.println("6. Exit and save");
        System.out.print("Enter your choice: ");
    }

    private void addFoodItem() {
        System.out.println("\n--- Add New Food Item ---");
        System.out.print("Enter item name: ");
        String name = scanner.nextLine();
        System.out.print("Enter category (e.g., 'Canned Goods', 'Produce'): ");
        String category = scanner.nextLine();
        System.out.print("Is this a perishable item? (yes/no): ");
        boolean isPerishable = scanner.nextLine().equalsIgnoreCase("yes");

        if (isPerishable) {
            System.out.print("Enter quantity: ");
            double quantity = scanner.nextDouble();
            scanner.nextLine();
            System.out.print("Enter expiration date (YYYY-MM-DD): ");
            String expDate = scanner.nextLine();
            inventory.addItem(new PerishableFoodItem(name, category, quantity, expDate));
        } else {
            System.out.print("Enter quantity: ");
            double quantity = scanner.nextDouble();
            scanner.nextLine();
            inventory.addItem(new FoodItem(name, category, quantity));
        }
        System.out.println("Food item added successfully!");
    }

    private void displayInventory() {
        System.out.println("\n--- Current Inventory ---");
        inventory.displayInventory();
    }
    
    private void checkLowStockAlerts() {
        System.out.println("\n--- Low Stock Alerts ---");
        inventory.generateLowStockAlerts();
    }
    
    private void logDonation() {
        System.out.println("\n--- Log a Donation ---");
        System.out.print("Enter donor name: ");
        String donor = scanner.nextLine();
        System.out.print("Enter item name to donate: ");
        String itemName = scanner.nextLine();
        System.out.print("Enter quantity: ");
        double quantity = scanner.nextDouble();
        scanner.nextLine();
        
        try {
            inventory.logDonation(donor, itemName, quantity);
            System.out.println("Donation logged and inventory updated.");
        } catch (IllegalArgumentException e) {
            System.err.println("Error: " + e.getMessage());
        }
    }
    
    private void trackDistribution() {
        System.out.println("\n--- Track a Distribution ---");
        System.out.print("Enter recipient name: ");
        String recipient = scanner.nextLine();
        System.out.print("Enter item name to distribute: ");
        String itemName = scanner.nextLine();
        System.out.print("Enter quantity: ");
        double quantity = scanner.nextDouble();
        scanner.nextLine();
        
        try {
            inventory.trackDistribution(recipient, itemName, quantity);
            System.out.println("Distribution tracked and inventory updated.");
        } catch (IllegalArgumentException e) {
            System.err.println("Error: " + e.getMessage());
        }
    }
}