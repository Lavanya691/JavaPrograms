package Collections.Map.StudentMarks;

import java.util.List;
import java.util.Map;
import java.util.TreeSet;
import java.util.ArrayList;
import java.util.HashMap;

public class Grade {
	public static void main(String[] args) {
		List<Student> l = new ArrayList<>();
		l.add(new Student(101,"Sundhar","C"));
		l.add(new Student(102,"Pooja","B"));
		l.add(new Student(103,"Ranjith","A"));
		l.add(new Student(104,"Lavanya","A"));
		l.add(new Student(105,"Jaan","A++"));
		l.add(new Student(106,"Kavya","B"));
		
		TreeSet<Student> Agrade = new TreeSet<>();
        for(Student p:l) {
      	      if(p.getGrade().equals("A")) {
      	        Agrade.add(p);
           }
        }
        System.out.println(Agrade);
		
	}
}
