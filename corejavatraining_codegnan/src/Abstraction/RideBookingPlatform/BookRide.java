package Abstraction.RideBookingPlatform;

public abstract class BookRide {
	String DriverName;
	String VehicleNumber;
	String PickupLocation;
	String DropLocation;
		
	double Distance;
	double Fare;

      public BookRide(String driverName, String vehicleNumber, 
    		     String pickupLocation, String dropLocation,double Distance) {
	          
	             DriverName = driverName;
	             VehicleNumber = vehicleNumber;
	             PickupLocation = pickupLocation;
	             DropLocation = dropLocation;
	             this.Distance = Distance;
	          
          }
      
      public  abstract double calculatefare();
      
      public void DisplayRideDetails() {
    		System.out.println("Driver Name : " +DriverName);
    		System.out.println("Vehicle Number : " +VehicleNumber);
    		System.out.println("Pickup Location : " +PickupLocation);
    		
    		System.out.println("Distance : " +Distance);System.out.println("Drop Location : " +DropLocation);
    		System.out.printf("Total Fare : Rs.%.2f%n", +calculatefare());
      }

}





