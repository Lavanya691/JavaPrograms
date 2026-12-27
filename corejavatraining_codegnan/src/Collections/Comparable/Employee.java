package Collections.Comparable;

public class Employee {
	int emp_id;
	String emp_name;
	public Employee(int emp_id, String emp_name) {
		super();
		this.emp_id = emp_id;
		this.emp_name = emp_name;
	}
	public void setEmp_id(int emp_id) {
		this.emp_id = emp_id;
	}
	public void setEmp_name(String emp_name) {
		this.emp_name = emp_name;
	}
	
	
	
	@Override
	public String toString() {
		return "Employee [emp id=" + emp_id + ", name=" + emp_name + "]";
	}
	
	@Override
	public int compareTo(Employee e) {
		return this.emp_name.compareTo(e.emp_name);
	}
	@Override
	public int tq(Employee e) {
		
		return Integer.compare(this.emp_id,e.emp_id);
	}

}
