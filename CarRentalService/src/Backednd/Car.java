package Backednd;

public class Car {
	private int carid;
	private String carname;
	private double priceperday;
	public Car(int carid, String carname, double priceperday) {
		if(priceperday<0) {
			System.out.println("Invalid");
		}
		this.carid = carid;
		this.carname = carname;
		this.priceperday = priceperday;
	}
	public int getCarid() {
		return carid;
	}
	public void setCarid(int carid) {
		this.carid = carid;
	}
	public String getCarname() {
		return carname;
	}
	public void setCarname(String carname) {
		this.carname = carname;
	}
	public double getPriceperday() {
		return priceperday;
	}
	public void setPriceperday(double priceperday) {
		this.priceperday = priceperday;
	}
	
	public double calculatePrice() {
		return priceperday;
		
	}
	
	public void displaycardetails() {
		System.out.println("Car Id : " +carid);
		System.out.println("Car Name : " +carname);
		System.out.println("Car Prize Per day : " +calculatePrice());
	}
	
	
}
