package Backednd;

public class SportsCar extends Car{

	public SportsCar(int carid, String carname, double priceperday) {
		super(carid, carname, priceperday);
		// TODO Auto-generated constructor stub
	}
	
	@Override
	public double calculatePrice() {
		return super.calculatePrice() + 500;
		
	}

}
