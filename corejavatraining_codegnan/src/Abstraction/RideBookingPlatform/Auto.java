package Abstraction.RideBookingPlatform;

public class Auto extends BookRide{
	
	public Auto(String driverName, String vehicleNumber, String pickupLocation, String dropLocation, double Distance) {
		super(driverName, vehicleNumber, pickupLocation, dropLocation, Distance);
	}
	@Override
	 public  double calculatefare() {
		 double BaseFare = 30.0;
		 double RatePerKm = 12.0;
		 Fare = BaseFare + (Distance*RatePerKm);
		 return Fare;
	 }

}
