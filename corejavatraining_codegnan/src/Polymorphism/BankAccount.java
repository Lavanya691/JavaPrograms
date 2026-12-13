package Polymorphism;

public class BankAccount {

    String name;
    String accountType;
    double deposit;

    BankAccount(String name) {
        this.name = name;
        accountType = "Savings";
        deposit = 0;
    }

    BankAccount(String name, String accountType) {
        this.name = name;
        this.accountType = accountType;
        deposit = 0;
    }

    BankAccount(String name, String accountType, double deposit) {
        this.name = name;
        this.accountType = accountType;
        this.deposit = deposit;
    }

    void display() {
        System.out.println("Customer Name: " + name);
        System.out.println("Account Type: " + accountType);
        System.out.println("Initial Deposit: " + deposit);
        System.out.println();
    }

    public static void main(String[] args) {
        BankAccount b1 = new BankAccount("Ravi");
        BankAccount b2 = new BankAccount("Kiran", "Current");
        BankAccount b3 = new BankAccount("Anil", "Savings", 10000);

        b1.display();
        b2.display();
        b3.display();
    }
}