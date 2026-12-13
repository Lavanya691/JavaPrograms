package InherPolyEncapTasks.ATMSOFTWARESYSTEMS;

public class Account {

	private String username;
    private String location;
    private String accountNumber;
    private String pin;
    private double balance;
	public Account(String username, String location, String accountNumber, String pin, double balance) {
		super();
		this.username = username;
		this.location = location;
		this.accountNumber = accountNumber;
		this.pin = pin;
		this.balance = balance;
	}
	public String getUsername() {
		return username;
	}
	public void setUsername(String username) {
		this.username = username;
	}
	public String getLocation() {
		return location;
	}
	public void setLocation(String location) {
		this.location = location;
	}
	public String getAccountNumber() {
		return accountNumber;
	}
	public void setAccountNumber(String accountNumber) {
		this.accountNumber = accountNumber;
	}
	public String getPin() {
		return pin;
	}
	public void setPin(String pin) {
		this.pin = pin;
	}
	public double getBalance() {
		return balance;
	}
	public void setBalance(double balance) {
		this.balance = balance;
	} 
	

    
}



class ATM {
    public boolean authenticateUser(String accountNumber, String pin) {
    	
		return false;
        
    }

    public void withdraw(double amount) {
        // Validate withdrawal conditions
    }

    public void deposit(double amount) {
        // Validate deposit conditions
    }

    public double checkBalance() {
		return 0;
        // Return current balance
    }
}


class TransactionValidator {
    public boolean isValidAmount(double amount) {
        return amount >0 && amount % 100 == 0;
    }

    public boolean hasSufficientBalance(double balance, double amount) {
        return balance >= amount;
    }
}


class ATMSystem {
    public void logout() {
        // Clear session and return to login menu
    }

    public void exitSystem() {
        // Safely terminate the application
    }
}


class ConsoleColors {
    // ANSI color codes
//    public static final String RESET = "\u001B[0m";
//    public static final String RED = "\u001B[31m";
//    public static final String GREEN = "\u001B[32m";
//    public static final String YELLOW = "\u001B[33m";
//    public static final String BLUE = "\u001B[34m";

    public static void main(String[] args) {
//        System.out.println(GREEN + "Transaction successful!" + RESET);
//        System.out.println(RED + "Error: Insufficient funds!" + RESET);
//        System.out.println(YELLOW + "Warning: Invalid input!" + RESET);
//        System.out.println(BLUE + "Welcome to the ATM System!" + RESET);
    }
}






