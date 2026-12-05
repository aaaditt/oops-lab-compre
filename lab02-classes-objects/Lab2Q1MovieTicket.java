import java.util.Scanner;

// Lab 2 Q1: MovieTicket class with constructor, calculateTotal(), displayDetails()
public class Lab2Q1MovieTicket {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter movie name: ");
        String name = sc.nextLine();              // nextLine: movie names can have spaces
        System.out.print("Enter number of tickets: ");
        int tickets = sc.nextInt();
        System.out.print("Enter ticket price: ");
        double price = sc.nextDouble();

        MovieTicket ticket = new MovieTicket(name, tickets, price);  // constructor runs here
        ticket.displayDetails();
        sc.close();
    }
}

class MovieTicket {
    // instance variables
    private String movieName;
    private int numTickets;
    private double ticketPrice;

    // parameterised constructor
    MovieTicket(String movieName, int numTickets, double ticketPrice) {
        this.movieName = movieName;
        this.numTickets = numTickets;
        this.ticketPrice = ticketPrice;
    }

    double calculateTotal() {
        return numTickets * ticketPrice;
    }

    void displayDetails() {
        System.out.println("Movie: " + movieName);
        System.out.println("Tickets Booked: " + numTickets);
        System.out.printf("Total Amount: %.2f%n", calculateTotal());
    }
}
