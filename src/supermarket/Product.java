package supermarket;

public class Product {

    private final String productId;
    private String name;
    private String category;
    private String supplier;
    private double price;
    private int demand;

    public Product(String productId, String name,
                   String category, String supplier,
                   double price) {

        if (productId == null || productId.isBlank()
                || name == null || name.isBlank()
                || price < 0) {
            throw new IllegalArgumentException(
                    "Invalid product information");
        }

        this.productId = productId;
        this.name = name;
        this.category = category;
        this.supplier = supplier;
        this.price = price;
        this.demand = 0;
    }

    public String getProductId() {
        return productId;
    }

    public String getName() {
        return name;
    }

    public String getCategory() {
        return category;
    }

    public String getSupplier() {
        return supplier;
    }

    public double getPrice() {
        return price;
    }

    public int getDemand() {
        return demand;
    }

    public void recordSale(int quantity) {

        if (quantity <= 0) {
            throw new IllegalArgumentException(
                    "Sale quantity must be positive");
        }

        demand += quantity;
    }

    public void setDemand(int demand) {

        if (demand < 0) {
            throw new IllegalArgumentException(
                    "Demand cannot be negative");
        }

        this.demand = demand;
    }

    @Override
    public String toString() {

        return "Product ID: " + productId
                + " | Name: " + name
                + " | Category: " + category
                + " | Supplier: " + supplier
                + " | Price: £" + price
                + " | Demand: " + demand;
    }
}
