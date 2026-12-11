
package supermarket;

import java.util.*;

public class AllocationEngine {

    private final PriorityQueue<StockRequest> pendingRequests;
    private final List<StockRequest> completedRequests;

    public AllocationEngine() {
        pendingRequests = new PriorityQueue<>(
            Comparator.comparing(StockRequest::getPriority)
                .reversed()
                .thenComparing(StockRequest::getDeadline)
        );

        completedRequests = new ArrayList<>();
    }

    public void submitRequest(StockRequest request) {
        if (request == null) {
            throw new IllegalArgumentException("Invalid request");
        }
        pendingRequests.offer(request);
    }

    public void processRequests(InventoryManager manager) {

        PriorityQueue<StockRequest> queue =
                new PriorityQueue<>(pendingRequests);

        pendingRequests.clear();

        while (!queue.isEmpty()) {

            StockRequest request = queue.poll();

            Store store = manager.getStore(request.getStoreId());

            if (store == null) {
                pendingRequests.offer(request);
                continue;
            }

            int remaining = request.getRemainingQuantity();

            for (DistributionCentre centre : manager.getCentres()) {

                int available = centre.getStock(request.getProductId());
                int allocated = Math.min(remaining, available);

                if (allocated > 0 &&
                    centre.removeStock(request.getProductId(), allocated)) {

                    store.addStock(request.getProductId(), allocated);
                    request.allocate(allocated);
                    remaining -= allocated;
                }

                if (remaining == 0) break;
            }

            if (request.isFulfilled()) {
                completedRequests.add(request);
            } else {
                pendingRequests.offer(request);
            }
        }
    }

    public List<StockRequest> getPendingRequests() {
        return new ArrayList<>(pendingRequests);
    }

    public List<StockRequest> getCompletedRequests() {
        return new ArrayList<>(completedRequests);
    }

    public int getPendingCount() {
        return pendingRequests.size();
    }

    public int getCompletedCount() {
        return completedRequests.size();
    }
}
