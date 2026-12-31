package java8;

import java.util.ArrayList;
import java.util.List;

public class StreamEmployeeMain {
	public static void main(String[] args) {
		List<StreamEmployee> e = new ArrayList<>();
		e.add(new StreamEmployee(101,"sundhar","chennai",30000));
		e.add(new StreamEmployee(102,"pooja","banaglore",50000));
		e.add(new StreamEmployee(103,"ranjith","hyd",40000));
		e.add(new StreamEmployee(104,"lavanya","hyd",70000));
		
		for(StreamEmployee emp:e) {
		System.out.println(emp);
		}
	}
	
}
