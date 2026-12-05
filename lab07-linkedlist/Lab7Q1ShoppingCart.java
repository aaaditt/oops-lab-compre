import java.util.LinkedList;
import java.util.Scanner;

// Lab 7 Q1: menu-driven ShoppingCart using LinkedList<String>
// Allowed methods per lab: add, remove, set, contains, indexOf, get
public class Lab7Q1ShoppingCart {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ShoppingCart cart = new ShoppingCart();

        System.out.print("Enter number of initial items: ");
        int n = sc.nextInt();
        sc.nextLine();                               // eat newline
        System.out.println("Enter items (one per line):");
        for (int i = 0; i < n; i++) {
            cart.addItem(sc.nextLine());
        }

        int choice;
        do {
            System.out.println("\nMenu: 1. Add item 2. Remove item 3. Update item 4. Display cart 5. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine();                           // eat newline before reading names

            switch (choice) {
                case 1:
                    System.out.print("Enter new item: ");
                    cart.addItem(sc.nextLine());
                    break;
                case 2:
                    System.out.print("Enter item to remove: ");
                    cart.removeItem(sc.nextLine());
                    break;
                case 3:
                    System.out.print("Enter position (1-based): ");
                    int pos = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter new name: ");
                    cart.updateItem(pos - 1, sc.nextLine());   // convert to 0-based index
                    break;
                case 4:
                    cart.displayCart();
                    break;
                case 5:
                    System.out.println("Program terminated.");
                    break;
                default:
                    System.out.println("Invalid choice. Enter 1-5.");
            }
        } while (choice != 5);
        sc.close();
    }
}

class ShoppingCart {
    private LinkedList<String> items = new LinkedList<>();

    void addItem(String item) {
        if (item.trim().isEmpty()) {
            System.out.println("Item name cannot be empty.");
            return;
        }
        items.add(item);
        System.out.println("Added: " + item);
    }

    void removeItem(String item) {
        if (items.size() == 0) {
            System.out.println("Cart is empty. Nothing to remove.");
        } else if (items.contains(item)) {
            items.remove(item);                       // remove(Object) -> removes first match
            System.out.println("Removed: " + item);
        } else {
            System.out.println("Item \"" + item + "\" not found in cart.");
        }
    }

    void updateItem(int index, String newName) {
        if (items.size() == 0) {
            System.out.println("Cart is empty. Nothing to update.");
        } else if (index < 0 || index >= items.size()) {
            System.out.println("Invalid position. Cart has " + items.size() + " items.");
        } else {
            String old = items.set(index, newName);   // set returns the OLD value
            System.out.println("Updated: " + old + " -> " + newName);
        }
    }

    void displayCart() {
        if (items.size() == 0) {
            System.out.println("Cart is empty.");
            return;
        }
        System.out.print("Cart: ");
        for (int i = 0; i < items.size(); i++) {
            System.out.print(items.get(i));
            if (i < items.size() - 1) System.out.print(" -> ");
        }
        System.out.println();
    }
}
