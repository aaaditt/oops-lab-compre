// Lab 1 · Demo 3: break vs continue
public class Lab1D3BreakContinue {
    public static void main(String[] args) {
        System.out.print("continue (skip evens): ");
        for (int i = 1; i <= 10; i++) {
            if (i % 2 == 0) continue;   // jump to next iteration
            System.out.print(i + " ");
        }
        System.out.println();

        System.out.print("break (stop at 5)    : ");
        for (int i = 1; i <= 10; i++) {
            if (i == 5) break;          // leave the loop completely
            System.out.print(i + " ");
        }
        System.out.println();

        System.out.print("do-while with false condition still runs once: ");
        int k = 100;
        do {
            System.out.print("ran! ");
        } while (k < 10);
        System.out.println();
    }
}
