package Oops.ScenarioBased.SmartParking;

public class Car extends Vehicle {
	private static final double hourly_rate = 50.0;
	public Car(int regnum,String ownersname,int parkingduration) {
		super(regnum,ownersname,parkingduration);
	}
	
	@Override
	public void park() {
		System.out.println("Parking Slot : Four Wheeler Zone");
	}

	@Override
	public double getHourlyRate() {
		return hourly_rate;
	}
}
