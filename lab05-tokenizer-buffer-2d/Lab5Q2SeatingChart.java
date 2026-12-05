import java.util.Scanner;

// Lab 5 Q2: convert a string of seat labels into a rows x cols char matrix
public class Lab5Q2SeatingChart {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter seat labels: ");
        String labels = sc.next();
        System.out.print("Enter number of rows: ");
        int rows = sc.nextInt();
        System.out.print("Enter number of columns: ");
        int cols = sc.nextInt();

        if (rows * cols != labels.length()) {
            System.out.println("Error: rows x columns must equal number of seats (" + labels.length() + ")");
        } else {
            SeatingChart chart = new SeatingChart(labels, rows, cols);
            System.out.println("Seating Arrangement:");
            chart.display();
        }
        sc.close();
    }
}

class SeatingChart {
    private char[][] seats;

    SeatingChart(String labels, int rows, int cols) {
        seats = new char[rows][cols];
        int k = 0;                                   // index into the string
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                seats[i][j] = labels.charAt(k++);    // equivalently: labels.charAt(i * cols + j)
            }
        }
    }

    void display() {
        for (int i = 0; i < seats.length; i++) {          // seats.length = rows
            for (int j = 0; j < seats[i].length; j++) {   // seats[i].length = cols
                System.out.print(seats[i][j] + " ");
            }
            System.out.println();
        }
    }
}
