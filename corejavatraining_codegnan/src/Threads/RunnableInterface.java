package Threads;

//runnable is a functional interface

//ekkada mythread ki runnable okatey vasthayi thraed vi ravuu(thread methods)
class Mythread1 implements Runnable{
	@Override
	public void run() {
		System.out.println("Welcome thread convcept");
		System.out.println("Current thraed is : " + Thread.currentThread().getName());
	}
}

//runnable tho implement chesthunnappudu runnable lo methods anni ekkadaki vasthayi
//so direct gaa thraeds craete avvavuu ikkadaa ............
//manam manual gaa thraed obj ni craete cheyyali
//Runnable----->Thread----------->customThread
public class RunnableInterface {
	public static void main(String[] args) throws InterruptedException {
		Mythread1 m = new Mythread1();
		
		//craete new thread
		Thread t1 = new Thread(m,"ram");		
		Thread t2 = new Thread(m,"sam");
		
		
		t1.start();
		Thread.sleep(2000); // it is a static method main purpose is used to wait a particular thread to sometime
		
		t2.start();
	}
}
