package InherPolyEncapTasks.EmployeeManagementSystem;

public class Main{
public static void main(String[] args) {
	Developer d = new Developer(201,"Anjali",65000,"Java","Online Banking System");
	Tester t = new Tester(202,"Kiran",55000,"Selenium","Hybrid Framework");
	System.out.println("------- Developer Details ---------\n");
	d.displayDetails();
	System.out.println("\n------ Tester Details --------\n");
	t.displayDetails();
}
}