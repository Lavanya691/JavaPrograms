package Abstraction.Hospital;

public abstract class Patient {
	int id;
	String pname;
	String disease;
	
	public Patient(int id,String pname,String disease){
		this.id = id;
		this.pname=pname;
		this.disease=disease;
	}
	
	public void display() {
		System.out.println("Patient Id : " + id);
		System.out.println("Patient Name : " + pname);
		System.out.println("Patient Disease : " + disease);		
	}
	
	public abstract void bill();
	
}

class Inpatient extends Patient{

	public Inpatient(int id, String pname, String disease) {
		super(id, pname, disease);
	}

	@Override
	public void bill() {
		int billperday = 1000;
		int days = 5;
		int medicalamount = 3000;
		int totalbill = (billperday*days) + medicalamount;
		System.out.println("Bill for In Patient : " + totalbill);	
	}
}

class Outpatient extends Patient{

	public Outpatient(int id, String pname, String disease) {
		super(id, pname, disease);
	}

	@Override
	public void bill() {
		int op = 1000;
		int medicinebill = 2000;
		System.out.println("Bill for Out Patient : " + (op+medicinebill));
		
	}	
}

