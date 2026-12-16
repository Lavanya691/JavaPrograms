package CustomException;

public class StudentAttendanceValidation {
	public static void attendenceValidation(int attendence) throws InvalidAttendenceException{
		if(attendence<75) {
			throw new InvalidAttendenceException("Attendence is below 75%");
		}
		System.out.println("Attendence is valid");
	}

	public static void main(String[] args) {
		try {
		attendenceValidation(65);
		}
		catch(InvalidAttendenceException e) {
			System.out.println(e.getMessage());
		}
		System.out.println("Program finished");

	}

}

class InvalidAttendenceException extends Exception{
	
	public InvalidAttendenceException(String string) {
		// TODO Auto-generated constructor stub
		super(string);
	}

	
}
