package Polymorphism;

public class MoveiTicketMain {

	public static void main(String[] args) {
		MoveiTicket m1 = new MoveiTicket();
		m1.bookTickets(3);
		m1.bookTickets(3,true);
		m1.bookTickets(3,true,10.0);
		
		m1.bookTickets(3);
		m1.bookTickets(3,false);
		m1.bookTickets(3,false,10.0);
		
	}
}
