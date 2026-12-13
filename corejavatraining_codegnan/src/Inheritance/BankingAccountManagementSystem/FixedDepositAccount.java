package Inheritance.BankingAccountManagementSystem;


class BankAccount{
	int acc_num;
	String acc_holder_name;
	int acc_balance;
	double intrest;
	public BankAccount(int acc_num,String acc_holder_name,int acc_balance) {
		this.acc_num=acc_num;
		this.acc_holder_name=acc_holder_name;
		this.acc_balance = acc_balance;
	}

	public double calculateInterest() {
		return 0;
	}

	public void displayDetails() {
		System.out.println("Account Number : " + acc_num);
		System.out.println("Account Holder Name : " + acc_holder_name);
		System.out.println("Account Balance : " + acc_balance);
	}
}



class SavingsAccount extends BankAccount{
	int min_bal;	
      public SavingsAccount(int acc_num, String acc_holder_name,int acc_balance, int min_bal) {
    	         super(acc_num, acc_holder_name, acc_balance);
    	         this.min_bal = min_bal;
	}
      @Override
    public double calculateInterest() {   
    	    intrest =acc_balance*4.0/100;  
		   return intrest; 	
    }
      @Override
    public void displayDetails() {
		   super.displayDetails();
		   System.out.println("Minimum Balance is : " + min_bal);
			 System.out.println("Interest Amount : Rs." + intrest);

		}
}

class CurrentAccount extends BankAccount{
	int overdraft_limit;
	
	   public CurrentAccount(int acc_num, String acc_holder_name,int acc_balance, int overdraft_limit) {
    	         super(acc_num, acc_holder_name, acc_balance);
    	         this.overdraft_limit = overdraft_limit;	
       }
	   @Override
	   public double calculateInterest() {   
		   intrest =acc_balance*2.0/100;  
		   return intrest;
	    }
	   @Override
	   public void displayDetails() {
		   super.displayDetails();
		   System.out.println("Overdraft limit is : " + overdraft_limit);
			 System.out.println("Interest Amount : Rs." + intrest);		  
		}
}


public class FixedDepositAccount extends BankAccount{
    int deposit_duration;
    
    public FixedDepositAccount(int acc_num, String acc_holder_name,int acc_balance, int deposit_duration) {
    	super(acc_num, acc_holder_name, acc_balance);
    	this.deposit_duration=deposit_duration;
	}
    
    public double calculateInterest() {   
    	    intrest =acc_balance*7.0/100;  
		   return intrest;
   		   	
     }
    public void displayDetails() {
		   super.displayDetails();
		   System.out.println("Deposit Duration is : " + deposit_duration);
			 System.out.println("Interest Amount : Rs." + intrest);

		}

      
    
	public static void main(String[] args) {
		BankAccount[] accounts = new BankAccount[3];
	
		accounts[0] = new SavingsAccount(1001,"Lavanya",	50000,5000);
		accounts[1] = new CurrentAccount(1002,"Priya",80000,20000);
		accounts[2] = new FixedDepositAccount(1003,"Rahul",100000,12);
		
		for(int i = 0;i<accounts.length;i++) {
			System.out.println("\n----- Account Details -----");
			accounts[i].calculateInterest();
			accounts[i].displayDetails();
			
		}

		
	}

}

