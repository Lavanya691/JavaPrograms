package java8;

interface left{
	default void functionm1() {
		System.out.println("left");
	}
}
interface right{
	default void functionm1() {
		System.out.println("right");
	}
}
public class defaultDemo2 implements left,right{
	

	@Override
	public void functionm1() {
		left.super.functionm1();
		right.super.functionm1();
		System.out.println("Implemented");
		
	}
		public static void main(String[] args) {
			defaultDemo2 d = new defaultDemo2();
			d.functionm1();
			
		}
}


