package supermarket;

import java.util.HashMap;
import java.util.Map;

public class DistributionCentre {

    private final String centreId;
    private final String location;

    private final Map<String, Integer> inventory;

    public DistributionCentre(String centreId, String location) {

        this.centreId = centreId;
        this.location = location;
        this.inventory = new HashMap<>();
    }

    public String getCentreId() {
        return centreId;
    }

    public String getLocation() {
        return location;
    }

    public int getStock(String productId) {
        return inventory.getOrDefault(productId, 0);
    }

    public void addStock(String productId, int quantity) {

        if (quantity <= 0) {
            throw new IllegalArgumentException(
                    "Quantity must be positive");
        }

        inventory.merge(productId, quantity, Integer::sum);
    }

    public boolean removeStock(String productId, int quantity) {

        if (quantity <= 0) {
            return false;
        }

        int available = getStock(productId);

        if (available < quantity) {
            return false;
        }

        inventory.put(productId, available - quantity);

        return true;
    }

    public Map<String, Integer> getInventory() {
        return new HashMap<>(inventory);
    }

    @Override
    public String toString() {

        return "Centre ID: " + centreId
                + " | Location: " + location
                + " | Inventory: " + inventory;
    }
}