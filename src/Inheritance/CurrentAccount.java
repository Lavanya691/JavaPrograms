package Inheritance;

public class CurrentAccount extends SavingAccount{

	public CurrentAccount() {
		//super();
		System.out.println("Current account default");
	}
	
public static void main(String[] args) {
	CurrentAccount c = new CurrentAccount();
}
}
