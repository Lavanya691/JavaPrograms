public class StockBuy {
    public static void main(String[] args) {
        int[] arr = { 10, 1, 5, 6, 7, 1 };
        int profit = 0;
        for (int i = 0; i < arr.length - 1; i++) {
            if (arr[i] < arr[i + 1]) {
                profit = profit + (arr[i + 1] - arr[i]);
            }
        }
        System.out.println(profit);
    }
}
