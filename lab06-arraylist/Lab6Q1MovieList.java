import java.util.ArrayList;
import java.util.Scanner;

// Lab 6 Q1: manage movie names with ArrayList<String>
public class Lab6Q1MovieList {
    public static void main(String[] args) {
        ArrayList<String> movies = new ArrayList<>();

        // a) insert five movies
        movies.add("Inception");
        movies.add("Avengers");
        movies.add("Interstellar");
        movies.add("Titanic");
        movies.add("Joker");

        // b) display
        System.out.println("Initial Movies: " + movies);

        // c) remove the 3rd movie -> index 2
        movies.remove(2);
        System.out.println("After Removing 3rd Movie: " + movies);

        // d) add new movie at 1st position -> index 0 (others shift right)
        movies.add(0, "Avatar");
        System.out.println("After Adding \"Avatar\" at 1st Position: " + movies);

        // e) replace the last movie -> set(size-1, ...)
        movies.set(movies.size() - 1, "Parasite");
        System.out.println("After Updating Last Movie: " + movies);

        // f) search
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a movie name to search: ");
        String name = sc.nextLine();
        if (movies.contains(name)) {
            System.out.println(name + " is present in the movie list.");
        } else {
            System.out.println(name + " is not present in the movie list.");
        }

        // g) final list
        System.out.println("Final Movie List: " + movies);
        sc.close();
    }
}
