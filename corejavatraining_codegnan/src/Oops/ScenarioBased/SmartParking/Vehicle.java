package Oops.ScenarioBased.SmartParking;

public abstract class Vehicle {
	//Encapsulation
	private int regnum;
	private String ownersname;
	private int parkingduration;
	
	double Fee;
	
	//cons
	public  Vehicle(int regnum,String ownersname,int parkingduration) {
		if(parkingduration <=0) {
			System.out.println("Parking Hours must be atleast 1 hour");
		}
		this.regnum=regnum;
		this.ownersname=ownersname;
		this.parkingduration = parkingduration;		
	}

	//getters
	public int getRegnum() {
		return regnum;
	}

	public String getOwnersname() {
		return ownersname;
	}

	public int getParkingduration() {
		return parkingduration;
	}
	

	public void display() {
		System.out.println("Registration Number : " +regnum);
		System.out.println("Owners Name : " +ownersname);
		System.out.println("Parking Duration : " +parkingduration);
	}
	
	public abstract void park();
	public abstract double getHourlyRate() ;
	
	public double calculateFee() {
		 Fee = parkingduration * getHourlyRate();
		 return Fee;
	}
	public double calculateFee(boolean weekend) {
		if(weekend) {			
			return Fee * 1.5;
		}
		return Fee;
	}
	
}
