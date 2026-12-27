package Sysnchronization;

class Restaurant{
	
	boolean isFoodReady = false;
	synchronized void foodServes() throws InterruptedException{
		System.out.println(Thread.currentThread().getName()+ ": Gave menucard to customer");
		while(!isFoodReady) {
			System.out.println(Thread.currentThread().getName()+ ": Waiting for food");
			wait();
		}
		System.out.println(Thread.currentThread().getName()+ ": Waiter is Serving Food");
		isFoodReady = false;
	}
		
	synchronized void foodPrepared() throws InterruptedException {
		System.out.println(Thread.currentThread().getName()+ ": Chef Preparing food");		
		isFoodReady = true;
		System.out.println(Thread.currentThread().getName()+ ": food is ready to serve");
		notify();		
	}
}
	
public class FoodPreparationandServing {
    public static void main(String[] args) throws InterruptedException {
    	Restaurant r = new Restaurant();
    	Thread t1= new Thread(()->{
    		try {
    			r.foodServes();
    		}
    		catch(InterruptedException e) {
    			e.printStackTrace();
    		}
    	}, "Waiter");
    	Thread t2= new Thread(()->{
    		try {
    			r.foodPrepared();
    		}catch(InterruptedException e) {
    			e.printStackTrace();
    		}
    	}, "Chef");
    	t1.start();
    	Thread.sleep(2000);
    	t2.start();
    	
    }
}