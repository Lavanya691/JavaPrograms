package Abstraction.OnlineFoodDeliverySystem;

public class Pizza extends Restaurant{

	public Pizza(String name, String location,String foodItem) {
		super(name, location,foodItem);
	}

	

	@Override
	public void preparingFood() {
		System.out.println( "Your " + foodItem+"is preparing");
	}	

}
