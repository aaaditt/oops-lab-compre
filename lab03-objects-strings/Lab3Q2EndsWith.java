import java.util.Scanner;

// Lab 3 Q2: true if one string appears at the END of the other, ignoring case
public class Lab3Q2EndsWith {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter first string: ");
        String a = sc.next();
        System.out.print("Enter second string: ");
        String b = sc.next();

        System.out.println("Result: " + endOther(a, b));
        sc.close();
    }

    static boolean endOther(String a, String b) {
        String x = a.toLowerCase();   // remember: toLowerCase RETURNS a new string
        String y = b.toLowerCase();
        return x.endsWith(y) || y.endsWith(x);
    }

    // Alternative without endsWith (in case they ban it): compare the tail with substring
    static boolean endOtherManual(String a, String b) {
        String x = a.toLowerCase(), y = b.toLowerCase();
        if (x.length() < y.length()) { String t = x; x = y; y = t; }  // make x the longer one
        return x.substring(x.length() - y.length()).equals(y);
    }
}
