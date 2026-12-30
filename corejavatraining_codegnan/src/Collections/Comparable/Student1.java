package Collections.Comparable;

public class Student1 implements Comparable<Student1> {
	int sid;
	String name;

	public Student1(int sid, String name) {
		super();
		this.sid = sid;
		this.name = name;
	}


	public void setSid(int sid) {
		this.sid = sid;
	}


	public void setName(String name) {
		this.name = name;
	}



	@Override
	public String toString() {
		return "Student1 [sid=" + sid + ", name=" + name + "]";
	}

	
	
	@Override
	public int compareTo(Student1 s1) {
		return this.name.compareTo(s1.name);
	}		


//	@Override
//	public int compareTo(Student1 s1) {
//		
//		return Integer.compare(this.sid,s1.sid);
//	}



//	@Override
//	public int compareTo(Student1 s1) {
//		return this.sid-s1.sid;
//	}

	

	

}