package ExceptionHandling;

public class Demo3 {
	public static void main(String[] args) {
		try {			
			int a= 78/3;
			
			try {
				System.out.println("Started");
				int age = 89/0;
				System.out.println("Started2");
		       }
			 catch(ArithmeticException e){
			     System.out.println("Dont enter denominator as zero");
		       }
			
			try {
				int arr[] = new int[7];
				arr[7]=78;
			}
			catch(ArrayIndexOutOfBoundsException e){
			    System.out.println("Array is not found");			
		    }
			finally {
				System.out.println("To close connections");
			}
		}
		catch(Exception e){
			System.out.println("main execution");			
		}		
		System.out.println("normal execution........");
	}
}

