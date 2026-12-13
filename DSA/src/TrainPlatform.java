
public class TrainPlatform {
	
	public void allocatePlatform(int trainNum) {
		System.out.println( "Train Num is : " +trainNum);		
	}	
	public void allocatePlatform(int trainNum,int Coaches) {
		if(Coaches  >20) {			
			System.out.println("Allocate special long type platform");		
		}else {
			System.out.println("allocate normal platform  ");
		}
	}
	public void allocatePlatform(int trainNum,int Coaches,boolean isExpress) {
		System.out.println( "Train Num is : " +trainNum);
		System.out.println( "Number of coaches: " +Coaches);
		if(isExpress) {			
			System.out.println("Allocate special express platform");
		
		}else {
			System.out.println("allocate passenger platform...  ");
		}
	}
	public static void main(String[] args) {
		TrainPlatform t = new TrainPlatform();

		t.allocatePlatform(456711);
		System.out.println("------------------");
		t.allocatePlatform(4567,25);
		System.out.println("------------------");
		t.allocatePlatform(4567,5,true);
		System.out.println("------------------");
		t.allocatePlatform(4567,20,true);
		System.out.println("------------------");
		t.allocatePlatform(4567,25,true);
		System.out.println("------------------");
		t.allocatePlatform(4567,5,false);
		
	}
}
