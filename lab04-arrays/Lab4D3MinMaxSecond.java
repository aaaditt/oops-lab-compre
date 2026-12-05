import java.util.Arrays;

// Lab 4 · Demo 3: min / max / average / second largest / sort / reverse
public class Lab4D3MinMaxSecond {
    public static void main(String[] args) {
        int[] nums = {12, 45, 7, 45, 33, 9};
        System.out.println("array : " + Arrays.toString(nums));

        int min = nums[0], max = nums[0], sum = 0;     // start from the first element
        for (int x : nums) {
            if (x < min) min = x;
            if (x > max) max = x;
            sum += x;
        }
        System.out.println("min = " + min + ", max = " + max + ", avg = " + (double) sum / nums.length);
        System.out.println("second largest = " + secondLargest(nums) + "   (45 appears twice -> answer is 33)");

        Arrays.sort(nums);
        System.out.println("sorted   : " + Arrays.toString(nums));

        for (int i = 0, j = nums.length - 1; i < j; i++, j--) {   // two-pointer swap
            int t = nums[i]; nums[i] = nums[j]; nums[j] = t;
        }
        System.out.println("reversed : " + Arrays.toString(nums));
    }

    static int secondLargest(int[] arr) {
        int first = Integer.MIN_VALUE, second = Integer.MIN_VALUE;
        for (int x : arr) {
            if (x > first) {
                second = first;     // old largest becomes second
                first = x;
            } else if (x > second && x != first) {
                second = x;
            }
        }
        return second;
    }
}
