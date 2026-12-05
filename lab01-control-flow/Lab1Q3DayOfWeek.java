import java.util.Scanner;

// Lab 1 Q3: number -> day name using switch-case
public class Lab1Q3DayOfWeek {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number (1-7): ");
        int num = sc.nextInt();

        String day;
        switch (num) {
            case 1: day = "Monday"; break;
            case 2: day = "Tuesday"; break;
            case 3: day = "Wednesday"; break;
            case 4: day = "Thursday"; break;
            case 5: day = "Friday"; break;
            case 6: day = "Saturday"; break;
            case 7: day = "Sunday"; break;
            default: day = null;            // anything else
        }

        if (day == null) System.out.println("Invalid input");
        else             System.out.println("Day: " + day);
        sc.close();
    }
}
