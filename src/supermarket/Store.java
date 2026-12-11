package supermarket;

import java.util.HashMap;
import java.util.Map;

public class Store {

    private final String storeId;
    private final String name;
    private final Map<String, Integer> stock;

    public Store(String storeId, String name) {

        this.storeId = storeId;
        this.name = name;
        this.stock = new HashMap<>();
    }

    public String getStoreId() {
        return storeId;
    }

    public String getName() {
        return name;
    }

    public int getStock(String productId) {
        return stock.getOrDefault(productId, 0);
    }

    public void updateStock(String productId, int quantity) {

        if (quantity < 0) {
            throw new IllegalArgumentException(
                    "Stock cannot be negative");
        }

        stock.put(productId, quantity);
    }

    public void addStock(String productId, int quantity) {

        if (quantity < 0) {
            throw new IllegalArgumentException(
                    "Quantity cannot be negative");
        }

        stock.merge(productId, quantity, Integer::sum);
    }

    public Map<String, Integer> getAllStock() {
        return new HashMap<>(stock);
    }

    @Override
    public String toString() {

        return "Store ID: " + storeId
                + " | Store Name: " + name
                + " | Inventory: " + stock;
    }
}
