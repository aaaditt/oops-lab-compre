import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.ListIterator;

// Lab 8 · Demo 1: the ListIterator cursor sits BETWEEN elements
public class Lab8D1CursorWalk {
    public static void main(String[] args) {
        List<String> l = new ArrayList<>(Arrays.asList("A", "B", "C"));
        ListIterator<String> it = l.listIterator();          // cursor before A:   | A B C

        System.out.println("next()     -> " + it.next());     // A    cursor: A | B C
        System.out.println("next()     -> " + it.next());     // B    cursor: A B | C
        System.out.println("previous() -> " + it.previous()); // B again!  cursor: A | B C

        it.set("b");                                          // replaces LAST RETURNED (B)
        System.out.println("after set(\"b\") : " + l);
        it.add("X");                                          // inserts AT the cursor
        System.out.println("after add(\"X\") : " + l);

        System.out.print("backwards from the end: ");
        ListIterator<String> back = l.listIterator(l.size()); // start with cursor after the last element
        while (back.hasPrevious()) System.out.print(back.previous() + " ");
        System.out.println();

        System.out.println("\nNow calling set() right after add() ...");
        it.set("oops");                                       // 💥 IllegalStateException (on purpose)
    }
}
