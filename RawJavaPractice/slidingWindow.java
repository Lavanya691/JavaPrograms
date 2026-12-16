import java.util.*;

public class slidingWindow {
    public static void main(String[] args) {
        int[] arr = { 1, 8, 30, -5, 20, 7 };
        int k = 3;
        int n = arr.length;
        int max_sum = Integer.MIN_VALUE;
        for (int i = 0; i < k; i++) {
            int curr_sum = 0;
            for (int j = i; j < i + k; j++) {
                curr_sum += arr[j];
            }
            if (curr_sum > max_sum) {
                max_sum = curr_sum;
            }
        }
        System.out.println(max_sum);
    }
}

// import java.util.*;

// public class slidingWindow {
// public static void main(String[] args) {
// int[] arr = { 1, 8, 30, -5, 20, 7 };
// int k = 3;
// int max_sum = Integer.MIN_VALUE;
// int curr_sum = 0;
// for (int i = 0; i < k; i++) {
// curr_sum += arr[i];
// }

// max_sum = curr_sum;

// for (int i = k; i < arr.length; i++) {
// curr_sum = curr_sum + arr[i] - arr[i - k];
// if (curr_sum > max_sum) {
// max_sum = curr_sum;
// }
// }
// System.out.println(max_sum);
// }
// }
