package Abstraction.RideBookingPlatform;

public class Car extends BookRide{

	
	public Car(String driverName, String vehicleNumber, String pickupLocation, String dropLocation, double Distance) {
		super(driverName, vehicleNumber, pickupLocation, dropLocation, Distance);
	}

	@Override
	 public  double calculatefare() {
		 double BaseFare = 50.0;
		 double RatePerKm = 18.0;
		 double PlatformFee = 20.0;
		 Fare = BaseFare + (Distance*RatePerKm) + PlatformFee ;
		 return Fare;
	 }

}
