package Inheritance.Task1PaymentGatewaySystem;

public class NetBankingPayment extends Payment{
	
	@Override
	public void processPayment(int amount) {
		System.out.println("Processing Net Payment:" + amount);
	}

	public static void main(String[] args) {
		Payment p = new UpiPayment();
		Payment p1 = new CredictCardPayment();
		Payment p2 = new NetBankingPayment();

		p.processPayment(5000);
		p1.processPayment(5000);
		p2.processPayment(5000);

	}

}
