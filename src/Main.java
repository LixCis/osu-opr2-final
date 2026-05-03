import java.io.IOException;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        List<Product> catalog = new ArrayList<>();
        List<Order> orders = new ArrayList<>();
        Scanner scanner = new Scanner(System.in);
        DateTimeFormatter dateFormat = DateTimeFormatter.ofPattern("dd.MM.yyyy");

        while (true) {
            System.out.println("\n1. Add product to catalog");
            System.out.println("2. Show all products");
            System.out.println("3. Add order");
            System.out.println("4. Show all orders");
            System.out.println("5. Show analysis");
            System.out.println("6. Export to CSV");
            System.out.println("7. Exit");
            System.out.print("Choose: ");
            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    catalog.add(OrderInput.readProduct());
                    System.out.println("Product added.");
                    break;
                case "2":
                    if (catalog.isEmpty()) {
                        System.out.println("No products.");
                    } else {
                        for (Product p : catalog) {
                            System.out.println(p.getName() + " - " + p.getPrice());
                        }
                    }
                    break;
                case "3":
                    Order order = OrderInput.readOrder(catalog);
                    if (order != null) {
                        orders.add(order);
                        System.out.println("Order added.");
                    }
                    break;
                case "4":
                    if (orders.isEmpty()) {
                        System.out.println("No orders.");
                    } else {
                        for (Order o : orders) {
                            System.out.println(o.getDate().format(dateFormat) + " | " + o.getCustomer().getName() + " | " + o.getTotalPrice());
                        }
                    }
                    break;
                case "5":
                    if (orders.isEmpty()) {
                        System.out.println("No orders.");
                    } else {
                        System.out.println("Most sold product: " + OrderAnalyzer.getMostSoldProduct(orders));
                        System.out.println("Total value: " + OrderAnalyzer.getTotalValue(orders));
                        System.out.println("Average value: " + OrderAnalyzer.getAverageValue(orders));
                    }
                    break;
                case "6":
                    try {
                        CsvExporter.export(orders, "orders.csv");
                        System.out.println("Exported to orders.csv");
                    } catch (IOException e) {
                        System.out.println("Export failed: " + e.getMessage());
                    }
                    break;
                case "7":
                    System.out.println("Goodbye.");
                    return;
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }
}
