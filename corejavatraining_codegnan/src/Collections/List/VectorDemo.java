package Collections.List;
import java.util.Arrays;
import java.util.Vector;
public class VectorDemo {
	public static void main(String[] args) {
		
		//Vector: 1.0 version
		//Collections: 1.2 version
		//Generics : 1.5 version
		
		//size : No of elements present in list
		//capacity : Array capacity
		
//		Vector v1 = new Vector();
//		v1.add("Sundhar");
//		v1.add("Pooja");
//		v1.add("Ranjith");
//		v1.add("Lavs");
//		v1.add("Raju");
//		v1.add("jaan");
//		v1.add("Kavya");
//		v1.add("charan");
//		v1.add("mouni");
//		v1.add("sathya");
//		
//		System.out.println(v1.size());
//		System.out.println(v1.capacity());
		
				
//		Object[] arr = {1,2,3,4,5}; // array to list
//		Vector v1 = new Vector(Arrays.asList(arr));
//		System.out.println(v1);
//		v1.add("Sundhar");
//		v1.add("Pooja");
//		v1.add("Ranjith");
//		v1.add("Lavs");
//			
//		System.out.println(v1);
//		System.out.println("Size : " + v1.size());
//		System.out.println("Capacity : " + v1.capacity());
		
//ekkadiki manaki ela rasthey disadvantage : develpoer ye data type inaa add cheyyochuu kani adhi manki thelidhu 
//but we think there are only integers so we can sum them so we get an exception there 
		
//eg :  
//		Object[] arr = {1,2,3,4,5}; // array to list
//		Vector v1 = new Vector(Arrays.asList(arr));
//		System.out.println(v1);
//		v1.add("Sundhar");
//		int sum = 0;
//		for(int i=0;i<v1.size();i++){
//			//sum += v1.get(i); //by default gaa manam vector lo em add chesina adhi object 
//			                    //laa store avuthundhii so it give error as how will you 
//			                     //convert object like this ani
//			
//			//so we convert this 
//			sum += (Integer) v1.get(i);
//		}
//		
//		System.out.println(v1);
		
		
		//op :  Exception in thread "main" java.lang.ClassCastException

// we have to specift the type  so to avoid this prbml java introduced GENERICS
//Generics : we specify only primitive data types  because we can't create objects for primitive Dt
	
		Vector<Integer> v1 = new Vector<>();
		v1.add(12);
		v1.add(10);
		v1.add(12);
		v1.add(null);
		System.out.println(v1);

		
	}
	
}
