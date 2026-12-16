import java.util.*;

public class EquilibriumPoint {
    public static void main(String[] args) {
        int arr[] = { 2, 2, 5, 4 };
        for (int i = 0; i < arr.length; i++) {
            int left = 0;
            for (int j = i - 1; j >= 0; j--) {
                left += arr[j];
            }
            int right = 0;
            for (int j = i + 1; j < arr.length; j++) {
                right += arr[j];
            }
            if (left == right) {
                System.out.println(arr[i] + " is equilibrium point");
            }
        }
    }
}
