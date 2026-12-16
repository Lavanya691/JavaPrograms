import java.util.*;

public class majorityElement {
    public static void main(String[] args) {
        int arr[] = { 5, 4, 13, 5, 5, 4, 5 };
        int mj_ele = -1;
        for (int i = 0; i < arr.length; i++) {
            int count = 0;
            for (int j = 0; j < arr.length; j++) {
                if (arr[i] == arr[j]) {
                    count++;
                }
            }
            if (count > arr.length / 2) {
                mj_ele = arr[i];
            }

        }
        System.out.print(mj_ele);

    }
}
