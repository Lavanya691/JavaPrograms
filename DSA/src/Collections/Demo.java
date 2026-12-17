package Collections;

import java.util.Vector;

public class Demo {

	public static void main(String[] args){
		// TODO Auto-generated method stub
		
	//	ArrayList al=new ArrayList();
		Vector al=new Vector();
		System.out.println("Intital size:"+al.size());
		System.out.println("Inital capacity :"+al.capacity());
		al.add(23);
		al.add(new Integer(89));
		al.add(null);
		al.add("keerthi");
		al.add("keerthi");
		al.add("keerthi");
		al.add('h');
		al.add(true);
		al.add(345.89);
		
	//	System.out.println(al);
		al.add("keerthi");
		al.add('h');
		System.out.println(al.size());
		System.out.println(al.capacity());
		al.add(true);
		al.add(345.89);
		System.out.println(al.size());
		System.out.println(al.capacity());

	}

}
