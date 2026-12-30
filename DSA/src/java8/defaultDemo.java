package java8;

interface Vehicle{
	void start();
	default void fueltype() {
		System.out.println("Fuel is enabled");
	}
}

class Car implements Vehicle{
	@Override
	public void start() {
		System.out.println("Car Started");
	}
}

class Truck implements Vehicle{
	@Override
	public void start() {
		System.out.println("Truck Started");
	}
	@Override
	public void fueltype() { //we can override defualt funct
		System.out.println("dual fuetype is enabled");
	}
}
public class defaultDemo {
	public static void main(String[] args) {
		Car c = new Car();
		c.start();
		c.fueltype();
		Truck t = new Truck();
		t.start();
		t.fueltype();
	}
}
