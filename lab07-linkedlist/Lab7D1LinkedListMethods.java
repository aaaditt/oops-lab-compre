import java.util.LinkedList;

// Lab 7 · Demo 1: LinkedList-only methods; using it as a Queue (FIFO) and a Stack (LIFO)
public class Lab7D1LinkedListMethods {
    public static void main(String[] args) {
        LinkedList<String> ll = new LinkedList<>();
        ll.add("B");
        ll.addFirst("A");
        ll.addLast("C");
        System.out.println("after add/addFirst/addLast : " + ll);
        System.out.println("getFirst = " + ll.getFirst() + ", getLast = " + ll.getLast());
        ll.removeFirst();
        ll.removeLast();
        System.out.println("after removeFirst/Last     : " + ll);

        LinkedList<Integer> q = new LinkedList<>();
        q.offer(1); q.offer(2); q.offer(3);
        System.out.println("\nQUEUE: poll() = " + q.poll() + "  (first in, first out) -> left " + q);

        LinkedList<Integer> st = new LinkedList<>();
        st.push(1); st.push(2); st.push(3);
        System.out.println("STACK: pop()  = " + st.pop() + "  (last in, first out)  -> left " + st);
    }
}
