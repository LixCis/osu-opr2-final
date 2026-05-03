public class Item {
    private Product product;
    private int quantity;

    public Item(Product product, int quantity) throws EmptyValueException, NegativeValueException {
        if (product == null) throw new EmptyValueException("Product cannot be empty");
        if (quantity <= 0) throw new NegativeValueException("Quantity must be greater than zero");
        this.product = product;
        this.quantity = quantity;
    }

    public Product getProduct() { return product; }
    public int getQuantity() { return quantity; }
    public double getTotalPrice() { return product.getPrice() * quantity; }
}
