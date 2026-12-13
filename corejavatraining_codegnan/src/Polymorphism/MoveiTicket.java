package Polymorphism;

public class MoveiTicket {

	int tickets;
	int price;
	double totalAmount;
	public void bookTickets(int tickets) {
		totalAmount = tickets*200;
	}
	public void bookTickets(int tickets, boolean isPremium) {
		if(isPremium =true) {
			System.out.println("Ticket price is 350");
		}else {
			System.out.println("Ticket price is 200");
		}
	}
	public void bookTickets(int tickets, boolean isPremium, double discount) {
		if(isPremium) {
			double discountgot = (totalAmount*discount)/100;
			double FinalAmount = totalAmount-discountgot;
			System.out.println(FinalAmount);
		}else {
			totalAmount = tickets*200;
			System.out.println(totalAmount);
		}
		
	}
}
