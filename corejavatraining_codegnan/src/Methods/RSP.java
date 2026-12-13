package Methods;

import java.util.Random;
import java.util.Scanner;

public class RSP {
	static int cs;
	static int us;
	static int tie;
	static Scanner sc =new Scanner(System.in);
	
	public static void gameStart() {
		Random rd = new Random();
		String arr[] = {"r" , "s" , "p"};
		
		//USER INPUT 
		System.out.print("Enter User Input ");
		int usi = sc.nextInt();
		if(usi<0 || usi>2) {
			System.out.println("INVALID USER INPUT 4");
			return;
		}
		String usc = arr[usi];
		System.out.println("User Choice is : " + usc);
		
         //COMPUTER INPUT 
		int cmi = rd.nextInt(3);
		String cmc = arr[cmi];
		System.out.println("Computer Choice is : " +cmc);
		
		//game Logic
		if(usc.equals(cmc)) {
			System.out.println("Game is Tie");
			tie++;
		}else if(usc.equals("s")&& cmc.equals("p") || usc.equals("p")&&cmc.equals("r") || usc.equals("r")&&cmc.equals("s")){
			System.out.println("USERE WIN");
			us++;
		}else {
			System.out.println("COMPUTER WINS");
			cs++;
		}
	}
	
	public static void score() {
		System.out.println("Computer Score : " + cs);
		System.out.println("User Score : " +us);
		System.out.println("Tie : " +tie);
	}

	public static void main(String[] args) {
	
		boolean start = true;
		while(start) {
			System.out.println("1.Start Game  \n2.Check Score \n3.Exit");
		System.out.print("\nEnter Choice : ");
		int choice = sc.nextInt();
		
		switch(choice) {
		case 1:gameStart();
		       break;
		case 2:score();
		       break;
		case 3:
			System.out.println("Come Again And Play");
			return;
		default:
			System.out.println("Invalid Choice!!!!!! \nPlease Choose The Valid Choice ");
		  }	
		}
	}
}
