package Methods;

public class OttSubs {

	int User_Id;
	String User_Name;
	String Platform_Name;
	String Subscription_Plan;
	double Monthly_Price;
	int Number_of_Months;

	double subscription_amount;
	double discount;
	double gst;
	double final_amount;
	
	public OttSubs(int Uid,String Uname,String Pname,String Splan,
			double price,int Months){
		User_Id = Uid;
		User_Name= Uname;
		Platform_Name = Pname;
		Subscription_Plan = Splan;
		Monthly_Price = price;
		Number_of_Months = Months;
	}
	public double SubscriptionAmount() {
		subscription_amount = Monthly_Price * Number_of_Months;
		return subscription_amount;
	}
    
    //promotional discount
    public double promotionalDiscount() {
    	if(Number_of_Months == 12) {
    		discount = subscription_amount *20 /100;
    	}else {
    		discount =0;
    	}
		return discount;   	
    }
    public double gst() {
    	 double amountAfterDiscount = subscription_amount - discount;
    	 gst = amountAfterDiscount*18/100;    	
    	 return gst;
    }
    public double FinalAmount() {
    	final_amount = subscription_amount - discount + gst;
    	return final_amount;
    }
	public void display() {
		System.out.println("User ID : " +User_Id);
		System.out.println("User Name : " +User_Name);
		System.out.println("Platform Name: " +Platform_Name);		
		System.out.println("Subscription Plan : " +Subscription_Plan);
		System.out.println("Monthly Price : " +Monthly_Price+"/-");
		System.out.println("Number of Months : " +Number_of_Months);
		
		System.out.println("\n***********************************\n");		
		System.out.println("Subscription Amount is : " +SubscriptionAmount()+"/-");
		System.out.println("Promotional Discount  is : " +promotionalDiscount()+"/-");
		System.out.printf("Gst is: %.2f/- %n", gst());
		System.out.printf("Final Amount is: %.2f/- %n", FinalAmount());
		System.out.println(" ");
	
	 }

	public static void main(String[] args) {
		OttSubs s1 = new OttSubs(101, "Lavanya", "Netflix", "Mobile Plan", 149, 12);

		OttSubs s2 = new OttSubs(102, "Sam", "Prime Video", "Monthly Plan", 299, 6);

		OttSubs s3 = new OttSubs(103, "Raj", "Hotstar", "Premium Plan", 499, 12);
		
		System.out.println("============== User 1  Subscription Details =============");
		s1.display();
		System.out.println("============== User 2 Subscription Details =============");
		s2.display();
		System.out.println("============== User 3 Subscription Details =============");
		s3.display();

	}

}





/*
 ============== User 1  Subscription Details =============
User ID : 101
User Name : Lavanya
Platform Name: Netflix
Subscription Plan : Mobile Plan
Monthly Price : 149.0/-
Number of Months : 12

***********************************

Subscription Amount is : 1788.0/-
Promotional Discount  is : 357.6/-
Gst is: 257.47/- 
Final Amount is: 1687.87/- 
 
============== User 2 Subscription Details =============
User ID : 102
User Name : Sam
Platform Name: Prime Video
Subscription Plan : Monthly Plan
Monthly Price : 299.0/-
Number of Months : 6

***********************************

Subscription Amount is : 1794.0/-
Promotional Discount  is : 0.0/-
Gst is: 322.92/- 
Final Amount is: 2116.92/- 
 
============== User 3 Subscription Details =============
User ID : 103
User Name : Raj
Platform Name: Hotstar
Subscription Plan : Premium Plan
Monthly Price : 499.0/-
Number of Months : 12

***********************************

Subscription Amount is : 5988.0/-
Promotional Discount  is : 1197.6/-
Gst is: 862.27/- 
Final Amount is: 5652.67/- 
 */
