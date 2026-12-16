package CustomException;

public class ATMCard {
	public static void cardExpiry(int expireyear,int currentyear,int expiremonth,int currentmonth) throws InvalidCardExpire{
		if(expireyear<currentyear ||(expireyear == currentyear && expiremonth < currentmonth)) {
		throw new InvalidCardExpire("Atm card is expired");
		}
		System.out.println("Card Inserted");
	}
	public static void main(String[] args) {
		int expireyear = 2025;
		int currentyear=2026;
		
		int expiremonth=8;
		int currentmonth=12;
		try {
		cardExpiry(expireyear,currentyear, expiremonth, currentmonth);
	    }
		catch(InvalidCardExpire e) {
			System.out.println(e.getMessage());
		}
		System.out.println("Program finished");
	}
		
}

class InvalidCardExpire  extends RuntimeException{
	InvalidCardExpire(String msg){
		super(msg);
	}
}
