package Encpsulation;

public class BankAccount {
		private int bal=1000;
		int am;
		

		public int getBal() {
			return bal;
		}


		public void setBal(int bal) {
			if(bal>0) {
			this.bal = bal;
			}
		}
		
		public void withdraw(int am) {
			if(bal>=am) {
			    bal=bal-am;
			    setBal(bal);
			    System.out.println("SUccessfull");
			}else {
				System.out.println("Insufficient amount");
			}		
			
		}

	}
