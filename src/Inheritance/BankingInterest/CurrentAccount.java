package Inheritance.BankingInterest;

public class CurrentAccount extends BankAccount{
	@Override
	public void calculateInterest(double amount) {
		interest = amount*2/100;
		 System.out.printf("Current Account Interest: Rs.%.0f%n",interest);
	 }
}
