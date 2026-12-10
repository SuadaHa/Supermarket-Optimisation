
package supermarket;

import java.time.LocalDateTime;
import java.util.Scanner;

public class Main {

    private static final Scanner sc = new Scanner(System.in);
    private static final InventoryManager manager =
            new InventoryManager();
    private static final AllocationEngine engine =
            new AllocationEngine();
    private static final DemandAnalysis demand =
            new DemandAnalysis();
    private static final PerformanceTester tester =
            new PerformanceTester();

    public static void main(String[] args) {

        while (true) {

            System.out.println("\n1 Add Product");
            System.out.println("2 Add Store");
            System.out.println("3 Add Centre");
            System.out.println("4 Add Centre Stock");
            System.out.println("5 Submit Request");
            System.out.println("6 Process Requests");
            System.out.println("7 Record Sale");
            System.out.println("8 Display Inventory");
            System.out.println("9 Demand Analysis");
            System.out.println("10 Performance Tests");
            System.out.println("11 Exit");

            int choice = readInt("Choice: ");

            try {
                switch (choice) {
                    case 1 -> addProduct();
                    case 2 -> manager.addStore(new Store(
                            readText("Store ID: "),
                            readText("Store name: ")));
                    case 3 -> manager.addCentre(
                            new DistributionCentre(
                                    readText("Centre ID: "),
                                    readText("Location: ")));
                    case 4 -> addCentreStock();
                    case 5 -> submitRequest();
                    case 6 -> engine.processRequests(manager);
                    case 7 -> recordSale();
                    case 8 -> displayInventory();
                    case 9 -> displayDemand();
                    case 10 -> tester.runTests();
                    case 11 -> {
                        sc.close();
                        return;
                    }
                    default -> System.out.println("Invalid option");
                }
            } catch (IllegalArgumentException |
                     IllegalStateException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    private static void addProduct() {

        manager.addProduct(new Product(
                readText("Product ID: "),
                readText("Name: "),
                readText("Category: "),
                readText("Supplier: "),
                readDouble("Price: ")));
    }

    private static void addCentreStock() {

        DistributionCentre centre =
                manager.getCentre(readText("Centre ID: "));

        String product = readText("Product ID: ");
        int quantity = readInt("Quantity: ");

        if (centre == null || manager.searchProduct(product) == null) {
            throw new IllegalArgumentException("Not found");
        }

        centre.addStock(product, quantity);
    }

    private static void submitRequest() {

        String id = readText("Request ID: ");
        String storeId = readText("Store ID: ");
        String productId = readText("Product ID: ");

        Store store = manager.getStore(storeId);

        if (store == null || manager.searchProduct(productId) == null) {
            throw new IllegalArgumentException("Not found");
        }

        int quantity = readInt("Quantity: ");
        int stock = store.getStock(productId);
        int expected = readInt("Expected demand: ");

        StockRequest.Priority priority =
                StockRequest.Priority.valueOf(
                        readText("Priority: ").toUpperCase());

        StockRequest request = new StockRequest(
                id, storeId, productId, quantity,
                stock, expected, priority,
                LocalDateTime.now().plusDays(1));

        engine.submitRequest(request);
    }

    private static void recordSale() {

        demand.recordSale(
                manager,
                readText("Store ID: "),
                readText("Product ID: "),
                readInt("Quantity sold: "));
    }

    private static void displayInventory() {

        manager.getProducts().forEach(System.out::println);
        manager.getStores().forEach(System.out::println);
        manager.getCentres().forEach(System.out::println);
    }

    private static void displayDemand() {

        demand.getHighestDemandProducts(manager)
                .forEach(System.out::println);
    }

    private static int readInt(String message) {
        System.out.print(message);
        return Integer.parseInt(sc.nextLine());
    }

    private static double readDouble(String message) {
        System.out.print(message);
        return Double.parseDouble(sc.nextLine());
    }

    private static String readText(String message) {
        System.out.print(message);
        return sc.nextLine().trim();
    }
}