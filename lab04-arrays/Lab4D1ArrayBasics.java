import java.util.Arrays;

// Lab 4 · Demo 1: default values, printing arrays, arrays are references
public class Lab4D1ArrayBasics {
    public static void main(String[] args) {
        int[] ints = new int[3];
        double[] ds = new double[3];
        String[] strs = new String[3];
        System.out.println("int[] defaults    : " + Arrays.toString(ints));   // [0, 0, 0]
        System.out.println("double[] defaults : " + Arrays.toString(ds));     // [0.0, 0.0, 0.0]
        System.out.println("String[] defaults : " + Arrays.toString(strs));   // [null, null, null]
        System.out.println("println(ints)     : " + ints + "   <- type@hashcode, NOT the contents");

        int[] a = {1, 2, 3};
        int[] b = a;                     // NOT a copy — b points to the same array
        b[0] = 100;
        System.out.println("\na after b[0] = 100 : " + Arrays.toString(a));   // [100, 2, 3]

        doubleAll(a);                    // method gets a copy of the REFERENCE
        System.out.println("a after doubleAll  : " + Arrays.toString(a));   // [200, 4, 6]

        int[] copy = Arrays.copyOf(a, a.length);   // a real copy
        copy[0] = -1;
        System.out.println("a after copy[0]=-1 : " + Arrays.toString(a) + "  (unchanged)");
    }

    static void doubleAll(int[] arr) {
        for (int i = 0; i < arr.length; i++) arr[i] *= 2;
    }
}
