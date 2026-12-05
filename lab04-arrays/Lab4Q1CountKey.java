import java.util.Scanner;

// Lab 4 Q1: read n integers, pass array + key to a function, print how many times key occurs
public class Lab4Q1CountKey {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the number of elements: ");
        int n = sc.nextInt();
        int[] arr = new int[n];

        System.out.print("Enter the array elements: ");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.print("Enter the search key: ");
        int key = sc.nextInt();

        countOccurrences(arr, key);
        sc.close();
    }

    // array passed to a function along with the key; function PRINTS the count (as the lab asks)
    static void countOccurrences(int[] arr, int key) {
        int count = 0;
        for (int x : arr) {
            if (x == key) count++;
        }
        System.out.println("The number of times " + key + " occurs in the array is: " + count);
    }
}
