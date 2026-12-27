package Collections.List;

import java.util.ArrayList;
import java.util.Arrays;
public class ArrayListDemo {
	public static void main(String[] args) {
//		ArrayList<Integer> al = new ArrayList<>();
//		al.add(2);
//		al.add(0,5);
//		al.add(2);
//		al.add(0,5);
//		al.add(6);
//		al.add(2);
//		al.add(0,5);
//		System.out.println(al); // o/p : [5, 5, 5,2, 2, 6, 2]
		
		
		Integer[] arr = {1,2,3,4,5};
		ArrayList<Integer> al = new ArrayList<>(Arrays.asList(arr));
		al.add(2);
		al.add(0,5);
		al.add(2);
		al.add(0,5);
		al.add(6);
		al.add(2);
		al.add(0,5);
				
		System.out.println(al);              // o/p : [5, 5, 5, 1, 2, 3, 4, 5, 2, 2, 6, 2]
		System.out.println(al.get(2));       // o/p : 5
		
		al.remove(3);                     
		System.out.println(al);              // o/p :[5, 5, 5, 2, 3, 4, 5, 2, 2, 6, 2]
		System.out.println(al.contains(2));  // o/p : true
		al.set(3, 87);                     
		System.out.println(al);              // o/p :[5, 5, 5, 87, 3, 4, 5, 2, 2, 6, 2]
		
		
	}
}
