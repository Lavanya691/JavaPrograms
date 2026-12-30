package Collections.Map;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class HashMapDemo{
	public static void main(String[] args) {
		HashMap<Integer,String> hm = new HashMap<>();
		
		hm.put(101, "Sundhar");		
		hm.put(100, "Ranjith");
		hm.put(115, "Lavs");
		hm.put(102, "Pooja");
//		hm.put(104,null);
//		hm.put(null,null);
//		hm.put(null,"Jaan");
		
		System.out.println(hm);
		System.out.println(hm.containsKey(100));
		System.out.println(hm.containsKey(1001));
		System.out.println(hm.containsValue(null));
//		hm.remove(100);
//		System.out.println(hm);
		
		//take argument as set 
		Set<Integer> keys = hm.keySet();
		System.out.println(keys);
		
		Collection<String> val = hm.values();
		System.out.println(val);
		
		System.out.println(hm.get(101));
		
//		for(Integer key:keys) {
//			System.out.println(key+":" + hm.get(key));
//		}
		
//		for(Map.Entry<Integer,String> entry:hm.entrySet()) {
//			System.out.println(entry);
//			//System.out.println(entry.getKey() +":" + entry.getValue());
//		}		

		
//key  which are even
//		for(Integer key:keys) {
//			if(key % 2 == 0){
//				System.out.println(key+":" + hm.get(key));				
//			}
//	}
			
			for(Map.Entry<Integer,String> entry:hm.entrySet()) {
				if(entry.getKey() % 2 == 0) {
			    System.out.println(entry);
			    }			
		}
			
//val starts with R
			
		}
	}

