package Collections.Sets;

import java.util.HashSet;

public class Student {
	public Student(int i, String string) {
		// TODO Auto-generated constructor stub
	}

	public static void main(String[] args) {
		HashSet<Student> hs = new HashSet();
		hs.add(new Student(101,"ram"));
		hs.add(new Student(101,"ram"));
		hs.add(new Student(101,"ram"));
		hs.add(new Student(102,"sam"));
		
		System.out.println(hs.size());
	}
}
