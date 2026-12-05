import java.util.InputMismatchException;
import java.util.Scanner;

// Lab 10 · Demo 5: keep asking until the user types a valid integer (try typing "abc" first)
public class Lab10D5InputRetry {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n;
        while (true) {
            System.out.print("Enter an integer: ");
            try {
                n = sc.nextInt();
                break;                                   // valid -> leave the loop
            } catch (InputMismatchException e) {
                System.out.println("That's not an integer, try again.");
                sc.next();                               // throw away the bad token, else infinite loop!
            }
        }
        System.out.println("You entered " + n);
        sc.close();
    }
}
