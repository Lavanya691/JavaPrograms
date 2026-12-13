package Abstraction.OnlineFoodDeliverySystem;

public class Bakery extends Restaurant{

	public Bakery(String name, String location, String foodItem) {
		super(name, location, foodItem);
	}
	
	public void preparingFood() {
		System.out.println( "Your " + foodItem + " is preparing");
	}
}
