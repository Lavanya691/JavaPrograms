package sets;
import java.util.TreeSet;

public class Treeset {
	public static void main(String[] args) {
		TreeSet<String> ts=new TreeSet();
		ts.add("keerthi");
		ts.add("suresh");
		ts.add("ramesh");
		ts.add("aarthi");
		ts.add("ganesh");
		ts.add("keerthi");
		System.out.println(ts);
		System.out.println(ts.descendingSet());
	}
}