package Collections.Map.Programs;

import java.util.List;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.TreeMap;

public class Tasks {

	public static void main(String[] args) {
		
//1.Add and retrieve values
		
//		Map<String,Integer> hm = new HashMap<>();
//		hm.put("sundhar", 87);
//		hm.put("pooja", 90);
//		hm.put("ranjith", 89);
//		hm.put("lavanya", 95);
//		hm.put("jaan", 92);
//		
//		System.out.println("Student Marks : ");
//		System.out.println(hm);
//		
//		System.out.println("Marks of Lavanya: " + hm.get("lavanya"));
		
		
//Check for key and value
//		Map<String,Integer> hm = new HashMap<>();
//		hm.put("sundhar", 87);
//		hm.put("pooja", 90);
//		hm.put("ranjith", 89);
//		hm.put("lavanya", 95);
//		hm.put("jaan", 92);
//		
//		System.out.println(hm.containsKey("lavanya"));
//		System.out.println(hm.containsValue(89));
		
		
//word count
//		Map<String,Integer> hm = new LinkedHashMap<>();
//		String s = "Hello world hello Java world";
//		String[] word = s.split(" ");
//		for(String w:word) {
//			w = w.toLowerCase();
//			hm.put(w, hm.getOrDefault(w,0)+1);			
//		}
//		System.out.println(hm);
		

//a given string using a map.
//		Map<Character,Integer> hm = new LinkedHashMap<>();
//		String s = "SUCCESS";
//		for(char ch:s.toCharArray()) {
//			
//			hm.put(ch, hm.getOrDefault(ch, 0)+1);
//		}
//		  for(char ch:hm.keySet()) {
//			  if(hm.get(ch) == 1) {
//				  System.out.print(ch+" ");
//			  }	
//		}
		

//Sort map by keys  or values
//	1. Sort a HashMap by keys using TreeMap.
		
		Map<String,Integer> hm = new HashMap<>();
		hm.put("sundhar", 87);
		hm.put("pooja", 90);
		hm.put("ranjith", 89);
		hm.put("lavanya", 95);
		hm.put("jaan", 92);
		
		TreeMap<String,Integer>  tm = new TreeMap<>(hm);
		System.out.println("Sorting using keys...........");
		System.out.println(tm);
//	2. Sort a HashMap by values using List<Map.Entry> and Collections.sort().
		
	List<Map.Entry<String,Integer>> entry = new ArrayList<>();
	entry.addAll(hm.entrySet());
	Collections.sort(entry,(e1,e2)->e1.getValue().compareTo(e2.getValue()));
	for(Map.Entry<String, Integer> e:entry) {
		System.out.println(e.getKey() + " = " + e.getValue());
	}
		
		
	}

}
