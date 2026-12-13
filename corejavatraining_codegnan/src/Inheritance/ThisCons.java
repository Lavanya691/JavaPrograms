package Inheritance;

class ParentCons{
   public ParentCons() {
	   this(39);
	System.out.println("Parent default con : 1");
    }
   public ParentCons(int age) {
	   this.m1();
	   System.out.println("Parent age is 2: "+age);
   }
   public void m1() {
	   System.out.println("This is parent m1 method : 3");
   }
}

public class ThisCons extends ParentCons{
	public ThisCons() {
		super();
		//this(34);
		System.out.println("I am def con of child : 4 ");
	}
	public ThisCons(int age) {
		this.m1();
		System.out.println("Child Param com : 5" + age);
	}
	public void m1() {
		System.out.println("I am child of m1: 6");
	}
	public static void main(String[] args) {
		ThisCons obj = new ThisCons();
	}
}


