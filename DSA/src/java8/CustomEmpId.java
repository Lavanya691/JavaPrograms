package java8;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class CustomEmpId {
	public static void main(String[] args) {
		ArrayList<Employee> al = new ArrayList<>();
		
		al.add(new Employee(102,"Pooja"));
		al.add(new Employee(104,"Lavanya"));
		al.add(new Employee(101,"Sundhar"));
		al.add(new Employee(103,"Ranjith"));
		
		System.out.println(al);
		System.out.println("========================\n");
		
		Comparator<Employee> emp =(e1,e2)->(e1.empid<e2.empid)? -1 : (e1.empid>e2.empid) ? 1 : 0;
		
		Collections.sort(al,emp);
		System.out.println(al);
		System.out.println("========================");
	}

}
