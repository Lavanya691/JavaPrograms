package pack1;

public class Parent {
	
	
	public void m1() {
		System.out.println("I am parent method m1");
	}
	
}

class child{
	
	public void m2() {
		System.out.println("I am child method m2");
	}
	
	public static void main(String[] args) {
		//Parent emp = new Parent();
		child ch = new child();
		ch.m2();
		
	}

}

