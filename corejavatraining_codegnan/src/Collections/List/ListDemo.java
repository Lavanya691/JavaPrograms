package Collections.List;

import java.util.*;

public class ListDemo {

	public static void main(String[] args) {
		List<Integer> list = new ArrayList<>();
		System.out.println(list.size());
		list.add(100);
		list.add(50);
		list.add(70);
		list.add(65);
		list.add(100);
		list.add(null);
		list.add(null);
		System.out.println(list);
		System.out.println(list.get(4));
		//System.out.println(list.get(9)); // index out of bounds
		list.set(4,90);
		System.out.println(list);
		System.out.println(list.isEmpty());
		System.out.println(list.contains(1000));
		
		
		
		
		List<Integer> list2 = new ArrayList<Integer>();
		System.out.println(list2);
		list2.addAll(list);
		list2.add(900);
		System.out.println(list2);
		//list.remove(0);
		
		System.out.println(list2.contains(list));
		System.out.println(list.retainAll(list2));
		System.out.println(list2.retainAll(list));
		
		list.clear();
		System.out.println(list);
				
		
		//list to array
		//Object arr[] = list.toArray();
		Integer[] arr = list.toArray(new Integer[0]);
	}

}
