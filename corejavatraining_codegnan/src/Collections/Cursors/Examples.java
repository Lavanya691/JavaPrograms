package Collections.Cursors;

import java.util.ArrayList;
import java.util.Iterator;

public class Examples {
	public static void main(String[] args) {
		ArrayList<Integer> list = new ArrayList<>();
		list.add(10);
		list.add(9);
		list.add(15);
		list.add(25);
		list.add(21);
		
		Iterator<Integer> it = list.iterator();
		while(it.hasNext()) {
			Integer s = it.next();
			if(s % 3 != 0 ) {
				System.out.print(s);
				it.remove();
				//System.out.print(s);
			}
		}
		System.out.println(list);
		
	}

}
