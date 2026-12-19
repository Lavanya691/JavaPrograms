package Threads.Multithreading.FoodOrdering;

public class FoodPreparing extends Thread{
	 
		 @Override
		    public void run() {

		        System.out.println("Food preparation started");

		        Thread.yield();

		        System.out.println("Food is being prepared");
		    }
	}
