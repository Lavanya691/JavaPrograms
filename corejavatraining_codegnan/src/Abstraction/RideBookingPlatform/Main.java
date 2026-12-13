package Abstraction.RideBookingPlatform;

public class Main {

	public static void main(String[] args) {
	BookRide b = new Bike("Ravi Kumar", "TS-09-AB-1234", "Hitech City", "Gachibowli", 5.0);
	BookRide b1 = new Auto("Ravi Kumar", "TS-09-AB-1234", "Hitech City", "Gachibowli", 5.0);
	BookRide b2= new Car("Ravi Kumar", "TS-09-AB-1234", "Hitech City", "Gachibowli", 5.0);
	
	
	System.out.println("----- Ride DEtails -----\n");
	System.out.println("Service Type : Bike ");
	b.DisplayRideDetails();
	System.out.println(" ");
	

	System.out.println("Service Type : Auto ");
	b1.DisplayRideDetails();
	System.out.println(" ");
	

	System.out.println("Service Type : Car ");
	b2.DisplayRideDetails();
	
	
	}

}
