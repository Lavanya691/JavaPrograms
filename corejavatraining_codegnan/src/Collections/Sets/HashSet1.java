package Collections.Sets;

import java.util.List;
import java.util.Set;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedHashSet;
public class HashSet1 {
	public static void main(String[] args) {
	
		Set<Integer> hash=new HashSet<>();
		hash.add(10);
		hash.add(60);
		hash.add(55);
		hash.add(78);
		hash.add(78);
		//hash.add(null);
		
		System.out.println(hash.size());
		
		ArrayList<Integer> list=new ArrayList<>(hash);
		Collections.sort(list);
		System.out.println(list);
		
		
		LinkedHashSet<Integer> lhs = new LinkedHashSet<Integer>(list);
		System.out.println(list);
		Collections.sort(list);
		System.out.println(list);
		System.out.println(Collections.max(hash));
	}
}
