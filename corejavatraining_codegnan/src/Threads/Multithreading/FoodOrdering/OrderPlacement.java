package Threads.Multithreading.FoodOrdering;

public class OrderPlacement extends Thread {

    @Override
    public void run() {

        System.out.println("Order placed successfully");

        try {
            Thread.sleep(2000);

            System.out.println("Order details sent to restaurant");
        }
        catch (InterruptedException e) {
            System.out.println(e);
        }
    }
}
