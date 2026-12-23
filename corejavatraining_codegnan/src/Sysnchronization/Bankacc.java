package Sysnchronization;
class BankAcc {
	int bal=1000;
//	public void withdraw(int amt) {
//		if(amt<=bal) {
//			System.out.println(Thread.currentThread().getName()+": withdraw succssfully");
//			bal-=amt;
//			System.out.println(Thread.currentThread().getName()+": remaining bal :"+bal);
//		}else {
//			System.out.println(Thread.currentThread().getName()+": Insufficient balance");
//		}
//	}
	synchronized void withdraw(int amt) throws InterruptedException{
		while(bal<amt) {
			System.out.println(Thread.currentThread().getName()+":Insufficient Balance");
			System.out.println(Thread.currentThread().getName()+": waiting state");
			wait();
		}
		System.out.println("Available balance:"+bal);
		System.out.println(Thread.currentThread().getName()+": Withdraw success");
		bal-=amt;
		System.out.println(Thread.currentThread().getName()+"remaining balance:"+bal);	
	}
	synchronized void deposit(int amt) {
		bal+=amt;
		System.out.println(Thread.currentThread().getName()+":Deposit successfully");
		notify();
	}
	void print() {
		System.out.println("Entered print method ");
		synchronized(this) {
			System.out.println("hi welcome codegnan");
		}
		System.out.println("enter completed");
	}
}
public class Bankacc {
	public static void main(String[] args) throws InterruptedException {	
	BankAcc b1=new BankAcc();		
	Thread t3=new Thread(()->{b1.print();});
	Thread t4=new Thread(()->{b1.print();});
	t3.start();
	t4.start();
		Thread t1=new Thread(()->{
			try {
				b1.withdraw(2000);
			}
			catch(InterruptedException e) {
				e.printStackTrace();
			}
		});
		Thread t2=new Thread(() -> {b1.deposit(5000);});
		
		Thread t5=new Thread(()->{
			try {
				b1.withdraw(3000);
			}
			catch(InterruptedException e) {
				e.printStackTrace();
			}
		});		
		t1.start();
		t1.sleep(2000);
		t5.start();
		t2.start();
		System.out.println("Execution complete");	
//		Thread t1=new Thread(() ->b1.withdraw(900));
//		Thread t2=new Thread(()->b1.withdraw(900));
//		t1.start();
//		t1.join();
//		t2.start();
	}
}