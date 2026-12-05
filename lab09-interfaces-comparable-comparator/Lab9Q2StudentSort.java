import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

// Lab 9 Q2: Comparable<Student> — sort by GPA ascending with Collections.sort()
public class Lab9Q2StudentSort {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Student> students = new ArrayList<>();

        System.out.print("Number of students: ");
        int n = sc.nextInt();
        for (int i = 1; i <= n; i++) {
            System.out.print("Student " + i + " (name roll gpa): ");
            String name = sc.next();
            int roll = sc.nextInt();
            double gpa = sc.nextDouble();
            students.add(new Student(name, roll, gpa));
        }

        Collections.sort(students);          // uses Student.compareTo()

        System.out.println("\nStudents sorted by GPA (ascending):");
        for (Student s : students) System.out.println(s);
        sc.close();
    }
}

class Student implements Comparable<Student> {
    private String name;
    private int rollNumber;
    private double gpa;

    Student(String name, int rollNumber, double gpa) {
        this.name = name;
        this.rollNumber = rollNumber;
        this.gpa = gpa;
    }

    @Override
    public int compareTo(Student other) {
        // negative -> this first, 0 -> equal, positive -> other first
        return Double.compare(this.gpa, other.gpa);
        // ❌ don't do: return (int)(this.gpa - other.gpa);  -> 3.9-3.6 = 0.3 -> 0 ("equal")
    }

    @Override
    public String toString() {
        return "Name: " + name + " Roll Number: " + rollNumber + " GPA: " + gpa;
    }
}
