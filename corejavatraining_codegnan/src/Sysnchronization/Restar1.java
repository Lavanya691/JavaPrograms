package Sysnchronization;

class People{
	synchronized void waiter() throws InterruptedException{
		System.out.println(Thread.currentThread().getName()+":"+"taking the order");
		System.out.println("Checking the good items");
		wait();
	}
	synchronized void chef(){
		System.out.println("Preparing food");
		System.out.println("Notifying the waiter");
		notify();
	}
}

public class Restar1 {
	public static void main(String[] args) {
		People p=new People();
		Thread t1=new Thread(()->{
			try {
				p.waiter();
			}
			catch(InterruptedException e) {
				e.printStackTrace();
			}
		},"waiter-1");
		Thread t2=new Thread(()->{
			try {
				p.waiter();
			}
			catch(InterruptedException e) {
				e.printStackTrace();
			}
		},"waiter-2");
		Thread t3=new Thread(()->{
			try {
				p.chef();
			}
			catch(Exception e) {
				e.printStackTrace();
			}
		});
		t1.start();
		t2.start();
		t3.start();
	}
}
