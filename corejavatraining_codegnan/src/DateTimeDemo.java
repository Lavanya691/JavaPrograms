import java.text.DateFormat;
import java.util.Date;

public class DateTimeDemo {
	 public static void main(String[] args) {		 	 
	      Date d = new Date();
	      
//Instant time and date	      
	      System.out.println("Instant Date : " + d); // Wed Dec 02 21:50:50 IST 2026
	    
		 
//DateFormat Class
	      
	      
		 //since it is a abstract cls we cant create objects 
	      
	      
		 DateFormat d1 = DateFormat.getDateInstance();
		 System.out.println("Date Format : " +d1.format(d)); //Dec 2, 2026
		 
		 DateFormat d2 = DateFormat.getDateInstance(DateFormat.SHORT);
		 System.out.println( "Short format : " +d2.format(d));
		 
		 DateFormat d3 = DateFormat.getDateInstance(DateFormat.MEDIUM);
		 System.out.println("Medium format : "+d3.format(d));
		 
		 DateFormat d4 = DateFormat.getDateInstance(DateFormat.LONG);
		 System.out.println("Long format : "+d4.format(d));
		 
		 DateFormat d5 = DateFormat.getDateInstance(DateFormat.FULL);
		 System.out.println("Full format : "+d5.format(d));
		
		 
	 }
	 
	 
	 
}
