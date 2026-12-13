package Oops.ScenarioBased.SmartParking;

public class Main {
	public static void main(String[] args) {
		Vehicle v1 = new Bike(121,"Lavanya",3);
		Vehicle v2 = new Bike(122,"Pooja",5);
		Vehicle v3 = new Bike(123,"jaan",1);
		
		
		System.out.println("\n--------Bike Parking Details ---------\n");
		v1.display();
		v1.park();
		System.out.println("Hourly Rate : " + v1.getHourlyRate());
        System.out.println("Weekday Fee : " + v1.calculateFee());
        System.out.println("Weekend Fee : " + v1.calculateFee(true));
        
        System.out.println("\n--------Car Parking Details ---------\n");
		v2.display();
		v2.park();
		System.out.println("Hourly Rate : " + v2.getHourlyRate());
        System.out.println("Weekday Fee : " + v2.calculateFee());
        System.out.println("Weekend Fee : " + v2.calculateFee(true));
        
        System.out.println("\n--------ElectricCar Parking Details ---------\n");
		v3.display();
		v3.park();
		System.out.println("Hourly Rate : " + v3.getHourlyRate());
        System.out.println("Weekday Fee : " + v3.calculateFee());
        System.out.println("Weekend Fee : " + v3.calculateFee(true));
	}
}
