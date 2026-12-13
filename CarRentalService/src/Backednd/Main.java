package Backednd;

import java.util.Scanner;

public class Main {
	public static void main(String[] args) {
//		Car normal = new Car(201, "Maruti Swift", 1800);
//        Car luxury = new Car(202, "BMW", 5000);
//        Car sports = new SportsCar(203, "Porsche", 8000);
//
//        Customer cus = new Customer(11, "Arjun", "9876543210");
//		
//        try {
//            Rental rent1 = new Rental(301, normal, cus, 3);
//            Rental rent2 = new Rental(302, luxury, cus, 4);
//            Rental rent3 = new Rental(303, sports, cus, 2);
//
//            rent1.displayRentalDetails();
////            rent2.displayRentalDetails();
////            rent3.displayRentalDetails();
//        }
//        catch (IllegalArgumentException e) {
//            System.out.println(e.getMessage());
//        }
		
		
		Scanner sc = new Scanner(System.in);
		String again = "yes";
		do {

		    System.out.println("\n========== CAR RENTAL APPLICATION ==========");
		    System.out.println("1. Maruti Swift");
		    System.out.println("2. BMW");
		    System.out.println("3. Porsche");

		    System.out.print("Enter your choice: ");
		    int choice = sc.nextInt();
		    Car car = null;
		    switch(choice) {
		        case 1:
		            car = new Car(201, "Maruti Swift", 1800);
		            break;
		        case 2:
		            car = new LuxuryCar(202, "BMW", 5000);
		            break;
		        case 3:
		            car = new SportsCar(203, "Porsche", 8000);
		            break;
		        default:
		            System.out.println("Invalid choice!");
		            continue;
		    }
		    System.out.print("Enter rental days: ");
		    int days = sc.nextInt();		    																																			
		    Customer cus = new Customer(11, "Arjun", "9876543210");
		    try {
		        Rental rent = new Rental(car, cus, days);
		        rent.displayRentalDetails();
		    }
		    catch(IllegalArgumentException e) {
		        System.out.println(e.getMessage());
		    }
		    System.out.print("\nDo you want to rent another car? (yes/no): ");
		    again = sc.next();
		} while(again.equalsIgnoreCase("yes"));
		     System.out.println("Thank you for using our Car Rental Application!");
		     System.out.println("We hope to serve you again. Have a great day!");

		sc.close();
		}
	}

