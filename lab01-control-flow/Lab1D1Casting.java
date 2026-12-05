// Lab 1 · Demo 1: integer division, casting, char arithmetic, concatenation order
public class Lab1D1Casting {
    public static void main(String[] args) {
        int a = 7, b = 2;
        System.out.println("7 / 2          = " + (a / b));          // 3   integer division!
        System.out.println("(double) 7 / 2 = " + ((double) a / b)); // 3.5
        System.out.println("(int) 9.78     = " + (int) 9.78);       // 9   cast truncates, doesn't round
        System.out.println("'A' + 1        = " + ('A' + 1));        // 66  char is promoted to int
        System.out.println("(char)('A'+1)  = " + (char) ('A' + 1)); // B

        System.out.println("1 + 2 + \"3\"    = " + (1 + 2 + "3"));  // 33  (left to right: 3 then "3")
        System.out.println("\"1\" + 2 + 3    = " + ("1" + 2 + 3));  // 123 (string first -> all concat)
    }
}
