package Inheritance;

class SuperDemo{
	
	int salary=60000;
	
	public void getSalary(int salary) {
		salary=40000;
		System.out.println("my parent local salary:"+salary);
		System.out.println("my global salary"+this.salary);
		this.m1();
		
	}
	public void m1() {
		System.out.println("I am parent m1 method");
	}
}


public class ThisMethod extends SuperDemo {
	
	 int salary=30000;
     public void getSalary(int salary) {
    	 
    	 salary=10000;
    	 System.out.println("My local salary :"+salary);
    	 System.out.println("My Global salary :"+this.salary);
    	 System.out.println(this);
    	 this.m1();
    	 super.getSalary(50000);
    	
    	 
     }
     public void m1() {
    	 System.out.println("this is child method");
     }

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		ThisMethod obj=new ThisMethod();
		obj.getSalary(40000);
	    
		

	}

}