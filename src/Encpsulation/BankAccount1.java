package Encpsulation;

public class BankAccount1 {

		
		static BankAcount1 acc[]=new BankAcount1[6];
		static int index=0;

		public static void main(String[] args) {
			// TODO Auto-generated method stub
			
			BankAcount1 obj=new BankAcount1("ram",1234,-100);
			BankAcount1 obj2=new BankAcount1("sam",2345,10000);
			
			acc[index++]=obj;
			acc[index++]=obj2;
			
			for(int i=0;i<index;i++) {
				System.out.println(acc[i].getName());
				System.out.println(acc[i].getaccno());
				System.out.println(acc[i].getBal());
			}

		}

	}
