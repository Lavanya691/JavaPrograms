package Collections;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.ListIterator;

public class GenDemo {

		public static void main(String[] args) {
			// TODO Auto-generated method stub
			ArrayList<String> al=new ArrayList();
			al.add("keerthi");
			al.add("suresh");
			al.add("bahubali");
			al.add("devasena");
			al.add("ballala");
			al.add("kattappa");
			al.add("rajamatha");
			System.out.println(al);
			for(String o:al) {
				System.out.println(o);
			}
			
			//fail-fast-operations
			//cursors-Enumeration(legacy),Iteration......
			
			//iterator
//			Iterator<String> itr=al.iterator();
//			while(itr.hasNext()) {
//				System.out.println(itr.next());
//				if(itr.next().contains("ballala")) {
//					itr.remove();
//				}
//			}
//			for(String str:al) { 
//				System.out.println(str);
//			}
//			
//			//List iterator:
			System.out.println("------");
			
			ListIterator<String> ltr=al.listIterator();
			while(ltr.hasNext()) {
				if(ltr.next().contains("kattappa")) {
					ltr.set("shivagami");
				}
			}
			for(String str:al) {
				System.out.println(str);
			}
	}
}










