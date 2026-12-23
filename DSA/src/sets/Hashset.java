package sets;

import java.util.ArrayList;
import java.util.HashSet;

public class Hashset{
	public static void main(String[] args) {
//		HashSet<Integer> hs=new HashSet();
//		LinkedHashSet<Integer> hs=new LinkedHashSet();
//		hs.add(-3);
//		for(int i=0;i<=10;i++) {
//			hs.add(i);
//		} 
//		hs.add(6);
//		hs.add(-2);
//		hs.add(-7);
//		hs.add(5);
//		hs.add(0);
//		System.out.println(hs);
//		System.out.println("size:"+hs.size());
//		System.out.println(hs.remove(6));
//		System.out.println("after remove size:"+hs.size());
				
		
//arraylist to hashset	
		ArrayList<Integer> ar=new ArrayList();
		for(int i=0;i<=10;i++) {
			ar.add(i);
		}
		ar.add(-1);
		ar.add(-4);
		ar.add(-10);
		System.out.println(ar);
		HashSet<Integer> hs=new HashSet(ar);
		System.out.println(hs);
	}
}