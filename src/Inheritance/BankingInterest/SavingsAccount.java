package Inheritance.BankingInterest;

public class SavingsAccount extends BankAccount {

	@Override
	public void calculateInterest(double amount) {
		 interest = amount*4/100;
		 System.out.printf("Savings Account Interest: Rs.%.0f%n",interest);
	 }
}
