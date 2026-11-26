package Inheritance;

public class BankAccount {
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
