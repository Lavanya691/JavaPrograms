package Abstraction.OnlineFoodDeliverySystem;

public class Main {
  public static void main(String[] args) {
	
	  Restaurant rest=new Pizza("Pizza Hut", "Kukatpally","Chicken pizza");
	  Restaurant rest1=new Biryani("Paradise", "JNTU","Mandi");
	  Restaurant rest2=new Bakery("IGP Cakes", "Nijampet","Chese cake");
	  
	  System.out.println("------------ pizza Restaurant Details -------------\n");
	  rest.order();
	  rest.preparingFood();
	  rest.display();
	  
	  System.out.println("\n------------ Biryani Restaurant Details -------------\n");
	  rest1.order();
	  rest1.preparingFood();
		  rest1.display();
	  
	  System.out.println("\n------------ Bakery Restaurant Details -------------\n");
	  rest2.order();
	  rest2.preparingFood();
	  rest2.display();
}
}
