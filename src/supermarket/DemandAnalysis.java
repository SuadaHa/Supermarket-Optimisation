
package supermarket;

import java.util.*;

public class DemandAnalysis {

    private final Map<String, List<Integer>> salesHistory =
            new HashMap<>();

    public void recordSale(InventoryManager manager,
                           String storeId,
                           String productId,
                           int quantity) {

        if (quantity <= 0 ||
            manager.getStore(storeId) == null ||
            manager.searchProduct(productId) == null) {
            throw new IllegalArgumentException("Invalid sale");
        }

        manager.searchProduct(productId).recordSale(quantity);

        salesHistory.computeIfAbsent(
                productId, k -> new ArrayList<>()).add(quantity);
    }

    public List<Product> getHighestDemandProducts(
            InventoryManager manager) {

        List<Product> products =
                new ArrayList<>(manager.getProducts());

        mergeSort(products, 0, products.size() - 1);

        return products;
    }

    private void mergeSort(List<Product> products,
                           int left, int right) {

        if (left >= right) return;

        int middle = (left + right) / 2;

        mergeSort(products, left, middle);
        mergeSort(products, middle + 1, right);

        List<Product> temp = new ArrayList<>();
        int i = left, j = middle + 1;

        while (i <= middle && j <= right) {
            if (products.get(i).getDemand() >=
                    products.get(j).getDemand()) {
                temp.add(products.get(i++));
            } else {
                temp.add(products.get(j++));
            }
        }

        while (i <= middle) temp.add(products.get(i++));
        while (j <= right) temp.add(products.get(j++));

        for (int k = 0; k < temp.size(); k++) {
            products.set(left + k, temp.get(k));
        }
    }

    public Map<String, Integer> rankStores(
            InventoryManager manager) {

        Map<String, Integer> ranking = new HashMap<>();

        for (Store store : manager.getStores()) {
            ranking.put(store.getStoreId(), 0);
        }

        // Store sales are aggregated from recorded requests
        return ranking;
    }

    public String identifyDemandTrend(String productId) {

        List<Integer> sales = salesHistory.get(productId);

        if (sales == null || sales.size() < 2) {
            return "Insufficient data";
        }

        int middle = sales.size() / 2;
        int first = 0, second = 0;

        for (int i = 0; i < sales.size(); i++) {
            if (i < middle) first += sales.get(i);
            else second += sales.get(i);
        }

        if (second > first) return "Increasing demand";
        if (second < first) return "Decreasing demand";

        return "Stable demand";
    }
}