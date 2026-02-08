import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // The Cart can hold ANY type of product (Polymorphism)
        ArrayList<Product> cart = new ArrayList<>();

        // The Shop Inventory (Just for display)
        ArrayList<Product> shop = new ArrayList<>();
        shop.add(new Electronics("Samsung TV", 500.00)); // Index 0
        shop.add(new Electronics("iPhone 15", 999.00));  // Index 1
        shop.add(new Clothing("Nike T-Shirt", 25.00));   // Index 2
        shop.add(new Clothing("Denim Jeans", 60.00));    // Index 3

        while (true) {
            System.out.println("\n=== AMAZON LITE CART SYSTEM ===");
            System.out.println("1. View Products");
            System.out.println("2. Add to Cart");
            System.out.println("3. View Cart & Checkout");
            System.out.println("4. Exit");
            System.out.print("Choose option: ");

            int choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    System.out.println("\n--- Available Products ---");
                    for (int i = 0; i < shop.size(); i++) {
                        // Display Index so user can choose easily
                        System.out.println(i + ". " + shop.get(i).getName() + " ($" + shop.get(i).getPrice() + ")");
                    }
                    break;

                case 2:
                    System.out.print("Enter Product Number (0-3): ");
                    int index = scanner.nextInt();
                    if (index >= 0 && index < shop.size()) {
                        Product selected = shop.get(index);
                        cart.add(selected);
                        System.out.println("Added: " + selected.getName());
                    } else {
                        System.out.println("Invalid Product Number!");
                    }
                    break;


case 3:
                    if (cart.isEmpty()) {
                        System.out.println("Your cart is empty!");
                    } else {
                        System.out.println("\n--- YOUR BILL ---");
                        double grandTotal = 0;
                        for (Product p : cart) {
                            double finalPrice = p.calculatePrice(); // Calls the specific tax logic
                            System.out.println(p.getName() + " | Final Cost (inc. Tax): $" + String.format("%.2f", finalPrice));
                            grandTotal += finalPrice;
                        }
                        System.out.println("---------------------------");
                        System.out.println("TOTAL TO PAY: $" + String.format("%.2f", grandTotal));
                        System.out.println("---------------------------");

                        // Option to clear cart
                        System.out.print("Pay now? (1 for Yes, 2 for No): ");
                        int pay = scanner.nextInt();
                        if (pay == 1) {
                            System.out.println("Payment Successful! Thank you.");
                            cart.clear(); // Empty the cart
                        }
                    }
                    break;

                case 4:
                    System.out.println("Exiting App...");
                    return;

                default:
                    System.out.println("Invalid Option");
            }
        }
    }
}