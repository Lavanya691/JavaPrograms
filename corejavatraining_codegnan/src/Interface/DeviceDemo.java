package Interface;

public interface  DeviceDemo {

		void writeCode();
		
		static void m1() {
			System.out.println("static method");
		}
		
		default void m2() {
			System.out.println("default method");
		}
	}


class Laptop implements DeviceDemo {
		@Override
		public void writeCode() {
	      System.out.println("build application using laptop");
			
		}
		
		
	}

class Desktop implements DeviceDemo {
		@Override
		public void writeCode() {
			System.out.println("build application using desktop");
			
		}
	}



