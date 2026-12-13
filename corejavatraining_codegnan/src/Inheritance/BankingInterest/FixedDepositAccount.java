package Inheritance.BankingInterest;

public class FixedDepositAccount extends BankAccount{

	@Override
	public void calculateInterest(double amount) {
		interest = amount*7/100;
		System.out.printf("Fixed Deposit Interest: Rs.%.0f%n",interest);
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		BankAccount[] accounts= new BankAccount[3];
		accounts[0]=new SavingsAccount();
		accounts[1]=new CurrentAccount();
		accounts[2]=new FixedDepositAccount();
		
		amount = 10000;
		for(int i = 0;i<accounts.length;i++) {
			accounts[i].calculateInterest(amount);
		}
	}

}
