package java8;

import java.util.Date;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

public class PredefinedFuns {
	public static void main(String[] args) {
		
		Predicate<Integer> p = n->n%2==0;
		System.out.println(p.test(35));
		System.out.println(p.test(30));
		System.out.println(p.test(32));
		
		String [] names = {"Sundhar","Pooja","Ranjith","Lavanya"};
		
		Predicate<String> p1 = name->name.length()>8;
		for(String str:names) {
			if(p1.test(str)) {
				System.out.println(str);
			}
		}
		
		//and,or,negete
		Predicate<Integer> p2 = n->n>10;
		Predicate<Integer> p3 = n->n%2==0;
		System.out.println(p2.and(p3).test(20));
		System.out.println(p2.or(p3).test(2));
		System.out.println(p2.negate().test(2));
		
		
		//Function:input,output------->produce result
		Function<Integer,Integer> f1 = val->val*val;
		System.out.println(f1.apply(2));
		System.out.println(f1.apply(22));
		System.out.println(f1.apply(24));
		
		
		//String---->Integer
		Function<String,Integer> f2 = st->st.length();
		System.out.println(f2.apply("Keerthi"));
		System.out.println(f2.apply("Raju"));
		System.out.println(f2.apply("Suresh"));
		
		
		Function<String,Integer> f3 =r->Integer.parseInt(r);
		System.out.println(f3.apply("890"));
		System.out.println(f3.apply("123"));
		
		//String-----String
		
		Function<String,String> f4 = sr->sr.toUpperCase();
		System.out.println(f4.apply("sleeping"));
		System.out.println(f4.apply("chatting"));
		
		
		//consumer----------->not returns anything
		Consumer<String> c1 = c->System.out.println(c);
		c1.accept("Wlecome");
		c1.accept("India");
		
		Consumer<String> c2 = emp->System.out.println("name : " +emp);
		c1.accept("Sundhar");
		c1.accept("Pooja");
		
		
		
		
		//Supplier ------>not ---producer res ------passing objects
		Supplier<Date> s1 = ()->new Date();
		System.out.println(s1.get());
		
		//OTP
		Supplier<String> s2 =()->{
			String otp = " ";
			for(int i=0;i<6;i++) {
				otp = otp+(int)(Math.random()*10);
			}
			return otp;
		};
		System.out.println(s2.get());
	}
}
