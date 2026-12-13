package Encpsulation.BankAcc;

public class main {

	public static void main(String[] args) {
		BankAccount b = new BankAccount(123, "Lavs", 20000);
		b.display();
		System.out.println("Amount After Deposit : " + b.deposit(30000));
		System.out.println("Amount After WithDraw: " + b.withdraw(10000));
		

	}

}
