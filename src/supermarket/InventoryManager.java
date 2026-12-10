
package supermarket;

import java.util.*;

public class InventoryManager {

    // Main data structures
    private final Map<String, Product> products;
    private final Map<String, Store> stores;
    private final Map<String, DistributionCentre> centres;

    // Constructor
    public InventoryManager() {

        products = new HashMap<>();
        stores = new HashMap<>();
        centres = new HashMap<>();
    }

    // Add a new product
    public void addProduct(Product product) {

        if (product == null) {
            throw new IllegalArgumentException("Product cannot be null");
        }

        if (products.putIfAbsent(
                product.getProductId(), product) != null) {

            throw new IllegalArgumentException(
                    "Product already exists");
        }
    }

    // Remove a product
    public void removeProduct(String productId) {

        products.remove(productId);
    }

    // Search for a product
    public Product searchProduct(String productId) {

        return products.get(productId);
    }

    // Add a new store
    public void addStore(Store store) {

        if (store == null) {
            throw new IllegalArgumentException("Store cannot be null");
        }

        if (stores.putIfAbsent(
                store.getStoreId(), store) != null) {

            throw new IllegalArgumentException(
                    "Store already exists");
        }
    }

    // Add a distribution centre
    public void addCentre(DistributionCentre centre) {

        if (centre == null) {
            throw new IllegalArgumentException("Centre cannot be null");
        }

        if (centres.putIfAbsent(
                centre.getCentreId(), centre) != null) {

            throw new IllegalArgumentException(
                    "Distribution centre already exists");
        }
    }

    // Find a store
    public Store getStore(String storeId) {

        return stores.get(storeId);
    }

    // Find a distribution centre
    public DistributionCentre getCentre(String centreId) {

        return centres.get(centreId);
    }

    // Return all products
    public Collection<Product> getProducts() {

        return Collections.unmodifiableCollection(
                products.values());
    }

    // Return all stores
    public Collection<Store> getStores() {

        return Collections.unmodifiableCollection(
                stores.values());
    }

    // Return all distribution centres
    public Collection<DistributionCentre> getCentres() {

        return Collections.unmodifiableCollection(
                centres.values());
    }

    // Search products by category
    public List<Product> searchCategory(String category) {

        List<Product> result = new ArrayList<>();

        for (Product product : products.values()) {

            if (product.getCategory().equalsIgnoreCase(category)) {
                result.add(product);
            }
        }

        return result;
    }

    // Find products with demand above a threshold
    public List<Product> searchHighDemand(int minimumDemand) {

        List<Product> result = new ArrayList<>();

        for (Product product : products.values()) {

            if (product.getDemand() >= minimumDemand) {
                result.add(product);
            }
        }

        return result;
    }

    // Find distribution centres holding a product
    public List<String> findCentresWithProduct(String productId) {

        List<String> result = new ArrayList<>();

        for (DistributionCentre centre : centres.values()) {

            if (centre.getStock(productId) > 0) {
                result.add(centre.getCentreId());
            }
        }

        return result;
    }

    // Update store stock
    public void updateStoreStock(
            String storeId,
            String productId,
            int quantity) {

        Store store = stores.get(storeId);

        if (store == null || !products.containsKey(productId)) {

            throw new IllegalArgumentException(
                    "Store or product not found");
        }

        store.updateStock(productId, quantity);
    }
}
