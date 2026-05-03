import java.time.LocalDate;
import java.util.List;

public class Order {
    private LocalDate date;
    private Customer customer;
    private List<Item> items;

    public Order(LocalDate date, Customer customer, List<Item> items) throws EmptyValueException {
        if (date == null) throw new EmptyValueException("Date cannot be empty");
        if (customer == null) throw new EmptyValueException("Customer cannot be empty");
        if (items == null || items.isEmpty()) throw new EmptyValueException("Order must contain at least one item");
        this.date = date;
        this.customer = customer;
        this.items = items;
    }

    public LocalDate getDate() { return date; }
    public Customer getCustomer() { return customer; }
    public List<Item> getItems() { return items; }

    public double getTotalPrice() {
        double total = 0;
        for (Item item : items) {
            total += item.getTotalPrice();
        }
        return total;
    }
}
