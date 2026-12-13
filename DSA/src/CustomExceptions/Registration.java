package CustomExceptions;
class InvalidAgeException extends Exception{
	public InvalidAgeException(String msg) {
		super(msg);
	}
}

class StudentService{
	
	public void validateAge(int age) throws InvalidAgeException {
		if(age<18) {
			throw new InvalidAgeException("you are not eligible for registartion");
		}
		else {
			System.out.println("Registration completed successfully");
		}
	}
}
public class Registration {
	
	public static void main(String[] args) {
		
		StudentService service = new StudentService();
		try {
			service.validateAge(12);
		}catch(InvalidAgeException e)
		{
			System.out.println("Registration failed "+e.getMessage());
		}
		System.out.println("welcome again ....");
	}
	
	

}