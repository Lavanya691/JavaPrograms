package Sysnchronization;

public class Demo {
		int bal=1000;
		public void withdraw(int amt) {
			if(amt<bal) {
				System.out.println(Thread.currentThread().getName()+": withdraw Processing");
				bal-=amt;
				System.out.println(Thread.currentThread().getName()+": withdraw Successfully");
				System.out.println(Thread.currentThread().getName()+":remaining bal :"+bal);
			}else {
				System.out.println(Thread.currentThread().getName()+"Insufficient balance");
			}
		}

		public static void main(String[] args) throws InterruptedException {
		
			Demo b1=new Demo();
			
			Thread t1=new Thread(()->b1.withdraw(900));
			Thread t2=new Thread(()->b1.withdraw(900));
			
			t1.start();
			t1.join();
			t2.start();

		}

	}