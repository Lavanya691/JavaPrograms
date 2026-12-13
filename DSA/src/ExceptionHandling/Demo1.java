package ExceptionHandling;

public class Demo1 {
	public static void main(String[] args) {
		try {
			int arr[] = new int[4];
			arr[3]=89;
			int val = 90/10;
		}
		catch(ArithmeticException e){
			System.out.println("Dont enter denominator as zero");
		}
		catch(ArrayIndexOutOfBoundsException e){
			System.out.println("Array is not found");			
		}
		catch(Exception e){
			System.out.println("error : " +e.getMessage());			
		}
		finally {
			System.out.println("To close connections");
		}
		System.out.println("remmaining 1000 lines =s of code");
	}
}
