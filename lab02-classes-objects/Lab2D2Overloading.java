// Lab 2 · Demo 2: method overloading — same name, different parameter lists
public class Lab2D2Overloading {
    public static void main(String[] args) {
        System.out.println("add(2, 3)      = " + MathUtil.add(2, 3));        // int version
        System.out.println("add(2.5, 3.5)  = " + MathUtil.add(2.5, 3.5));    // double version
        System.out.println("add(1, 2, 3)   = " + MathUtil.add(1, 2, 3));     // 3-arg version
        System.out.println("add(\"a\", \"b\")  = " + MathUtil.add("a", "b"));   // String version
    }
}

class MathUtil {
    static int add(int a, int b) { return a + b; }
    static double add(double a, double b) { return a + b; }
    static int add(int a, int b, int c) { return a + b + c; }
    static String add(String a, String b) { return a + b; }
    // static double add(int a, int b) { ... }   // ❌ compile error: only the RETURN TYPE differs
}
