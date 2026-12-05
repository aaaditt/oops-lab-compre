// Lab 1 · Demo 2: what happens when you forget 'break' in a switch
public class Lab1D2SwitchFallThrough {
    public static void main(String[] args) {
        int x = 2;

        System.out.println("WITHOUT break (x = 2):");
        switch (x) {
            case 1: System.out.println("  one");
            case 2: System.out.println("  two");      // match -> starts here...
            case 3: System.out.println("  three");    // ...and FALLS THROUGH into every case below
            default: System.out.println("  default");
        }

        System.out.println("WITH break (x = 2):");
        switch (x) {
            case 1: System.out.println("  one"); break;
            case 2: System.out.println("  two"); break;
            case 3: System.out.println("  three"); break;
            default: System.out.println("  default");
        }
    }
}
