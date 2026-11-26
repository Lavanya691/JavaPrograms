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
			System.out.println("2 parameter constructor");
			this.a=a;
			this.b=b;
		}
		public void add(int a,int b)
		{
			System.out.println("2 Parameter Method");
			System.out.println(a+b);
		}
		public void add(int a,double b)
		{
			System.out.println("2 different parameter");
			System.out.println(a+b);
		}
		public void add(int a,int b,int c)
		{
			System.out.println("3 parameter output");
			System.out.println(a+b+c);
		}
		

	}

