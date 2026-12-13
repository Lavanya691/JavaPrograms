package Abstraction.Hospital;

public class Main {
	public static void main(String[] args) {
		Patient p = new Inpatient(1,"Ram","Carona");
		Patient p1 = new Outpatient(1,"Ram","Fever");
		
		System.out.println("======== Inpatient Details ========");
		p.display();
		p.bill();
		
		System.out.println("\n======== Outpatient Details ========");
		p1.display();
		p1.bill();		
		
	}
}
