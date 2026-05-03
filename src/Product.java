public class Product {
    private String name;
    private double price;

    public Product(String name, double price) throws EmptyValueException, ShortProductNameException, NegativeValueException {
        if (name == null || name.isEmpty()) throw new EmptyValueException("Product name cannot be empty");
        if (name.length() < 3) throw new ShortProductNameException("Product name must have at least 3 characters");
        if (price < 0) throw new NegativeValueException("Price cannot be negative");
        this.name = name;
        this.price = price;
    }

    public String getName() { return name; }
    public double getPrice() { return price; }
}
