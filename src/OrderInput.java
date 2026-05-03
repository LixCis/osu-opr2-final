import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class OrderInput {
    private static Scanner scanner = new Scanner(System.in);
    private static final DateTimeFormatter DATE_FORMAT = DateTimeFormatter.ofPattern("dd.MM.yyyy");

    public static Customer readCustomer() {
        while (true) {
            try {
                System.out.print("Customer name: ");
                String name = scanner.nextLine();
                System.out.print("Customer email: ");
                String email = scanner.nextLine();
                return new Customer(name, email);
            } catch (EmptyValueException | InvalidEmailException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    public static Product readProduct() {
        while (true) {
            try {
                System.out.print("Product name: ");
                String name = scanner.nextLine();
                System.out.print("Price: ");
                double price = Double.parseDouble(scanner.nextLine());
                return new Product(name, price);
            } catch (EmptyValueException | ShortProductNameException | NegativeValueException e) {
                System.out.println("Error: " + e.getMessage());
            } catch (NumberFormatException e) {
                System.out.println("Error: Please enter a valid number");
            }
        }
    }

    public static Item readItem(List<Product> catalog) {
        while (true) {
            try {
                System.out.println("Catalog:");
                for (int i = 0; i < catalog.size(); i++) {
                    Product p = catalog.get(i);
                    System.out.println("  " + i + ") " + p.getName() + " - " + p.getPrice());
                }
                System.out.print("Choose product index: ");
                int index = Integer.parseInt(scanner.nextLine());
                if (index < 0 || index >= catalog.size()) {
                    System.out.println("Error: Invalid index");
                    continue;
                }
                System.out.print("Quantity: ");
                int quantity = Integer.parseInt(scanner.nextLine());
                return new Item(catalog.get(index), quantity);
            } catch (EmptyValueException | NegativeValueException e) {
                System.out.println("Error: " + e.getMessage());
            } catch (NumberFormatException e) {
                System.out.println("Error: Please enter a valid number");
            }
        }
    }

    public static Order readOrder(List<Product> catalog) {
        if (catalog.isEmpty()) {
            System.out.println("Catalog is empty. Add a product first.");
            return null;
        }
        while (true) {
            try {
                LocalDate date = readDate();
                Customer customer = readCustomer();
                List<Item> items = new ArrayList<>();
                while (true) {
                    System.out.print("Add item? (y/n): ");
                    String answer = scanner.nextLine();
                    if (!answer.equalsIgnoreCase("y")) break;
                    items.add(readItem(catalog));
                }
                return new Order(date, customer, items);
            } catch (EmptyValueException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    private static LocalDate readDate() {
        while (true) {
            try {
                System.out.print("Order date (dd.MM.yyyy): ");
                return LocalDate.parse(scanner.nextLine(), DATE_FORMAT);
            } catch (DateTimeParseException e) {
                System.out.println("Error: Invalid date format, use dd.MM.yyyy");
            }
        }
    }
}
