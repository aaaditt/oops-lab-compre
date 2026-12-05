import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

// Lab 7 · Demo 2: ArrayList vs LinkedList race. Takes ~5 seconds — the slow part IS the lesson.
public class Lab7D2SpeedRace {
    public static void main(String[] args) {
        int N = 50000;
        System.out.println("Race 1: insert " + N + " items at index 0 (front)");
        System.out.println("  ArrayList : " + timeInsertFront(new ArrayList<Integer>(), N) + " ms   (shifts everything each time)");
        System.out.println("  LinkedList: " + timeInsertFront(new LinkedList<Integer>(), N) + " ms   (just relinks)");

        System.out.println("\nRace 2: get(i) for every i");
        System.out.println("  ArrayList : " + timeGetAll(new ArrayList<Integer>(), N) + " ms   (direct index)");
        System.out.println("  LinkedList: " + timeGetAll(new LinkedList<Integer>(), N) + " ms   (walks node by node)");
    }

    // parameter type is the List INTERFACE -> works for both ArrayList and LinkedList
    static long timeInsertFront(List<Integer> list, int n) {
        long start = System.currentTimeMillis();
        for (int i = 0; i < n; i++) list.add(0, i);
        return System.currentTimeMillis() - start;
    }

    static long timeGetAll(List<Integer> list, int n) {
        for (int i = 0; i < n; i++) list.add(i);
        long start = System.currentTimeMillis();
        long sum = 0;
        for (int i = 0; i < n; i++) sum += list.get(i);
        return System.currentTimeMillis() - start;
    }
}
