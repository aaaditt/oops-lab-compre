// Lab 10 · Demo 2: order of try -> catch -> finally, even when there's a 'return'
public class Lab10D2FinallyFlow {
    public static void main(String[] args) {
        System.out.println("returned: " + withError());
        System.out.println();
        System.out.println("returned: " + withoutError());
    }

    static int withError() {
        try {
            System.out.println("in try");
            int x = 10 / 0;                    // throws ArithmeticException
            System.out.println("skipped");
            return 1;
        } catch (ArithmeticException e) {
            System.out.println("in catch: " + e.getMessage());
            return 2;
        } finally {
            System.out.println("in finally (runs even though catch returned)");
        }
    }

    static int withoutError() {
        try {
            System.out.println("in try, no error");
            return 1;
        } catch (ArithmeticException e) {
            System.out.println("catch skipped");
            return 2;
        } finally {
            System.out.println("in finally (runs even though try returned)");
        }
    }
}
