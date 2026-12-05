// Lab 10 · Demo 3: the usual suspects, multi-catch, and catch ORDER (child before parent)
public class Lab10D3CommonExceptions {
    public static void main(String[] args) {
        String[] cases = { "divide", "null", "parse", "array", "string" };
        for (String c : cases) {
            try {
                trigger(c);
            } catch (ArithmeticException | NullPointerException e) {        // multi-catch
                System.out.println(c + " -> multi-catch caught " + e.getClass().getSimpleName());
            } catch (IndexOutOfBoundsException e) {                          // parent of Array/String IOOBE
                System.out.println(c + " -> IndexOutOfBounds family: " + e.getClass().getSimpleName());
            } catch (RuntimeException e) {                                   // most general LAST
                System.out.println(c + " -> RuntimeException: " + e);
            }
        }
        System.out.println("\n5.0 / 0 = " + (5.0 / 0) + "   <- doubles don't throw!");
        // Putting catch (RuntimeException e) FIRST would be a compile error: later catches unreachable.
    }

    static void trigger(String what) {
        if (what.equals("divide")) System.out.println(5 / 0);
        if (what.equals("null"))   { String s = null; s.length(); }
        if (what.equals("parse"))  Integer.parseInt("abc");
        if (what.equals("array"))  { int[] a = new int[2]; a[2] = 1; }
        if (what.equals("string")) "Hi".charAt(5);
    }
}
