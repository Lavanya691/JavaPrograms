package Threads.Multithreading.FoodOrdering;

public class FoodDelivery extends Thread{
	OrderPlacement order;
    FoodPreparing food;

    public FoodDelivery(OrderPlacement order, FoodPreparing food) {
        this.order = order;
        this.food = food;
    }

    @Override
    public void run() {

        try {
            order.join();
            food.join();

            System.out.println("Food picked up by delivery partner");
            System.out.println("Food delivered successfully");

        }
        catch (InterruptedException e) {
            System.out.println(e);
        }
    }

}
