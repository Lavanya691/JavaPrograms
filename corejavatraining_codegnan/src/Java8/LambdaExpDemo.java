package Java8;



//interface calculator{
//	void add(int a,int b);
//}
//
//public class LambdaExpDemo {
//	public static void main(String[] args) {
//		payment p1=()->{System.out.println("using ppay");} ;
//		payment p2=()->{System.out.println("using Gpay");} ;
//		
//		calculator c = (a,b) -> {System.out.println(a+b);};
//		
//	}
//}


//interface calculator{
//	int strlength(String s);
//}
//
//public class LambdaExpDemo {
//	public static void main(String[] args) {
//		
//		calculator c = (s) -> {return s.length();};
//		System.out.println(c.strlength("java"));
//		
//	}
//}


interface calculator{
    void add(int a,int b);
}

public class LambdaExpDemo {
           public static void main(String[] args) {
	       calculator c = (a,b) -> {System.out.println(a-b);};
	       c.add(20,10);
	
}
}


//interface student{
//      void marks(int marks);
//}
//
//public class LambdaExpDemo {
//public static void main(String[] args) {
//	
//	student c = (marks) -> {return ;};
//	System.out.println(c.strlength("java"));
//	
//}
//}
