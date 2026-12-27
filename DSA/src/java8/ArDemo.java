package java8;

import java.util.Comparator;
import java.util.ArrayList;
import java.util.Collections;

class MyComparator implements Comparator<Integer>{

	@Override
	public int compare(Integer o1, Integer o2) {
		 return 0;
	}
	
public class ArDemo {
	public static void main(String[] args) {
		ArrayList<Integer> al = new ArrayList<Integer>();
		al.add(56);
		al.add(98);
		al.add(59);
		al.add(45);
		al.add(70);
		System.out.println(al);
		
		Comparator<Integer> c = (i1, i2) -> (i1 < i2) ? -1 : (i1 > i2) ? 1 : 0;
		Collections.sort(al, c);
		System.out.println(al);
	}
  }
}


