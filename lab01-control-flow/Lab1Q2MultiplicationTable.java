import java.util.Scanner;

// Lab 1 Q2: multiplication table — shown with ALL THREE loop types
public class Lab1Q2MultiplicationTable {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt();

        System.out.println("Multiplication table of " + n + " (for loop):");
        for (int i = 1; i <= 10; i++) {
            System.out.println(n + " x " + i + " = " + (n * i));
        }

        System.out.println("\n(while loop):");
        int j = 1;
        while (j <= 10) {
            System.out.println(n + " x " + j + " = " + (n * j));
            j++;
        }

        System.out.println("\n(do-while loop):");
        int k = 1;
        do {
            System.out.println(n + " x " + k + " = " + (n * k));
            k++;
        } while (k <= 10);   // <- semicolon required after do-while

        sc.close();
    }
}
