import java.util.Scanner;

// Lab 1 Q1: guess the favourite number using if / else-if / else
public class Lab1Q1GuessNumber {
    public static void main(String[] args) {
        final int FAVOURITE = 7;              // 'final' = constant, can't be changed
        Scanner sc = new Scanner(System.in);

        System.out.print("Guess my favorite number (between 1 and 10): ");
        int guess = sc.nextInt();

        if (guess == FAVOURITE) {
            System.out.println("True! My favourite number was guessed by you.");
        } else if (guess < FAVOURITE) {
            System.out.println("Too low! Try a larger number.");
        } else {
            System.out.println("Too high! Try a smaller number.");
        }
        sc.close();
    }
}
