package Inheritance.Example;

class BankAccount {
    int balance=1000;
	
	public BankAccount(int balance){
		System.out.println("Parent Constructor");
	}
	public BankAccount(){
		System.out.println("Bank Account Constructor default");
	}
	public void display() {
		//System.out.println(balance);
		System.out.println("parent display method");
	}	
	
	public static void display1() {
		//System.out.println(balance);
		System.out.println("parent static display method");
	}

}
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

class CurrentAccount extends SavingAccount{

	public CurrentAccount() {
		//super();
		System.out.println("Current account default");
	}
	
public static void main(String[] args) {
	CurrentAccount c = new CurrentAccount();
}
}
