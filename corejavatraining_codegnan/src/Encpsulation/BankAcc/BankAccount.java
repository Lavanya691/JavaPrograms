package Encpsulation.BankAcc;

public class BankAccount {
	private int accNum;;
	private String accountHolderName;
	private double balance;
	
	double amt;
	double withdrawAmount;
	
	public BankAccount(int accNum, String accountHolderName, double balance) {
		this.accNum = accNum;
		this.accountHolderName = accountHolderName;
		this.balance = balance;
	}
	public int getAccNum() {
		return accNum;
	}
	public void setAccNum(int accNum) {
		this.accNum = accNum;
	}
	public String getAccountHolderName() {
		return accountHolderName;
	}
	public void setAccountHolderName(String accountHolderName) {
		this.accountHolderName = accountHolderName;
	}
	public  double getBalance() {
		return balance;
	}
	private void setBalance(double balance) {
		this.balance = balance;
	}
	
	public double deposit(double amt) {
		balance+=amt;
		return balance;
		
	}
	
	public double withdraw(double withdrawAmount) {
		if(withdrawAmount<0 || withdrawAmount>balance) {
			System.out.println("Insufficient Balance");
		}else{
		balance-=withdrawAmount;
		}
		return balance;
	}
	public void display() {
		System.out.println("Account Number : " +accNum);
		System.out.println("Account Holder Name: " +accountHolderName);
		System.out.println("Balance : " +balance);
		
	}
}
