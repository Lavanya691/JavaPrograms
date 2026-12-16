import java.util.*;

public class SubArraySum {
    public static void main(String[] args) {
        int arr[] = { 10, 20, 15, 18 };
        int target = 35;
        boolean flag = false;
        for (int i = 0; i < arr.length; i++) {
            int sum = 0;
            for (int j = i; j < arr.length; j++) {
                sum += arr[j];
                if (sum == target) {
                    flag = true;
                }
            }
        }
        if (flag) {
            System.out.println("Yes");
        } else {
            System.out.println("No");
        }
    }
}
