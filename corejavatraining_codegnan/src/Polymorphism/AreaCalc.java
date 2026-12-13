package Polymorphism;

import Encpsulation.BankAcc.main;

public class AreaCalc {
	int side;
	int length;
	int breadth;
	double radius;
//	public AreaCalc(int side, int length, int breadth, double radius) {
//		super();
//		this.side = side;
//		this.length = length;
//		this.breadth = breadth;
//		this.radius = radius;
//	}
	
	public int area(int side) {
		int square = side*side;
		return square;
	}
	
	public int area(int length,int breadth) {
		int rectangle = length*breadth;
		return rectangle;
	}
	
	public double area(double radius) {
		double circle = 3.14*radius*radius;
		return circle;
	}
	
	public void display() {
		System.out.println("Area of Square : " + area(5) );
		System.out.println("Area of Rectangle : " + area(5,4) );
		System.out.println("Area of Circle : " + area(4.0) );
	}
	
	public static void main(String[] args) {
		AreaCalc a = new AreaCalc();
		a.display();
	}
	
}
