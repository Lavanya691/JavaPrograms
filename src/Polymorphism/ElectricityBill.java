package Polymorphism;
public class ElectricityBill {
	void calculateBill(int units) {
        double bill = units * 8;
        System.out.println("Total Bill: Rs." + bill);
    }

    void calculateBill(int units, double serviceCharge) {
        double bill = units * 8;
        bill = bill + serviceCharge;
        System.out.println("Final Bill: Rs." + bill);
    }

    void calculateBill(int units, double serviceCharge, double tax) {
        double bill = units * 8;
        bill = bill + serviceCharge;
        double finalBill = bill + (bill * tax / 100);
        System.out.println("Final Bill with Tax: Rs." + finalBill);
    }

    public static void main(String[] args) {
        ElectricityBill e = new ElectricityBill();

        e.calculateBill(100);
        e.calculateBill(100, 50);
        e.calculateBill(100, 50, 10);
    }
}
