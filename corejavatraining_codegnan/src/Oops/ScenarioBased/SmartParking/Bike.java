package Oops.ScenarioBased.SmartParking;

public class Bike extends Vehicle{
	private static final double hourly_rate = 20.0;

	public Bike(int regnum, String ownersname, int parkingduration) {
		super(regnum, ownersname, parkingduration);
	}

	@Override
	public void park() {
		System.out.println("Parking Slot : Two Wheeler Zone");
		
	}

	@Override
	public double getHourlyRate() {
		
		return hourly_rate;
	}

	
}
