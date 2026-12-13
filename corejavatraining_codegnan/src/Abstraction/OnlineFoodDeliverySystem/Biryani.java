package Abstraction.OnlineFoodDeliverySystem;

public class Biryani extends Restaurant {

	public Biryani(String name, String location, String foodItem) {
		super(name, location, foodItem);
	}
	
	@Override
	public void preparingFood() {
		System.out.println( "Your " + foodItem+"is preparing");
	}

}
