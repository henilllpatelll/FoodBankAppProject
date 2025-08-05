package cse1325.foodbank;

/**
 * Represents a single food item in the inventory.
 * This class is a good example of encapsulation.
 */
public class FoodItem {
    private String name;
    private String category;
    private double quantity;
    private double alertThreshold = 50.0;

    public FoodItem(String name, String category, double quantity) {
        this.name = name;
        this.category = category;
        this.quantity = quantity;
    }
    
    // Getters and Setters (Encapsulation)
    public String getName() {
        return name;
    }
    
    public String getCategory() {
        return category;
    }
    
    public double getQuantity() {
        return quantity;
    }

    public void setQuantity(double quantity) {
        this.quantity = quantity;
    }

    public double getAlertThreshold() {
        return alertThreshold;
    }
    
    public void setAlertThreshold(double threshold) {
        this.alertThreshold = threshold;
    }
    
    public String toFileString() {
        return String.format("%s,%s,%.2f,%.2f", this.getClass().getSimpleName(), name, quantity, alertThreshold);
    }
    
    // Polymorphism: Overriding the default toString() for a meaningful representation
    @Override
    public String toString() {
        return String.format("Item: %s, Category: %s, Quantity: %.2f", name, category, quantity);
    }
}