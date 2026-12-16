package CustomException;

public class PassLength {
	public static void checkPassword(String password) throws InvalidPasswordException{
		if(password.length()<8) {
			throw new InvalidPasswordException("password must contain atleast 8 characters");
		}
		System.out.println("Password is valid");
	}
	public static void main(String[] args) {
		String pass = "java@12345";
		try {
			checkPassword(pass);
		}
		catch(InvalidPasswordException e) {
			System.out.println(e.getMessage());
		}
		System.out.println("Program finished");
	}
	
}
class InvalidPasswordException extends Exception {

    InvalidPasswordException(String message) {
        super(message);
    }
}
