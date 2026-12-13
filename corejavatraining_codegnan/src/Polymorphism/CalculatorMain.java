package Polymorphism;

public class CalculatorMain {

	public static void main(String[] args) {
		Calculator cal1 = new Calculator();  //Calculator Open
		cal1.add(20,30);    //2 Parameter Method
		                    //50
		
		cal1.add(20,30.0);  //2 different parameter
		                    //50.0
		
		cal1.add(20,30,90);  // 3 parameter output
		                     //140
		
		//cal1.add(20);    //error

	}

}
