package Threads.Multithreading.FoodOrdering;

public class Main {
	public static void main(String[] args) {

	    OrderPlacement t1 = new OrderPlacement();
	    FoodPreparing t2 = new FoodPreparing();

	    FoodDelivery t3 = new FoodDelivery(t1, t2);

	    t1.start();
	    t2.start();
	    t3.start();
	}
}
