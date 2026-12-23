package CustomException.Practice;

import java.util.Scanner;

class InvalidPinException extends RuntimeException{
	InvalidPinException(String msg){
		super(msg);
	}
}

public class ATM_Pin_Validation {
	static int correctPin = 1234;
	public static void checkPin(int pin) {
		if(pin<1000 ||pin>9999) {
			throw new InvalidPinException("Pin must contains exactly 4 digits");
		}
		if (pin != correctPin) {
            throw new InvalidPinException("Incorrect PIN");
        }

        System.out.println("Login Successful");
    }
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
        int attempts = 0;
        while (attempts < 4) {
            System.out.print("Enter PIN: ");
            int pin = sc.nextInt();
            try {
                checkPin(pin);
                break;
            }
            catch (InvalidPinException e) {
                attempts++;
                System.out.println(e.getMessage());
            }
        }
        if (attempts == 3) {
            System.out.println("Card Blocked");
        }
        System.out.println("Program Finished");
	}
		
	}

