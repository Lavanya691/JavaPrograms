package WrapperClass;

public class AutoboxingDemo {
	public static void main(String[] args) {
//		Integer a = 100;
//		Integer b = 100;		
//		System.out.println(a==b);
		
//		int a = 100;
//		Integer b = a;	
//		Integer c=Integer.valueOf(a);
//		System.out.println(a+" "+b+" "+ c);

		
	//str to int ---------> Integer.valueOf()
//		String s = "290";
//		Integer i=Integer.valueOf(s);
//		System.out.println(i);
//		
//		String s1 = "290sdfgh";
//		Integer i1=Integer.valueOf(s1);
//		System.out.println(i1); //.NumberFormatException
		
		
	//int to str----------> toString(),String.valueOf()
//		Integer j = 30;
//		String s1 = j.toString();
//		String s2 = String.valueOf(j);
//		System.out.println(s1);
//		System.out.println(s2);
		
		Integer i = 900;
		Integer j = i;
		System.out.println(i==j);//true
		i=i+100;
		System.out.println(i==j);//false
		
	}
}
