import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;
import java.util.Scanner;

// Lab 8 Q1: TodoManager — List<String> + ListIterator (next, previous, add, set, remove)
public class Lab8Q1TodoManager {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        TodoManager todo = new TodoManager();

        System.out.print("Enter number of tasks: ");
        int n = sc.nextInt();
        sc.nextLine();
        System.out.println("Enter tasks (one per line):");
        for (int i = 0; i < n; i++) todo.addInitial(sc.nextLine());

        todo.resetCursor();   // create iterator AFTER the initial adds (see note in class)

        int action;
        do {
            System.out.println("\nMenu: 1. next 2. previous 3. add <task> 4. set <task> 5. remove 6. display 7. exit");
            System.out.print("Action: ");
            action = sc.nextInt();
            sc.nextLine();
            switch (action) {
                case 1: todo.next(); break;
                case 2: todo.previous(); break;
                case 3:
                    System.out.print("Task to add: ");
                    todo.add(sc.nextLine());
                    break;
                case 4:
                    System.out.print("New text for current task: ");
                    todo.set(sc.nextLine());
                    break;
                case 5: todo.remove(); break;
                case 6: todo.display(); break;
                case 7: System.out.println("Program terminated."); break;
                default: System.out.println("Invalid action.");
            }
        } while (action != 7);
        sc.close();
    }
}

class TodoManager {
    private List<String> tasks = new ArrayList<>();   // 'List' interface type, ArrayList object
    private ListIterator<String> it;
    // set()/remove() are only legal right after next()/previous() — we track that ourselves
    private boolean canModify = false;

    void addInitial(String task) { tasks.add(task); }

    void resetCursor() {
        it = tasks.listIterator();   // NOTE: modifying 'tasks' directly after this would make
        canModify = false;           // the iterator throw ConcurrentModificationException,
    }                                // so every later change goes THROUGH the iterator.

    void next() {
        if (tasks.isEmpty()) { System.out.println("List is empty."); return; }
        if (it.hasNext()) {
            System.out.println("Cursor at: " + it.next());
            canModify = true;
        } else {
            System.out.println("Already at the end of the list.");
        }
    }

    void previous() {
        if (tasks.isEmpty()) { System.out.println("List is empty."); return; }
        if (it.hasPrevious()) {
            System.out.println("Cursor at: " + it.previous());
            canModify = true;
        } else {
            System.out.println("Already at the beginning of the list.");
        }
    }

    void add(String task) {
        it.add(task);                 // inserted at the cursor position
        canModify = false;            // set/remove are illegal right after add
        System.out.println("Added: " + task);
    }

    void set(String task) {
        if (!canModify) {
            System.out.println("Move with next/previous first (no current task to update).");
            return;
        }
        it.set(task);                 // replaces the LAST element returned by next/previous
        System.out.println("Updated current task to: " + task);
    }

    void remove() {
        if (!canModify) {
            System.out.println("Move with next/previous first (no current task to remove).");
            return;
        }
        it.remove();                  // removes the LAST element returned
        canModify = false;            // can't remove twice in a row
        System.out.println("Task removed.");
    }

    void display() {
        if (tasks.isEmpty()) { System.out.println("To-Do list is empty."); return; }
        System.out.println("To-Do: " + String.join(" | ", tasks));
    }
}
