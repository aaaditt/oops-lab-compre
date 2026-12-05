import java.util.ArrayList;
import java.util.Arrays;

// Lab 6 · Demo 1: remove(int index) vs remove(Object value); set vs add(index); indexOf
public class Lab6D1RemoveTrap {
    public static void main(String[] args) {
        ArrayList<Integer> n = new ArrayList<>(Arrays.asList(10, 20, 30, 40));
        System.out.println("start                          : " + n);
        n.remove(1);                       // int argument -> treated as INDEX 1 (removes 20)
        System.out.println("remove(1)                      : " + n);
        n.remove(Integer.valueOf(10));     // Integer object -> treated as VALUE 10
        System.out.println("remove(Integer.valueOf(10))    : " + n);

        ArrayList<String> s = new ArrayList<>(Arrays.asList("A", "B", "C"));
        System.out.println("\nstart     : " + s + " size=" + s.size());
        s.set(1, "X");
        System.out.println("set(1,X)  : " + s + " size=" + s.size() + "   <- REPLACES");
        s.add(1, "Y");
        System.out.println("add(1,Y)  : " + s + " size=" + s.size() + "   <- INSERTS, shifts right");
        System.out.println("indexOf(\"C\") = " + s.indexOf("C") + ", indexOf(\"Z\") = " + s.indexOf("Z"));
        System.out.println("contains(\"X\") = " + s.contains("X"));
    }
}
