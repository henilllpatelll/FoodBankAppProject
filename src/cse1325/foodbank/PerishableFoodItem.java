package cse1325.foodbank;

import java.time.LocalDate;

/**
 * A specialized food item that is perishable.
 * This class demonstrates inheritance from the FoodItem base class.
 */
public class PerishableFoodItem extends FoodItem {
    private LocalDate expirationDate;
    
    public PerishableFoodItem(String name, String category, double quantity, String expirationDate) {
        super(name, category, quantity);
        this.expirationDate = LocalDate.parse(expirationDate);
    }
    
    public LocalDate getExpirationDate() {
        return expirationDate;
    }

    public boolean isExpired() {
        return LocalDate.now().isAfter(expirationDate);
    }
    
    // Polymorphism: Overriding the parent's toString() to add more info
    @Override
    public String toString() {
        return super.toString() + ", Expiration Date: " + expirationDate + 
               (isExpired() ? " (EXPIRED)" : "");
    }

    @Override
    public String toFileString() {
        return String.format("%s,%s,%.2f,%.2f,%s", this.getClass().getSimpleName(), getName(), getQuantity(), getAlertThreshold(), expirationDate);
    }
}