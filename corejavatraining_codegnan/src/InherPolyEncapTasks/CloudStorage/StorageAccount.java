package InherPolyEncapTasks.CloudStorage;

public class StorageAccount {
	private int id ;
	private String name;
	private String mail;
	private int totalStorage;
	private int usedStorage;
	
	
	public StorageAccount(int id,String name,String mail,int totalStorage,int usedStorage) {
		this.id= id;
		this.name=name;
		this.mail=mail;
		if(totalStorage>0 ) {
			this.totalStorage = totalStorage;
		}else{
			System.out.println("Invalid Total Storage");
		}
		
		if(usedStorage>=0 && usedStorage<=this.totalStorage) {
		      this.usedStorage=usedStorage;
		}else {
			System.out.println("Invalid Used Storage");
		}
	}
	public int getid() {
		return id;
	}
	public void setid(int id) {
		this.id = id;
	}
	public String  getname() {
		return name;
	}
	public void setname(String name) {
		this.name = name;
	}
	public String getmail() {
		return mail;
	}
	public void setmail(String mail) {
		this.mail=mail;
	}
	public int gettotalStorage() {
		return totalStorage;	
	}
	
	public void setTotalStorage(int totalStorage) {
        if (totalStorage >= usedStorage && totalStorage > 0) {
            this.totalStorage = totalStorage;
            System.out.println("Total storage updated successfully");
        } else {
            System.out.println("Invalid total storage!");
        }
    }
	
	public int getusedStorage() {
		return usedStorage;
	}
	public void setUsedStorage(int usedStorage) {
        if (usedStorage >= 0 && usedStorage <= totalStorage) {
            this.usedStorage = usedStorage;
            System.out.println("Used storage updated successfully");
        } else {
            System.out.println("Invalid used storage!");
        }
    }
	
	
	//methods
	
	public void calculateStorageLimit() {
        System.out.println("Storage Limit: " + totalStorage + " GB");
    }
	public int getAvailableStorage() {
		return totalStorage-usedStorage;	
	}
	
	public int uploadLimit() {
		return 0;
	}	
	public int subscription() {
		return 0;
	}
	
	public void display() {
		System.out.println("User Id : " +id);
		System.out.println("User name : " +name);
		System.out.println("mail : " +mail);
		System.out.println("Total Storage : " +totalStorage);
		System.out.println("Used Storage : " +usedStorage);
		System.out.println("Available Storage : " + getAvailableStorage()+"GB");
        //System.out.println("Storage Limit : " +calculateStorageLimit()+"GB");
		System.out.println("Upload Limit : " + uploadLimit()+"GB");
		System.out.println("Monthly Charge : " + "Rs." +subscription());
	}

}
class FreeAccount extends StorageAccount{
	public  FreeAccount (int id,String name,String mail,int totalStorage,int usedStorage ) {
		super(id,name,mail,totalStorage,usedStorage);
		
	}
	@Override
	public void calculateStorageLimit() {
		System.out.println("Account Type : Free Account");
        System.out.println("Storage Limit : 15 GB");
	}
	@Override
	public int uploadLimit() {
		return 2;
	}
	@Override	
	public int subscription() {
		return 0;
	}	
}
class PremiumAccount extends StorageAccount{
	public  PremiumAccount (int id,String name,String mail,int totalStorage,int usedStorage) {
		super(id,name,mail,totalStorage,usedStorage);
		
	}
	@Override
	public void calculateStorageLimit() {
		System.out.println("Account Type : Free Account");
        System.out.println("Storage Limit : 100 GB");
	}	
	@Override	
	public int uploadLimit() {
		return 20;
	}
	@Override	
	public int subscription() {
		return 199;
	}	
}
class BusinessAccount extends StorageAccount{
	public  BusinessAccount (int id,String name,String mail,int totalStorage,int usedStorage) {
		super(id,name,mail,totalStorage,usedStorage);
		
	}
	@Override
	public void calculateStorageLimit() {
		System.out.println("Account Type : Free Account");
        System.out.println("Storage Limit : 1000 GB");
	}	
	@Override	
	public int uploadLimit() {
		return 5;
	}
	@Override	
	public int subscription() {
		return 999;
	}	
}

