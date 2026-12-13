package Backednd;

public class Rental {
	private static int rentalid = 300;
	private Car car;
	private Customer customer;
	private int rentaldays;
	public Rental(Car car, Customer customer, int rentaldays) {

	    if (rentaldays <= 0) {
	        throw new IllegalArgumentException("Rental days must be greater than zero");
	    }

	    rentalid++;
	    this.car = car;
	    this.customer = customer;
	    this.rentaldays = rentaldays;
	}
	public int getRentalid() {
		return rentalid;
	}
	public void setRentalid(int rentalid) {
		this.rentalid = rentalid;
	}
	public Car getCar() {
		return car;
	}
	public void setCar(Car car) {
		this.car = car;
	}
	public Customer getCustomer() {
		return customer;
	}
	public void setCustomer(Customer customer) {
		this.customer = customer;
	}
	public int getRentaldays() {
		return rentaldays;
	}
	public void setRentaldays(int rentaldays) {
		this.rentaldays = rentaldays;
	}
	
	public double calculateRentalAmount() {
		double price = car.calculatePrice();
	    double total = price * rentaldays;
	    return total;		
	}
	
	public void displayRentalDetails() {
		System.out.println("Rental ID : " + rentalid);
	    System.out.println("----- CAR DETAILS -----");
	    car.displaycardetails();
	    System.out.println("----- CUSTOMER DETAILS -----");
	    customer.displayCustomerDetails();
	    System.out.println("Rental Days : " + rentaldays);
	    System.out.printf("Total Amount : Rs. %.2f%n", calculateRentalAmount());    
	}
	
}
