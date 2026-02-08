public abstract class Product {
    private String name;
    private double price;

    public Product(String name, double price) {
        this.name = name;
        this.price = price;
    }

    public String getName() { return name; }
    public double getPrice() { return price; }

    // Abstract Method: Every product must calculate its own total price (with tax)
    public abstract double calculatePrice();

    @Override
    public String toString() {
        return name + " | Base Price: $" + price;
    }
}