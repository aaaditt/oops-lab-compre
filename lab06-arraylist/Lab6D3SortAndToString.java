import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

// Lab 6 · Demo 3: Collections utilities + why you override toString()
public class Lab6D3SortAndToString {
    public static void main(String[] args) {
        ArrayList<String> names = new ArrayList<>(Arrays.asList("Zara", "Arjun", "Meera"));
        Collections.sort(names);
        System.out.println("sorted   : " + names);
        Collections.reverse(names);
        System.out.println("reversed : " + names);
        System.out.println("max      : " + Collections.max(names));

        ArrayList<Item6> plain = new ArrayList<>();
        plain.add(new Item6("Pen", 10));
        System.out.println("\nwithout toString : " + plain);       // Item6@1b6d3586

        ArrayList<Product> products = new ArrayList<>();
        products.add(new Product("Pen", 10));
        products.add(new Product("Book", 250));
        System.out.println("with toString    : " + products);

        double total = 0;
        for (Product p : products) total += p.price;
        System.out.println("total price      : " + total);
    }
}

class Item6 {
    String name; double price;
    Item6(String name, double price) { this.name = name; this.price = price; }
}

class Product {
    String name; double price;
    Product(String name, double price) { this.name = name; this.price = price; }

    @Override
    public String toString() { return name + "(" + price + ")"; }
}
