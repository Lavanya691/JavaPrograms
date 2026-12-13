package StringMethods;

public class StringDemo {
		public static void main(String[] args) {
				// TODO Auto-generated method stub	
				String s="capgemini india world";
				String s1="capgemini";
				String s2="capgemini";
				String s3="CAPGEMINI";
//				System.out.println(s.charAt(0));
//				System.out.println(s.charAt(5));
//				System.out.println(s.codePointAt(1));
//				System.out.println(s.codePointBefore(2));
//				System.out.println(s1.compareTo(s2));
//				System.out.println(s1.compareToIgnoreCase(s3));
//				System.out.println(s1.concat("india"));
//				System.out.println(s1.contains("mini"));
//				System.out.println(s1.contentEquals(s2));
//				System.out.println(s1.endsWith("ni"));
//				System.out.println(s1.equals("capgemini"));
//				System.out.println(s1.equalsIgnoreCase(s3));
				
				String st="keerthi";
				int age=78;
				double salary=99999.3859;
				String result="Name :%s,age is :%d ,salary is : %.2f".formatted(st,age,salary);
//				System.out.println(result);
//				System.out.println(s.hashCode());
//				System.out.println(s);
//				System.out.println(s.indent(3));
//				System.out.println(s.indexOf("java"));
//				System.out.println(s.indexOf("india",4));
				
				String ss=new String("sleep");
				String ff="sleep";
			    ss=ss.intern();
//			    System.out.println(ss==ff);
			    
			    String eb=" ";
//			    System.out.println(eb.isBlank());
//			    System.out.println(eb.isEmpty());
//			    System.out.println(s.indexOf(age));
//			    System.out.println(s.lastIndexOf('i'));
//			    System.out.println(s.length());
//			    System.out.println(s.matches("india"));
			    
			    String phone="6446964567";
//			    System.out.println(phone.matches("[6-9][0-9]{9}"));
//			    System.out.println(s.offsetByCodePoints(0, 3));
			    
			    String r1="hellojava";
			    String r2="javaprogramming";
			    
//			    System.out.println(r1.regionMatches(5, r2, 0, 4));
//			    System.out.println(s.repeat(4));
//			    System.out.println(s.replace('a','t'));
//			    System.out.println(s.replace("mini", "van"));
//			    
//			    System.out.println(s.startsWith("cap"));
			    
			    String spaces="      welcome    ";
//			    System.out.println(spaces.length());
//			    String afterStrip=spaces.strip();
//			    System.out.println(afterStrip.length());
//			    String lead=spaces.stripLeading();
//			    System.out.println(lead);
//			    String tail=spaces.stripTrailing();
//			    System.out.println(tail);
//			    System.out.println(tail.length());

			    
//			    System.out.println(s.substring(1,5));
//			    System.out.println(s.subSequence(1,5));
			    byte[] bb=s.getBytes();
			    for(byte b:bb) {
			   // 	System.out.println(b);
			    }
		      String[] str=s.split(" ");
		      String[] str1=s.split("\\s");
		      
		      for(String re:str) {
		    	//  System.out.println(re);
		      }
				

			}
	}