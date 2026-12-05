import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;

// Lab 6 · Demo 2: removing while looping.
// Part 1 uses Iterator.remove() (correct). Part 2 CRASHES ON PURPOSE with ConcurrentModificationException.
public class Lab6D2SafeRemoval {
    public static void main(String[] args) {
        ArrayList<Integer> nums = new ArrayList<>(Arrays.asList(1, 2, 3, 4, 5, 6));
        Iterator<Integer> it = nums.iterator();
        while (it.hasNext()) {
            if (it.next() % 2 == 0) it.remove();     // ✅ safe
        }
        System.out.println("odd only via Iterator.remove(): " + nums);

        System.out.println("\nNow removing inside a for-each loop...");
        ArrayList<String> names = new ArrayList<>(Arrays.asList("Asha", "Ravi", "Meera", "Zoya"));
        for (String name : names) {
            if (name.startsWith("R")) names.remove(name);   // 💥 ConcurrentModificationException
        }
        System.out.println(names);
    }
}
