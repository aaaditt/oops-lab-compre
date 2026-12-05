import java.util.Scanner;

// Lab 9 Q1: multiple inheritance via interfaces
public class Lab9Q1GamingConsole {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Game Name: ");
        String game = sc.nextLine();
        System.out.print("Controller Type: ");
        String controller = sc.nextLine();
        System.out.print("Software Version: ");
        String version = sc.nextLine();

        GamingConsole console = new GamingConsole();
        console.playGame(game);
        console.connectController(controller);
        console.updateSoftware(version);
        sc.close();
    }
}

interface Playable {
    void playGame(String gameName);              // implicitly public abstract
}

interface Connectable {
    void connectController(String controllerType);
}

// one class, TWO interfaces -> Java's way of doing multiple inheritance
class GamingConsole implements Playable, Connectable {
    @Override
    public void playGame(String gameName) {      // must be public
        System.out.println("Playing game: " + gameName);
    }

    @Override
    public void connectController(String controllerType) {
        System.out.println("Controller connected: " + controllerType);
    }

    // class can still have its own extra methods
    public void updateSoftware(String version) {
        System.out.println("Software updated to version " + version);
    }
}
