package Inheritance.StudentCollegeStudent;

public class Student {
	int id;
	String name;
	int marks;
	
	public Student(int id,String name ,int marks) {
		this.id=id;
		this.name=name;
		this.marks=marks;
	}
	
	public void display() {
		System.out.println("Student Id : " + id);
		System.out.println("Student Name : " + name);
		System.out.println("Student Marks : " + marks);
	}
}

class Clg extends Student {

	 String course;
	 String clgname;

	public Clg(int id, String name, int marks,String course,String clgname) {
		super(id, name, marks);
		this.course = course;
		this.clgname=clgname;
	}
	
	public void display() {
		super.display();
		System.out.println("Course : " + course);
		System.out.println("College Name : " + clgname);
	}
	
}
