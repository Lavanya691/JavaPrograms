public class MaxDiff {
    public static void main(String[] args) {
        int arr[] = { 7, 9, 3, 6, 5, 2 };
        int high_val = arr[0];
        int low_val = arr[0];
        int high_idx = 0;
        int low_idx = 0;
        int MaxDifference = high_val - low_val;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] > high_val) {
                high_val = arr[i];
                high_idx = i;
            }
            if (arr[i] < low_val) {
                low_val = arr[i];
                low_idx = i;
                high_val = arr[i];
            }
            if (high_idx > low_idx) {
                MaxDifference = Math.max(MaxDifference, high_val - low_val);
            }
        }
        System.out.println(MaxDifference);
    }
}
