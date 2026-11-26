package Methods;
//Employee Management System
public class EMS {
	int eid;
	String ename;
	double salary;
	
	static String company_name;
	double anual_salary;
	
	public EMS(int eid,String ename,double salary) {
		this.eid = eid;
		this.ename = ename;
		this.salary = salary;
	}
	public static String CompanyName() {
		company_name = "CODEGNAN";
		return company_name;
	}
	public double AnnualSalary() {
		anual_salary = salary *12;
		return anual_salary;
	}
	
	public void display() {
		System.out.println("Employee ID : "+eid);
		System.out.println("Employee Name : "+ename);
		System.out.println("Salary : "+salary);
		System.out.println("Company Name : " +CompanyName());
		System.out.println("Annual Salary : " +AnnualSalary());

	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		EMS e1 = new EMS(101, "Lavanya", 25000);
		EMS e2 = new EMS(102, "Sam", 30000);
		EMS e3 = new EMS(103, "Raj", 40000);
		
		System.out.println("-----------------Employee 1 Details ---------------");
		e1.display();
		System.out.println("\n-----------------Employee 2 Details ---------------");
		e2.display();
		System.out.println("\n-----------------Employee 3 Details ---------------");
		e3.display();
		

	}

}
