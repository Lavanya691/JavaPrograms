package DSA;

public class EmployeeDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Employee emp1 = new Employee(123,"bahubali");
		Employee emp2 = new Employee(832,"devasena");
		Employee emp3 = new Employee(483,"rajamatha");
		Employee emp4 = new Employee(382,"katappa");
		
		Employee emp[] = {emp1,emp2,emp3,emp4};
		for(Employee  ee:emp) {
			System.out.println(ee);
		}

	}

}
