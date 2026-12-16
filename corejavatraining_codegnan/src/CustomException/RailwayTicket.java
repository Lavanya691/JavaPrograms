package CustomException;

public class RailwayTicket {
	public static void bookingTicket(int seats,int AvailableSeats) throws InvalidSeatsException{
		if(seats>AvailableSeats) {
			throw new InvalidSeatsException("Seats are not available");
		}
		System.out.println("Booked your seat");
	}
	public static void main(String[] args) {
		int seats = 5;
		int AvailableSeats = 3;
		try {
		bookingTicket(seats,AvailableSeats);
	     }
		catch(InvalidSeatsException e) {
			System.out.println(e.getMessage());
		}
		System.out.println("Program Finished");
	}
}
class InvalidSeatsException extends Exception{
	public InvalidSeatsException(String msg) {
		super(msg);
	}
}
