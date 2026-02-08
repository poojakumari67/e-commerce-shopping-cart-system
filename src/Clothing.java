public class Clothing extends Product {
    public Clothing(String name, double price) {
        super(name, price);
    }

    @Override
    public double calculatePrice() {
        // Clothing has 5% Tax
        return getPrice() + (getPrice() * 0.05);
    }
}
