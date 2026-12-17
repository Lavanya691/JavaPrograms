package CustomException.Practice;

public class BankWithdrawalSystem {

}




class InsufficientBalException extends RuntimeException{

	public InsufficientBalException(String msg) {
		super(msg);
	}
	
}