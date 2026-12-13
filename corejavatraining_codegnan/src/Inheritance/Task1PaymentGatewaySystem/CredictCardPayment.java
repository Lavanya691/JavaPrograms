package Inheritance.Task1PaymentGatewaySystem;

public class CredictCardPayment extends Payment{

	@Override
	public void processPayment(int amount) {
		System.out.println("Processing Credit Card Payment:" + amount);
	}
}
