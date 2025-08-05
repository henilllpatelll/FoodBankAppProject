package cse1325.foodbank;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/**
 * Manages the inventory of all food items.
 * Demonstrates the use of a List collection and file handling for persistence.
 */
public class Inventory {
    private List<FoodItem> items = new ArrayList<>();

    // File Handling: Saves the current inventory to a text file
    public void saveInventory(String filename) throws IOException {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filename))) {
            for (FoodItem item : items) {
                writer.write(item.toFileString());
                writer.newLine();
            }
        }
    }
    
    // File Handling: Loads the inventory from a text file
    public void loadInventory(String filename) throws IOException {
        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length >= 4) {
                    String className = parts[0];
                    String name = parts[1];
                    double quantity = Double.parseDouble(parts[2]);
                    double threshold = Double.parseDouble(parts[3]);

                    FoodItem item;
                    if (className.equals("PerishableFoodItem") && parts.length > 4) {
                        item = new PerishableFoodItem(name, "Produce", quantity, parts[4]);
                    } else {
                        item = new FoodItem(name, "General", quantity);
                    }
                    item.setAlertThreshold(threshold);
                    items.add(item);
                }
            }
        }
    }

    public void addItem(FoodItem item) {
        items.add(item);
    }
    
    public void displayInventory() {
        if (items.isEmpty()) {
            System.out.println("Inventory is empty.");
        } else {
            for (FoodItem item : items) {
                System.out.println(item.toString());
            }
        }
    }
    
    public void generateLowStockAlerts() {
        boolean hasAlerts = false;
        for (FoodItem item : items) {
            if (item.getQuantity() < item.getAlertThreshold()) {
                System.out.println("ALERT: " + item.getName() + " is running low! Current quantity: " + item.getQuantity());
                hasAlerts = true;
            }
        }
        if (!hasAlerts) {
            System.out.println("No low stock alerts at this time.");
        }
    }
    
    // Method for logging a donation
    public void logDonation(String donor, String itemName, double quantity) {
        FoodItem item = findItemByName(itemName);
        if (item == null) {
            // Demonstrate creating a new item on the fly for donation if it doesn't exist
            System.out.println("Item not found. Adding a new item for the donation.");
            item = new FoodItem(itemName, "General", quantity);
            addItem(item);
        } else {
            // Method overloading: a method for updating stock
            item.setQuantity(item.getQuantity() + quantity);
        }
        System.out.println("Donation from " + donor + " logged successfully.");
    }
    
    // Method for tracking a distribution
    public void trackDistribution(String recipient, String itemName, double quantity) {
        FoodItem item = findItemByName(itemName);
        if (item == null) {
            throw new IllegalArgumentException("Item '" + itemName + "' not found in inventory.");
        }
        if (item.getQuantity() < quantity) {
            throw new IllegalArgumentException("Insufficient stock for '" + itemName + "'. Available: " + item.getQuantity());
        }
        item.setQuantity(item.getQuantity() - quantity);
        System.out.println("Distribution to " + recipient + " logged successfully.");
    }
    
    // Helper method to find an item in the list
    private FoodItem findItemByName(String name) {
        for (FoodItem item : items) {
            if (item.getName().equalsIgnoreCase(name)) {
                return item;
            }
        }
        return null;
    }
}