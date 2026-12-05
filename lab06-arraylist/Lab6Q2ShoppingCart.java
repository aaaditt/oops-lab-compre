import java.util.ArrayList;
import java.util.Scanner;

// Lab 6 Q2: ArrayList<CartItem> — display, search by name, filter by quantity
public class Lab6Q2ShoppingCart {
    public static void main(String[] args) {
        // b) store items
        ArrayList<CartItem> cart = new ArrayList<>();
        cart.add(new CartItem("Laptop", 1, 45000.0));
        cart.add(new CartItem("Mouse", 3, 500.0));
        cart.add(new CartItem("Keyboard", 2, 1500.0));
        cart.add(new CartItem("Headphones", 4, 2000.0));
        cart.add(new CartItem("Monitor", 1, 12000.0));

        // c) display all
        System.out.println("Cart Items:");
        System.out.printf("%-12s %5s %10s %10s%n", "Product", "Qty", "Unit", "Total");
        for (CartItem item : cart) {
            System.out.printf("%-12s %5d %10.1f %10.1f%n",
                    item.getProductName(), item.getQuantity(), item.getPrice(), item.getTotal());
        }

        // d) search by product name
        Scanner sc = new Scanner(System.in);
        System.out.print("\nEnter product name to search: ");
        String target = sc.nextLine();

        CartItem found = null;
        for (CartItem item : cart) {
            if (item.getProductName().equalsIgnoreCase(target)) {
                found = item;
                break;
            }
        }
        if (found != null) {
            System.out.println("Found Item -> " + found.getProductName()
                    + " Qty: " + found.getQuantity()
                    + " Unit Price: " + found.getPrice()
                    + " Total: " + found.getTotal());
        } else {
            System.out.println("Item \"" + target + "\" not found in cart.");
        }

        // e) filter quantity > 2
        System.out.println("\nItems with Quantity > 2:");
        for (CartItem item : cart) {
            if (item.getQuantity() > 2) {
                System.out.println(item.getProductName() + " Qty: " + item.getQuantity()
                        + " Total: " + item.getTotal());
            }
        }
        sc.close();
    }
}

class CartItem {
    private String productName;
    private int quantity;
    private double price;

    CartItem(String productName, int quantity, double price) {
        this.productName = productName;
        this.quantity = quantity;
        this.price = price;
    }

    String getProductName() { return productName; }
    int getQuantity() { return quantity; }
    double getPrice() { return price; }
    double getTotal() { return quantity * price; }
}
