package Inheritance.Task1PaymentGatewaySystem;

public class UpiPayment extends Payment {
	
	@Override
	public void processPayment(int amount) {
		System.out.println("Processing UPI Payment:" + amount);
	}
}
