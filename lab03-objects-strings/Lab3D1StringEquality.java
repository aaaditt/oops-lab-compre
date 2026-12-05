// Lab 3 · Demo 1: == vs equals(), and String immutability
public class Lab3D1StringEquality {
    public static void main(String[] args) {
        String a = "hi";
        String b = "hi";               // same literal -> reuses the SAME pooled object
        String c = new String("hi");   // 'new' forces a separate object

        System.out.println("a == b      : " + (a == b));        // true  (same object)
        System.out.println("a == c      : " + (a == c));        // false (different objects!)
        System.out.println("a.equals(c) : " + a.equals(c));     // true  (same characters)
        System.out.println("a.equalsIgnoreCase(\"HI\") : " + a.equalsIgnoreCase("HI"));

        String s = "hello";
        s.toUpperCase();                                         // result thrown away
        System.out.println("\nafter s.toUpperCase()     : " + s);  // hello
        s = s.toUpperCase();                                     // keep the new String
        System.out.println("after s = s.toUpperCase() : " + s);  // HELLO
    }
}
