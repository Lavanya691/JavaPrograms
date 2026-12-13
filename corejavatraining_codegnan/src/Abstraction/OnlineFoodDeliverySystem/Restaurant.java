package Abstraction.OnlineFoodDeliverySystem;

public abstract class Restaurant{
	String name;
	String location;
	String foodItem;
	public Restaurant(String name, String location,String foodItem) {
		this.name = name;
		this.location = location;
		this.foodItem=foodItem;
	}
	
	public void order() {
        System.out.println("order is placed Successfully.............."
        		+ "\n"+"It will be delivered within the short time.............. ");
        
}
	
	public abstract void preparingFood();
	
	public void display() {
		System.out.println("Your " + foodItem +" is Ordered from " + name + ","+location);		
	}
	
}
