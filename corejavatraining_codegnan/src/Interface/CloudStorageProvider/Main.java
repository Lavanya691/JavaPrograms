package Interface.CloudStorageProvider;

public class Main {
	public static void main(String[] args) {
	Storage s1 = new AWSS3();
	Storage s2 = new  Google();
	Storage s3 = new CloudStorage();
	Storage s4 = new AzureBlobStorage();
	
	s1.storage();
	s2.storage();
	s3.storage();
	s4.storage();
	}
}
