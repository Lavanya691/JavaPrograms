package Polymorphism;

public class Recharge {

    String mobile;
    double amount;
    String provider;

    Recharge(String mobile) {
        this.mobile = mobile;
        amount = 0;
        provider = "Not Available";
    }

    Recharge(String mobile, double amount) {
        this.mobile = mobile;
        this.amount = amount;
        provider = "Not Available";
    }

    Recharge(String mobile, double amount, String provider) {
        this.mobile = mobile;
        this.amount = amount;
        this.provider = provider;
    }

    void recharge() {
        System.out.println("Recharge Amount: Rs." + amount);
        System.out.println("Validity: 28 Days");
    }

    void recharge(int validity) {
        System.out.println("Recharge Amount: Rs." + amount);
        System.out.println("Validity: " + validity + " Days");
    }

    void recharge(int validity, double cashback) {
        double finalAmount = amount - cashback;

        System.out.println("Recharge Amount: Rs." + amount);
        System.out.println("Validity: " + validity + " Days");
        System.out.println("Cashback: Rs." + cashback);
        System.out.println("Effective Amount: Rs." + finalAmount);
    }

    void displayRechargeDetails() {
        System.out.println("Mobile Number: " + mobile);
        System.out.println("Amount: Rs." + amount);
        System.out.println("Provider: " + provider);
    }

    public static void main(String[] args) {
        Recharge r1 = new Recharge("9876543210");
        Recharge r2 = new Recharge("9876501234", 299);
        Recharge r3 = new Recharge("9876512345", 599, "Jio");

        r1.displayRechargeDetails();
        r1.recharge();

        System.out.println();

        r2.displayRechargeDetails();
        r2.recharge(56);

        System.out.println();

        r3.displayRechargeDetails();
        r3.recharge(84, 50);
    }

}