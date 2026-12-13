package Abstraction.CloudStoragePlatform;

public  abstract class CloudStorage {
	private String  accname;
	private double totalstorage;
	private double usedstorage;
	private String userdetails;
	
	
	public CloudStorage(String accname, double totalstorage, double usedstorage, String userdetails) {
		if(totalstorage <=0 || usedstorage<0 || usedstorage > totalstorage) {
			System.out.println("Invalid storage capacity");
		}
		this.accname = accname;
		this.totalstorage = totalstorage;
		this.usedstorage = usedstorage;
		this.userdetails = userdetails;
	}


	public String getAccname() {
		return accname;
	}


	public double getStoragecapacity() {
		return totalstorage;
	}


	public double getUsedstorage() {
		return usedstorage;
	}


	public String getUserdetails() {
		return userdetails;
	}
	
	public void upload(double FileSize) {
		if(FileSize <= calculateAvailableStorage()) {
			usedstorage +=FileSize;
			System.out.println(FileSize + "GB File Uploaded Successfully");
		}else {
			System.out.println("Not Enough Storage");
		}
	}
	
	public void downloading(String Filename) {
		System.out.println(Filename + "Downloaded Successfully");
	}
	
	public void display() {
		System.out.println("Account Name      : " + accname);
        System.out.println("User Name         : " + userdetails);
        System.out.println("Total Storage     : " + totalstorage + " GB");
        System.out.println("Used Storage      : " + usedstorage + " GB");
        System.out.println("Available Storage : " + calculateAvailableStorage() + " GB");
	}
	

	public abstract double calculateAvailableStorage();
	public abstract void syncFiles();
	public abstract void backupFiles();
}


class GoogleDrive extends CloudStorage{

	public GoogleDrive(String accname, double totalstorage, double usedstorage, String userdetails) {
		super(accname, totalstorage, usedstorage, userdetails);
	}

	@Override
	public double calculateAvailableStorage() {
		
		return getStoragecapacity() - getUsedstorage();
	}
	
	@Override
	public void syncFiles() {
		 System.out.println("Google Drive: Files synchronized using Google Sync");
		
	}

	@Override
	public void backupFiles() {
		System.out.println("Google Drive: Automatic backup enabled");
		
	}
}


class DropBox extends CloudStorage{

	public DropBox(String accname, double totalstorage, double usedstorage, String userdetails) {
		super(accname, totalstorage, usedstorage, userdetails);
	}

	@Override
	public double calculateAvailableStorage() {
		return getStoragecapacity() - getUsedstorage();
	}

	@Override
	public void syncFiles() {
        System.out.println("Dropbox: Files synchronized using Dropbox Sync");
		
	}

	@Override
	public void backupFiles() {
        System.out.println("Dropbox: Version history backup enabled");
		
	}	
}

class OneDrive extends CloudStorage{

	public OneDrive(String accname, double totalstorage, double usedstorage, String userdetails) {
		super(accname, totalstorage, usedstorage, userdetails);
		// TODO Auto-generated constructor stub
	}

	@Override
	public double calculateAvailableStorage() {
		return getStoragecapacity() - getUsedstorage();
	}

	@Override
	public void syncFiles() {
        System.out.println("OneDrive: Files synchronized using Microsoft Sync");
		
	}

	@Override
	public void backupFiles() {
        System.out.println("OneDrive: Files backed up Using OneDrive BackUp");
		
	}	
}


