package Interface.PaymentGateWay;

public class Main {
     public static void main(String[] args) {
    	 Payment p1 = new CredictCard();
    	 Payment p2 = new UPI();
    	 Payment p3 = new NetBanking();
    	 Payment p4 = new PayPal();
    	 
    	 p1.pay(2000);
    	 p2.pay(3000);
    	 p3.pay(4000);
    	 p4.pay(5000);
    	 
}
}
