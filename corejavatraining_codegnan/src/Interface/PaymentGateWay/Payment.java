package Interface.PaymentGateWay;


public interface Payment {
	abstract void pay(double amount);
}

class CredictCard implements Payment{

	@Override
	public void pay(double amount) {
		System.out.println(+amount +" is paid through CredictCard");
	}
	
}

class UPI implements Payment{
	
	@Override
	public void pay(double amount) {
		System.out.println(+amount +" is paid through UPi");
	}
}

class NetBanking implements Payment{
	
	@Override
	public void pay(double amount) {
		System.out.println(+amount +" is paid through NetBanking");
	}
}

class PayPal implements Payment{
	
	@Override
	public void pay(double amount) {
		System.out.println(+amount +" is paid through PayPal");
	}
}

/*1. Payment Gateway Integration
How would you design this application using interfaces?
Define a common PaymentGateway interface with a shared method 
such as pay(amount). Implement this interface in separate classes 
for each payment method (CreditCardPayment, UpiPayment, NetBankingPayment, 
PayPalPayment), and have the checkout module accept a 
PaymentGateway reference (via constructor or setter injection) rather than 
instantiating a specific payment class.

Why is an interface a better choice than creating objects directly?
Creating objects directly inside the checkout module 
(for example, using new CreditCardPayment() inside if-else or switch blocks) 
forces you to modify the checkout code every time a new payment method is added. 
Using an interface follows the Open/Closed Principle—you can add new payment methods 
by creating new classes without changing existing checkout code, and you can easily 
pass mock implementations during testing.

How does this design achieve loose coupling?
The checkout module depends only on the PaymentGateway abstraction, not on any 
concrete payment provider's implementation or SDK. Because the concrete object is 
supplied from outside the checkout module, payment providers can be swapped, updated, 
or extended independently without affecting or recompiling the checkout logic.
*/
