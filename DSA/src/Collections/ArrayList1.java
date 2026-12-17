package Collections;
import java.util.*;
import java.lang.*;
public class ArrayList1 {

			public static void main(String[] args) {
				// TODO Auto-generated method stub
		        	ArrayList al=new ArrayList();
					System.out.println("Intital size:"+al.size());
			//		System.out.println("Inital capacity :"+al.capacity());
					al.add(34);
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
					al.add(true);
				    al.add(345.89);
				    
					System.out.println(al.size());
				    System.out.println(al.contains("keerthi suresh"));
				    System.out.println(al.isEmpty());
				    //System.out.println(al.remove('h'));
				    System.out.println(al);
				    System.out.println(al.set(2, "karimun"));
				    System.out.println(al);
				    
				    ArrayList al1=new ArrayList();
				    al.add(null);
					al.add("keerthi");
					al.add("keerthi");
					al.add("keerthi");
					al.add('h');
					al.add(true);
					
					al.add(al1);
					System.out.println();
					al.addAll(al1);
					System.out.println(al);
					al.remove(al1);
					System.out.println(al);
					al.retainAll(al1);
					System.out.println(al);
					
					
					ArrayList al3 = new ArrayList();
					for(int i=0;i<=10;i++) {
						al3.add(i);
					}
					
					for(int i=0;i<al3.size();i++) {
						System.out.println(al3.get(i)+" ");
					}
					
					for(Object num:al3) {
						Integer i = (Integer)num;
						if(i%2 != 0) {
							System.out.println(i);
					}
     	         }

}

}
