import java.util.Scanner;

// Lab 3 Q1: Laptop from class diagram + Tester that finds the cheaper laptop
public class Lab3Q1Laptop {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Laptop l1 = readLaptop(sc, 1);
        Laptop l2 = readLaptop(sc, 2);

        System.out.print("Upgrade processor of Laptop 1 to: ");
        l1.upgrade(sc.next());
        System.out.print("Discount on Laptop 1 (%): ");
        l1.discount(sc.nextDouble());

        System.out.print("Upgrade processor of Laptop 2 to: ");
        l2.upgrade(sc.next());
        System.out.print("Discount on Laptop 2 (%): ");
        l2.discount(sc.nextDouble());

        System.out.println("\nLaptop 1:");
        l1.display();
        System.out.println("Laptop 2:");
        l2.display();

        // compare two objects by a field
        Laptop cheaper = (l1.getPrice() <= l2.getPrice()) ? l1 : l2;
        System.out.println("Laptop with Less Cost:");
        cheaper.display();
        sc.close();
    }

    static Laptop readLaptop(Scanner sc, int n) {
        System.out.println("Enter details of Laptop " + n + ":");
        System.out.print("Brand: ");
        String brand = sc.next();
        System.out.print("Processor: ");
        String proc = sc.next();
        System.out.print("Price: ");
        double price = sc.nextDouble();
        return new Laptop(brand, proc, price);
    }
}

class Laptop {
    private String brand;       // '-' in the diagram = private
    private String processor;
    private double price;

    public Laptop(String brand, String processor, double price) {
        this.brand = brand;
        this.processor = processor;
        this.price = price;
    }

    public void upgrade(String newProcessor) {
        processor = newProcessor;
    }

    public void discount(double percent) {
        price = price - (price * percent / 100);
    }

    public double getPrice() {   // getter so the Tester can compare prices
        return price;
    }

    public void display() {
        System.out.println("Brand: " + brand);
        System.out.println("Processor: " + processor);
        System.out.println("Price after discount: " + price);
    }
}
