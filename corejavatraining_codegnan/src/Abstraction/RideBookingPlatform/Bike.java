package Abstraction.RideBookingPlatform;

public class Bike extends BookRide {

	 public Bike(String driverName, String vehicleNumber, String pickupLocation, String dropLocation, double Distance) {
		super(driverName, vehicleNumber, pickupLocation, dropLocation, Distance);
	}

	 @Override
	 public  double calculatefare() {
		 double BaseFare = 20.0;
		 double RatePerKm = 8.0;
		 Fare = BaseFare + (Distance*RatePerKm);
		 return Fare;
	 }
}
