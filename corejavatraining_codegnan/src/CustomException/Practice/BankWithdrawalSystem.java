package CustomException.Practice;

public class BankWithdrawalSystem {
	public static void withdraw(int amt,int balance) throws InsufficientBalException{
		if(amt<=0) {
			throw new IllegalArgumentException("Amount should Greater than 0");
		}
		else if(amt>balance){
			throw new InsufficientBalException("Insuffient balance");			
		}else {
			System.out.println("Available Balance : "+balance + "\nWithdraw Amount : " +amt + "\nRemmaing balance: " +(balance-amt));
		}
	}

   public static void main(String[] args) {
	int balance = 2000;
	int amt = 200;
	try {
		withdraw(amt,balance);
	}catch(InsufficientBalException e) {
		System.out.println(e.getMessage());
	}
}


}

class InsufficientBalException extends RuntimeException{

	public InsufficientBalException(String msg) {
		super(msg);
	}
	
}
