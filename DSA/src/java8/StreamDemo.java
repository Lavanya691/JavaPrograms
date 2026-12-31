package java8;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class StreamDemo {
        public static void main(String[] args) {
			List<Integer> nums = Arrays.asList(34,65,87,35,96,83,75);
			List<String> names = Arrays.asList("sundhar","pooja","ranjith","lavanya");
			
			//names to length
			List<Integer> lengths = names.stream().map(names->names.length()).collect(Collectors.toList());
			System.out.println("names length : " +lengths);
			
			
			//sorted order
			List<String> sort =names.stream().sorted().collect(Collectors.toList());
			System.out.println(sort);
			
			//rev			
			List<String>rev =names.stream().sorted(Comparator.reverseOrder()).collect(Collectors.toList());
			System.out.println(rev);
			
			//find distinct values 
			List<Integer> dis =nums.stream().distinct().collect(Collectors.toList());
			System.out.println(dis);
			
			//skip some elements
			List<Integer> skip =nums.stream().skip(3).collect(Collectors.toList());
			System.out.println(skip);
			
			//fin max elem
			long maxnum =nums.stream().max(Comparator.naturalOrder()).get();
			System.out.println(maxnum);
			
			//find min element 
			long minnum =nums.stream().min(Comparator.naturalOrder()).orElse(0);
			System.out.println(minnum);
			
			//=>to intermediate operations
			List<Integer> inter = nums.stream().filter(n->n%2 == 0).filter(n->n>30).collect(Collectors.toList());
			System.out.println(inter);
			
			//anymatch(basec on condi),nonmatch(based on condi),allmatch(based on condi)
			
			
		}
}
