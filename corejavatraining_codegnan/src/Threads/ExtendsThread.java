package Threads;

//class Mythread  extends Thread{
//	public void run() {
//		System.out.println("Hello");
//	}
//	
//}
//
//public class ExtendsThread{
//	public static void main(String[] args) {
//		Mythread t1 = new Mythread();
//		t1.run(); //hello
//		//System.out.println(Thread.currentThread().getName());  //main
//	}
//
//}

class Mythread  extends Thread{
	public void run() {
		for(int i=1;i<5;i++) {
			System.out.println(Thread.currentThread().getName()+ "=" + i);  //main
			
		}
	}
	
}

public class ExtendsThread{
	public static void main(String[] args) {
		
		// create new thread using new keyword
		Mythread t1 = new Mythread();
		Mythread t2 = new Mythread();
		
		t1.setName("first");
		
		//System.out.println(t1.getState()); // new
		
		//to start thread
		t1.start();
		
		
		// same thread at a time we cant start
		t1.start(); // IllegalThreadStateException
		
		
		
		t2.setName("Second");
		t2.start();
		//System.out.println(t1.getState()); // runnable
		//System.out.println(t2.getState());
	}

}