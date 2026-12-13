package Abstraction;
	
abstract class Employee{
	int empid;
	String empname;
	int empsal;
	public Employee(int empid, String empname, int empsal) {
		this.empid = empid;
		this.empname = empname;
		this.empsal = empsal;
	}
	
	public void display() {
		System.out.println("Employee Id : " + empid);
		System.out.println("Employee Name  : " + empname);
		System.out.println("Employee Salary : " + empsal);
		
	}
	
	public abstract void work();
}


class Developer extends Employee{

	public Developer(int empid, String empname, int empsal) {
		super(empid, empname, empsal);
	}

	@Override
	public void work() {
       System.out.println("Developer is writing code...................");		
	}
	
}

class Trainer extends Employee{

	public Trainer(int empid, String empname, int empsal) {
		super(empid, empname, empsal);
	}

	@Override
	public void work() {
		 System.out.println("Trainer is training th Developer..............");
	}
	
}

class Manager extends Employee{

	public Manager(int empid, String empname, int empsal) {
		super(empid, empname, empsal);
	}

	@Override
	public void work() {
		 System.out.println("Manager is ");		
	}
	
}
public class DemoAbs {
	public static void main(String[] args) {
	
	Employee emp = new Developer(121,"Suresh",30000);
	Employee emp1 = new Trainer(122,"Lavs",50000);
	Employee emp2 = new Manager(123,"Poos",40000);
	
	System.out.println("============= Developer Details =============\n ");
	emp.display();
	emp.work();
	
	System.out.println("\n============= Trainer Details =============\n ");
	emp1.display();
	emp1.work();
	
	System.out.println("\n============= Manager Details =============\n  ");
	emp2.display();
	emp2.work();
	
	}

}
