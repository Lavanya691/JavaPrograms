package Oops.ScenarioBased.SmartParking;

public class ElectricCar extends Vehicle{
	private static final double hourly_rate = 30.0;

	public ElectricCar(int regnum, String ownersname, int parkingduration) {
		super(regnum, ownersname, parkingduration);
	}

	@Override
	public void park() {
        System.out.println("Parking Slot : EV Charging Zone");		
	}

	@Override
	public double getHourlyRate() {	
		return hourly_rate;
	}
	
}
