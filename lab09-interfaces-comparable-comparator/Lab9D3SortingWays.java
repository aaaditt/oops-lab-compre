import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

// Lab 9 · Demo 3: four ways to sort the same list + the (int)(a - b) bug
public class Lab9D3SortingWays {
    public static void main(String[] args) {
        ArrayList<Player> ps = new ArrayList<>();
        ps.add(new Player("Kohli", 82, 3.9));
        ps.add(new Player("Rohit", 75, 3.6));
        ps.add(new Player("Gill", 82, 3.8));
        ps.add(new Player("Bumrah", 30, 3.4));

        Collections.sort(ps);                                  // 1. Comparable (natural order)
        System.out.println("Comparable, runs DESC         : " + ps);

        Collections.sort(ps, new Comparator<Player>() {        // 2. anonymous Comparator class
            public int compare(Player a, Player b) { return a.name.compareTo(b.name); }
        });
        System.out.println("Comparator, name ASC          : " + ps);

        ps.sort((a, b) -> {                                    // 3. lambda with tie-breaker
            if (a.runs != b.runs) return Integer.compare(b.runs, a.runs);
            return a.name.compareTo(b.name);
        });
        System.out.println("lambda, runs DESC then name   : " + ps);

        // 4. THE BUG: casting a double difference to int
        ps.sort((a, b) -> (int) (a.rating - b.rating));        // 3.9-3.6 = 0.3 -> (int) 0 -> "equal"!
        System.out.println("\n(int)(a.rating - b.rating)    : " + ratings(ps) + "  <- NOT sorted!");
        ps.sort((a, b) -> Double.compare(a.rating, b.rating));
        System.out.println("Double.compare                : " + ratings(ps) + "  <- correct");
    }

    static String ratings(ArrayList<Player> ps) {
        StringBuilder sb = new StringBuilder();
        for (Player p : ps) sb.append(p.rating).append(" ");
        return sb.toString().trim();
    }
}

class Player implements Comparable<Player> {
    String name; int runs; double rating;
    Player(String name, int runs, double rating) { this.name = name; this.runs = runs; this.rating = rating; }

    public int compareTo(Player o) {
        return Integer.compare(o.runs, this.runs);   // operands swapped -> DESCENDING
    }

    public String toString() { return name + "(" + runs + ")"; }
}
