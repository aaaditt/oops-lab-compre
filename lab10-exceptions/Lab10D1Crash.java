// Lab 10 · Demo 1: what an UNCAUGHT exception looks like. Crashes on purpose.
public class Lab10D1Crash {
    public static void main(String[] args) {
        System.out.println("Line 1 runs");
        String s = "Hello";
        System.out.println(s.charAt(10));          // 💥 StringIndexOutOfBoundsException
        System.out.println("Line 3 NEVER runs");   // program terminated abnormally above
    }
}
