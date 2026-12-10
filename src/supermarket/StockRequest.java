package supermarket;

import java.time.LocalDateTime;

public class StockRequest {

    // Four levels of request priority
    public enum Priority {
        LOW, MEDIUM, HIGH, CRITICAL
    }

    private final String requestId;
    private final String storeId;
    private final String productId;

    private final int quantityRequired;
    private final int currentStock;
    private final int expectedDemand;

    private final LocalDateTime deadline;
    private final LocalDateTime createdAt;

    private Priority priority;

    private int quantityAllocated;

    // Constructor
    public StockRequest(
            String requestId,
            String storeId,
            String productId,
            int quantityRequired,
            int currentStock,
            int expectedDemand,
            Priority priority,
            LocalDateTime deadline) {

        if (quantityRequired <= 0 ||
                currentStock < 0 ||
                expectedDemand < 0) {

            throw new IllegalArgumentException(
                    "Invalid request quantities");
        }

        this.requestId = requestId;
        this.storeId = storeId;
        this.productId = productId;
        this.quantityRequired = quantityRequired;
        this.currentStock = currentStock;
        this.expectedDemand = expectedDemand;
        this.priority = priority;
        this.deadline = deadline;

        this.createdAt = LocalDateTime.now();

        this.quantityAllocated = 0;
    }

    public String getRequestId() {
        return requestId;
    }

    public String getStoreId() {
        return storeId;
    }

    public String getProductId() {
        return productId;
    }

    public int getQuantityRequired() {
        return quantityRequired;
    }

    public int getCurrentStock() {
        return currentStock;
    }

    public int getExpectedDemand() {
        return expectedDemand;
    }

    public Priority getPriority() {
        return priority;
    }

    public LocalDateTime getDeadline() {
        return deadline;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public int getQuantityAllocated() {
        return quantityAllocated;
    }

    public int getRemainingQuantity() {
        return quantityRequired - quantityAllocated;
    }

    public void setPriority(Priority priority) {
        this.priority = priority;
    }

    public void allocate(int quantity) {

        if (quantity < 0 ||
                quantity > getRemainingQuantity()) {

            throw new IllegalArgumentException(
                    "Invalid allocation quantity");
        }

        quantityAllocated += quantity;
    }

    public boolean isFulfilled() {
        return quantityAllocated == quantityRequired;
    }

    @Override
    public String toString() {

        return "Request ID: " + requestId
                + " | Store: " + storeId
                + " | Product: " + productId
                + " | Required: " + quantityRequired
                + " | Allocated: " + quantityAllocated
                + " | Priority: " + priority;
    }
}