package Polymorphism;

public class Calculator {
		int a;
		int b;
		public Calculator()
		{
			System.out.println("Calculator Open");
		}
		public Calculator(int a,int b)
		{
			this.a=a;
			this.b=b;
		}
		
		//same method but different	type of parameters
		public void add(int a,int b)
		{
			System.out.println("Sum of two int : " + (a+b));
			
		}
		public void add(float a,float b)
		{
			System.out.println("Sum of two float : " + (a+b));
		}
		
		//same method order of parameters of parameters
		public void add(int a,double b)
		{
			System.out.println("Sum of int,double : " + (a+b));
		}
		
		public void add(double a,int b)
		{
			System.out.println("Sum of double,int : " + (a+b));
			System.out.println(a+b);
		}
		
		//same method but no.of parameter s are different
		public void add(int a,int b,int c)
		{
			System.out.println("Sum of three int : " + (a+b+c));
		}
		
		
		
	public static void main(String[] args) {
		Calculator c = new Calculator();
		c.add(44,77);
	}
		

	}

