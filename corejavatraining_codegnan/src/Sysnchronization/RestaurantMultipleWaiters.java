package Sysnchronization;
class Restaurant1{
	 
	boolean isfoodReady = false;
	synchronized void foodServes() throws InterruptedException{
		System.out.println(Thread.currentThread().getName()+ ": Gave MenuCard to customer");
		while(!isfoodReady) {
			System.out.println(Thread.currentThread().getName()+ ": Waiting for food");
			wait();
		}
		System.out.println(Thread.currentThread().getName()+ ": Waiter is Serving Food");
		
	}
	
	synchronized void foodPrepared() throws InterruptedException{
		System.out.println(Thread.currentThread().getName()+ ": Received order from waiter");
		isfoodReady = true;
		System.out.println(Thread.currentThread().getName()+ ": Food is being preparing");
		notifyAll();
	}
}


public class RestaurantMultipleWaiters {

    public static void main(String[] args) throws InterruptedException {
    	Restaurant1 r = new Restaurant1();
    	Thread t1= new Thread(()->{
    		try {
    			r.foodServes();
    		}
    		catch(InterruptedException e) {
    			e.printStackTrace();
    		}
    	}, "Waiter1");
    	Thread t2= new Thread(()->{
    		try {
    			r.foodServes();
    		}
    		catch(InterruptedException e) {
    			e.printStackTrace();
    		}
    	}, "Waiter2");
    	Thread t3= new Thread(()->{
    		try {
    			r.foodServes();
    		}
    		catch(InterruptedException e) {
    			e.printStackTrace();
    		}
    	}, "Waiter3");
    	Thread t4= new Thread(()->{
    		try {
    			r.foodPrepared();
    		}catch(InterruptedException e) {
    			e.printStackTrace();
    		}
    	}, "Chef");
    	
    	
    	t1.start();
    	t2.start();
    	t3.start();
    	Thread.sleep(2000);
    	t4.start();
       
    }
}