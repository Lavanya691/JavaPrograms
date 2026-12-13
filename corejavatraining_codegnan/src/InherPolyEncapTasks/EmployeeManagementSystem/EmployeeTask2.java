package InherPolyEncapTasks.EmployeeManagementSystem;

public class EmployeeTask2 {
	
	private int empid;
	private String empname;
	private int sal;
	
	public EmployeeTask2(int empid,String empname,int sal) {
		this.empid = empid;
		this.empname=empname;
		this.sal=sal;
	}
	
	public int getEmpID() {
		return empid;
	}
	public void setEmpID(int empid) {
		this.empid = empid;
	}
	public String getEmpName() {
		return empname;
	}
	public void setEmpName(String empname) {
		this.empname=empname;
	}
	public int getSalary() {
		return sal;
	}
	public void setSalary(int sal) {
		this.sal=sal;
	}
	
	public void displayDetails()	{
		System.out.println("Employee ID          : " +empid);
		System.out.println("Employee Name        : " +empname);
		System.out.println("Salary               : " +sal);
	}
}

class Developer extends EmployeeTask2{
	
	private String programmingLanguage;
	private String projectName;
		
	public Developer(int empid, String empname, int sal, String programmingLanguage, String projectName) {
		super(empid, empname, sal);
		this.programmingLanguage = programmingLanguage;
		this.projectName = projectName;
	}

	public String getProgrammingLanguage() {
		return programmingLanguage;
	}
	public void setProgrammingLanguage(String programmingLanguage) {
		this.programmingLanguage = programmingLanguage;
	}
	public String getProjectName() {
		return projectName;
	}
	public void setProjectName(String projectName) {
		this.projectName = projectName;
	} 
	
	@Override
	public void displayDetails() {
		super.displayDetails();
		System.out.println("Programming Language : " +programmingLanguage);
		System.out.println("Project Name         : " +projectName);

	}
}

class Tester extends EmployeeTask2{
	private String testingTool;
	private String automationType;
	
	public Tester(int empid, String empname, int sal, String testingTool, String automationType) {
		super(empid, empname, sal);
		this.testingTool = testingTool;
		this.automationType = automationType;
	}

	public String getTestingTool() {
		return testingTool;
	}
	public void setTestingTool(String testingTool) {
		this.testingTool = testingTool;
	}
	public String getAutomationType() {
		return automationType;
	}
	public void setAutomationType(String automationType) {
		this.automationType = automationType;
	}
	@Override
	
	public void displayDetails() {
		super.displayDetails();
		System.out.println("Testing Tool         :  " +testingTool);
		System.out.println("Automation Type      : " +automationType);
		
	}


}
