package Inheritance;

public class SavingAccount extends BankAccount {
	int accNo = 1234555;
	int balance = 900;
	public SavingAccount(){
		super(60);
		System.out.println("Savings Account Constructor default");
	}
	public SavingAccount(int c){
		super(60); 
		System.out.println("Child Constructor");
	}
	
	@Override
	
	public void display() {
		System.out.println(balance);
		System.out.println("Child display method");
	}
	
	//static can't overrode it is a class level
	public static void display1() {
		//super.balance;
		//System.out.println(super.balance);
		//display();
		//super.display();
		//System.out.println(balance);
		System.out.println("Child static display1 method");
	}
	
	public static void main(String[] args) {
		//BankAccount b1 = new BankAccount();
		//SavingAccount s1 = new SavingAccount();
		//s1.display1();
		
		
		//dyanamic method dispatching
		BankAccount b = new SavingAccount();
		b.display1();

	}

}
