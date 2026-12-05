import java.util.Scanner;

// Lab 1 · Demo 4: the nextInt() + nextLine() bug.
// Run it once as is (bug: name comes out EMPTY), then uncomment the FIX line and run again.
public class Lab1D4NextLineBug {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter your age: ");
        int age = sc.nextInt(); // reads 20, leaves the Enter (newline) in the buffer

        sc.nextLine(); // <-- FIX: uncomment to eat the leftover newline

        System.out.print("Enter your full name: ");
        String name = sc.nextLine(); // without the fix this reads the leftover "" instantly

        System.out.println("Name = [" + name + "], age = " + age);
        sc.close();
    }
}
