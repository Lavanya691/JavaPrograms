package Collections.Map.Programs;

import java.util.*;

public class GroupStudents {
	int id;
	String name;
	String grade;
	
	public GroupStudents(int id, String name, String grade) {
		this.id = id;
		this.name = name;
		this.grade = grade;
	}
	
	

	public int getId() {
		return id;
	}



	public void setId(int id) {
		this.id = id;
	}



	public String getName() {
		return name;
	}



	public void setName(String name) {
		this.name = name;
	}



	public String getGrade() {
		return grade;
	}



	public void setGrade(String grade) {
		this.grade = grade;
	}


	

	@Override
	public String toString() {
		return "GroupStudents [id=" + id + ", name=" + name + ", grade=" + grade + "]";
	}



	public static void main(String[] args) {

	List<GroupStudents> s = new ArrayList<>();
	s.add(new GroupStudents(101, "sundhar", "B"));
	s.add(new GroupStudents(101, "sundhar", "B"));
	s.add(new GroupStudents(101, "sundhar", "B"));
	s.add(new GroupStudents(101, "sundhar", "B"));
	s.add(new GroupStudents(101, "sundhar", "B"));
	s.add(new GroupStudents(101, "sundhar", "B"));
	
	}
}
