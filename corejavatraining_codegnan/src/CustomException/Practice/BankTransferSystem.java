package CustomException.Practice;

import java.util.*;

public class BankTransferSystem {
	public static void transfer(int amt,int balanceA,int balanceB) {
		if(amt<=0) {
			throw new InvalidAmountException("Amount must be greater than zero");
			
		}
		if(amt>balanceA) {
			throw new InsufficientBalanceException("Amount is Insufficient");
		}
		balanceA = balanceA - amt;
        balanceB = balanceB + amt;

        System.out.println("Transfer Successful!");
        System.out.println("Account A Balance: " + balanceA);
        System.out.println("Account B Balance: " + balanceB);
	}
	
	
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int balanceA = 10000;
		int balanceB = 5000;
		
		 System.out.println("Account A Balance: " + balanceA);
	     System.out.println("Account B Balance: " + balanceB);
	     System.out.println("Enter Transfer Amount : ");
	     int amt = sc.nextInt();
	     try {
	    	 transfer(amt,balanceA,balanceB);
	     }catch(InvalidAmountException e) {
	    	 System.out.println("InvalidAmountException : "+e.getMessage());
	     }catch(InsufficientBalanceException e) {
	    	 System.out.println("InsuffientBalanceException : "+e.getMessage());
	     }

	}

}

class InvalidAmountException extends RuntimeException{

	public InvalidAmountException(String msg) {
		super(msg);
	}
	
}

class InsufficientBalanceException extends RuntimeException{

	public InsufficientBalanceException(String msg) {
		super(msg);
	}
	
}