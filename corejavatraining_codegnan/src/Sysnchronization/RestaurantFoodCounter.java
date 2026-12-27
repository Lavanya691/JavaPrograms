package Sysnchronization;

class Restaurant2{
	int foodCount = 0;
	synchronized void collectFood() throws InterruptedException{
		while(foodCount<=0) {
			System.out.println(Thread.currentThread().getName() + " : Food is unavailable at the counter");
			wait();
		}
		foodCount--;
		System.out.println(Thread.currentThread().getName() +" : collected 1 plate by cust" + "Remaining Food :" +foodCount);
	}
	
	synchronized void addFood(int quantity) throws InterruptedException{
		foodCount += quantity;
		System.out.println(Thread.currentThread().getName()
	     + ": Added " + quantity + " plates. Total food: " + foodCount);
		notifyAll();
	}
}

public class RestaurantFoodCounter {

    public static void main(String[] args) throws InterruptedException {
    	Restaurant2 r = new Restaurant2();
    	for(int i=1;i<=5;i++) {
    	Thread customer = new Thread(()->{
    		try {
    			r.collectFood();
    		}catch (InterruptedException e) {
                e.printStackTrace();
            }
    	},"Customer-" +i);
    	  customer.start();
    	} 
    	Thread.sleep(2000);
    	
    	
    	Thread chef = new Thread(() -> {
            try {
                r.addFood(2);  // Batch 1: serves 2 customers
                Thread.sleep(2000);  // Wait 2 seconds
                r.addFood(3);  // Batch 2: serves remaining 3 customers
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }, "Chef");
        chef.start();
    }
}