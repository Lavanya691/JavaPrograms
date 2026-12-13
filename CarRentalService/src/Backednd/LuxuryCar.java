package Backednd;

public class LuxuryCar extends Car{

	public LuxuryCar(int carid, String carname, double priceperday) {
		super(carid, carname, priceperday);
		// TODO Auto-generated constructor stub
	}
	
	@Override
	public double calculatePrice() {
		return super.calculatePrice() +1000;
	}
}
