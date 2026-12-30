package Collections.Map;

import java.util.HashMap;
import java.util.TreeMap;

public class TreeMapDemo {
	public static void main(String[] args) {
		TreeMap<Integer,String> tm = new TreeMap<>();
		
		tm.put(101, "Sundhar");	
		tm.put(102, "Pooja");
		tm.put(100, "Ranjith");
		tm.put(115, "Lavs");
		tm.put(120, "Kaavs");
//		tm.put(115, "Jaan"); // allow duplicate keys
//		tm.put(105, "Lavs"); // allow duplicate val
//		tm.put(104, null);
//		tm.put(null,"Jaan"); //null pointer exception 
				
		System.out.println(tm);
		
		
		HashMap<Integer,String> hm = new HashMap<>(tm);
		System.out.println(hm);
	}

}
