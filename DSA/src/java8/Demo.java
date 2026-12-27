package java8;

//interface Test {
//	public void display();
//}
//
//class Extra implements Test{
//	@Override
//	public void display() {
//		System.out.println("Welcome to seeping world");
//	}
//}
//
//public class Demo{
//	public static void main(String[] args) {
////		Extra e = new Extra();
////		e.display();
//		
//		Test t = ()->System.out.println("Welcome to seeping world");
//		t.display();
//	}
//}



//lamda expression
//interface Test {
//	public void display();
//}
//
//public class Demo{
//	public static void main(String[] args) {
//		
//		Test t = ()->System.out.println("Welcome to seeping world");
//		t.display();
//	}
//}




//Runnable to lamda
//class Mythread1 implements Runnable{
//	@Override
//	public void run() {
//		for(int i=0;i<=10;i++) {
//			System.out.println("Seetha thraed");
//			try {
//				Thread.sleep(1000);
//			} catch (InterruptedException e) {
//				// TODO Auto-generated catch block
//				e.printStackTrace();
//			}
//		}
//	}
//}

public class Demo {
	public static void main(String[] args) {
		Runnable r = ()->{
			for(int i=0;i<=10;i++) {
				System.out.println("Seetha thraed");
				try {
					Thread.sleep(3000);
				} catch (InterruptedException e) {
					e.printStackTrace();
				}
			}
		};
	
		Thread t1 = new Thread(r);				
		t1.start();
		
        for(int i=0;i<=10;i++) {
        	System.out.println("Ramaa thraed");
		
	}
}
}
