package InherPolyEncapTasks.CloudStorage;

public class MainStorage {

	    public static void main(String[] args) {

	        StorageAccount account = new FreeAccount(101, "Lavanya",
	        		   "lavanya@gmail.com", 15, 5);
	        System.out.println("----- Free Account Details -----");
	        account.display();
	        System.out.println();

	        
	        StorageAccount account1 = new PremiumAccount(102, "Priya",
	                "priya@gmail.com", 100, 30);
	        System.out.println("----- Premium Account Details -----");
	        account1.display();

	        System.out.println();

	        // Business Account
	        StorageAccount account2 = new BusinessAccount(103, "Rahul",
	                "rahul@gmail.com", 1000, 250);

	        System.out.println("----- Business Account Details -----");
	        account2.display();

	        System.out.println();

	        // Encapsulation demonstration
	        System.out.println("----- Storage Update -----");

	        account2.setUsedStorage(300);
	        account2.setUsedStorage(1500);

	        System.out.println("Updated Used Storage : "
	                + account2.getusedStorage() + " GB");
	    }
	}
