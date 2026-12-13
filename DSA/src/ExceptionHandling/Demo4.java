package ExceptionHandling;

public class Demo4 {
	public static void main(String[] args) {
		try {			
			int arr[] = new int[5];
			arr[4]=90/10;
			String s = "123";
			System.out.println(s.length());
			int val = Integer.parseInt(s);
			int index = s.charAt(2);
			String obj ="hell";
			//Integer date = (Integer)obj;
			System.out.println("No errors : " +index + " " +obj + " " +s);
		}
		catch(ArrayIndexOutOfBoundsException e){
		    System.out.println("Array is not found");			
	    }
	    catch(NumberFormatException e){
			     System.out.println("cant convert string to number");
		       }
		catch(NullPointerException e){
		    System.out.println("cant find length of the null");			
	    }
		catch(ClassCastException e){
		     System.out.println("cant typecast of the obj");
	       }
		catch(ArithmeticException e){
		    System.out.println("dont enter denominator as zero");			
	    }
		catch(StringIndexOutOfBoundsException e){
		    System.out.println("string is out beyond exception");			
	    }
		catch(Exception e){
			System.out.println("main execution");
			System.out.println(e.getStackTrace());
		}
		finally {
			System.out.println("to close connections");
		}
		System.out.println("normal execution........");
	}
}

