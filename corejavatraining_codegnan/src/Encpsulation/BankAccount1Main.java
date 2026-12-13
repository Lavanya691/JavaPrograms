package Encpsulation;

import Methods.BankAcc;

public class BankAccount1Main{
	
	static BankAcc acc[]=new BankAcc[6];
	static int index=0;

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		BankAcc obj=new BankAcc("ram",1234,-100);
		BankAcc obj2=new BankAcc("sam",2345,10000);
		
		acc[index++]=obj;
		acc[index++]=obj2;
		
		for(int i=0;i<index;i++) {
			System.out.println(acc[i].getName());
			System.out.println(acc[i].getaccno());
			System.out.println(acc[i].getBal());
		}

	}

}
