package InherPolyEncapTasks.ATMSOFTWARESYSTEMS;

class AdminLogin {
	
	static Account accs[] = new Account[100];
	static int index = 0;
	
	private static final String ADMIN_PIN = "1234";
    
    public boolean login(String enteredPin) {
        return ADMIN_PIN.equals(enteredPin);
    }
    public void addAccounts(Account acc) {
        // Logic to add all user accounts
    }

    public void deleteAccount(int  accountNumber) {
        // Logic to remove an account
    }
    public void viewAllAccounts() {
        // Logic to display all user accounts
    }

}
