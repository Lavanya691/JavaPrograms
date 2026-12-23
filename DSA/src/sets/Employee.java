package sets;

import java.util.HashSet;

public class Employee {
	int id;
	String name;
	int salary;
	Employee(int id,String name,int salary){
		this.id=id;
		this.name=name;
		this.salary=salary;
	}
	public String toString() {
		 return "[id=" + id + ", name=" + name + ", salary=" + salary + "]";
	}
public static void main(String[] args) {
	HashSet<Employee> hs=new HashSet();
	Employee e1=new Employee(101,"sushma",90000);
	Employee e2=new Employee(102,"lavanya",90000);
	Employee e3=new Employee(103,"nageswari",100000);
	hs.add(e1);
	hs.add(e2);
	hs.add(e3);
	for(Employee a:hs) {
	System.out.println(a);
	}
}
}
