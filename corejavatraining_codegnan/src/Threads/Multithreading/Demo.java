package Threads.Multithreading;
//
//public class Demo extends Thread{
//	public void print() {
//		for(int i=0;i<=5;i++) {
//			System.out.println(Thread.currentThread().getName()+ ":"+i);
//		}
//	}
//	public void run() {
//		print();
//	}
//	public static void main(String[] args) {
//		Demo t1 = new Demo();
//		t1.setName("sam");
//		
//		
//		Demo t2 = new Demo();
//		t2.setName("ram");
//		
//		
//		t1.start();
//		t2.start();
//	}
//	
//}


//priority
//thraed priority range 10
//default range for each thread is 5


//MIN_PRIORITY--------->1
//MAX_PRIORITY--------->10
//NORM_PRIORITY--------->5

//public class Demo extends Thread{ 
//	  public void print() { 
//		  for(int i=1;i<=5;i++){ 
//			  System.out.println(Thread.currentThread().getName()+ ":"+i); 
//			  } 
//		  } 
//	  public void run() { 
//		  print(); 
//	} 
//	  
//	  public static void main(String[] args) { 
//		  Demo t1 = new Demo(); t1.setName("sam");
//          Demo t2 = new Demo(); t2.setName("ram");
//  
//          t1.setPriority(10); t2.setPriority(9);
//  
//          System.out.println(t1.getName()+":"+t1.getPriority());
//          System.out.println(t2.getName()+":"+t2.getPriority());
//
//  
//          t1.start(); 
//          t2.start(); 
//          }
//  
//  }
 
////sleep();
//public class Demo extends Thread{ 
//	  public void print() { 
//		  for(int i=1;i<=5;i++){ 
//			  System.out.println(Thread.currentThread().getName()+ ":"+i); 
//			  try {
//				  Thread.sleep(1000);
//			  }catch(InterruptedException e){
//				  e.printStackTrace();				  
//			  }
//	  } 
// } 
//	  public void run() { 
//		  print(); 
//	} 
//	  
//	  public static void main(String[] args) { 
//		  Demo t1 = new Demo(); 
//		  t1.setName("sam");
//		  
//          Demo t2 = new Demo(); 
//          t2.setName("ram");
//
//          t1.start(); 
//          t2.start(); 
//        }
//
//}

// use interrupt exception
//public class Demo extends Thread{ 
//      public void print() { 
//	  for(int i=1;i<=5;i++){ 
//		  System.out.println(Thread.currentThread().getName()+ ":"+i); 
//		  try {
//			  Thread.sleep(1000);
//		  }catch(InterruptedException e){
//			  System.out.println("It get exception ,but not completing my sleeping time");
//       } 
//     } 
//  }
//      public void run() { 
//	  print(); 
//     } 
//
//      public static void main(String[] args) { 
//	  Demo t1 = new Demo(); 
//	  t1.setName("sam");
//
//	  
//      t1.start(); 
//      t1.interrupt();
//      
//   
//  }
//}


//Yeild();
//public class Demo extends Thread{ 
//	  public void print() { 
//		  for(int i=1;i<=5;i++){ 
//			  System.out.println(Thread.currentThread().getName()+ ":"+i); 
//			  Thread.yield();
//	  } 
//} 
//	  public void run() { 
//		  print(); 
//	} 
//	  
//	  public static void main(String[] args) { 
//		  Demo t1 = new Demo(); 
//		  t1.setName("sam");
//		  
//        Demo t2 = new Demo(); 
//        t2.setName("ram");
//
//        t1.start(); 
//        t2.start(); 
//      }
//
//}

//join
//public class Demo extends Thread{ 
//    public void print() { 
//	  for(int i=1;i<=5;i++){ 
//		  System.out.println(Thread.currentThread().getName()+ ":"+i); 
//   } 
//}
//    public void run() { 
//	  print(); 
//   } 
//
//    public static void main(String[] args) throws InterruptedException { 
//	  Demo t1 = new Demo(); 
//	  t1.setName("sam");
//	  
//	  Demo t2 = new Demo(); 
//	  t2.setName("ram");
//	  
//	  Demo t3 = new Demo(); 
//	  t3.setName("raju");
//
//	  
//      t1.start();
//    
//      t1.join();
//    
//      t2.start();
//      
//      t2.join();
//      
//      t3.start();    
// 
//}
//}

