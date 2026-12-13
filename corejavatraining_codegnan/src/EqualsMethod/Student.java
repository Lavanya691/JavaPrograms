package EqualsMethod;

public class Student {
	int sid;
	String sname;
	
	
	public Student(int sid, String sname) {
		super();
		this.sid = sid;
		this.sname = sname;
	}
	public boolean equals(Object std) {
		if(this == std) {
			return true;
		}
		if(std instanceof Student) {
			Student std1 = (Student)std;
			return this.sid==std1.sid && this.sname.equals(std1);
		}
		return false;
	}
	public String toString() {
		return "sid:" + sid + "sname : " + sname;
	}
}
