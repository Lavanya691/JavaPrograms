package Recursion;

public class FiveNums {

// void fn(int n) {
//     if (n == 0) {
//         return;
//     }
//     print("Hot" + n);
//     fn(n - 1);
//     print("Hot" + n);
// }



//5 to 1 nums
	// public static void print(int n) {
	// 	if(n==0) {
	// 		return;
	// 	}
	// 	System.out.println(n);
	// 	print(n-1);
	// }
	// public static void main(String[] args) {
		
	// 	print(5);

	// }

//1 to 5

	// public static void print(int n) {
	// 	if(n==0) {
	// 		return;
	// 	}
	// 	print(n-1);
	// 	System.out.println(n);
	// }
	// public static void main(String[] args) {
		
	// 	print(5);

	// }
	
	

//sum of 5 natural nums	
//	
//	public static int sum(int n){
//		if(n>5) {
//		return 0;
//		}
//		return n+sum(n+1);
//	}
//	public static void main(String[] args) {
//		sum(1);
//	}
	

//factorial
//	public static int fact(int n) {
//		if((n==0 || n==1 ) && n>0) {
//			return 1;
//		}
//		return n*fact(n-1);
//	}
//	public static void main(String[] args) {
//		System.out.println(fact(5));
//	}
	
	
	
//sum of digits
//	public static int digitsum(int n,int sum) {
//		if(n == 0) {			
//			return sum;
//		}
//		int rem = n%10;
//		int res = n/10;
//		return digitsum(res,sum+rem);
//	}
//	
//	public static void main(String [] args) {
//		System.out.println(digitsum(123,0));
//		
//	}
	
	
	
//reverse  a num
	// public static int reverse(int n,int rev) {
	// 	if(n==0) {
	// 		return rev;
	// 	}
	// 	int rem = n%10;
	// 	int res = n/10;
	// 	return reverse(res,rev*10+rem);
	// }
	// public static void main(String[] args) {
	// 	System.out.println(reverse(123,0));
	// }

	
	// public static  void fun(int n){
	// 	if(n<=0){
	// 	return;
	// 	}
	// 	System.out.println("Lavs"+n);
	// 	fun(n/2);
	// 	fun(n/2);

	// }
	// public static void main(String[] args) {
	// 	fun(4);
	// }


//GCD of two nums
//	public static int gcd(int n1,int n2,int i) {
//		if(i == 0 || i > Math.min(n1, n2)) {
//			return 1;
//		}
//		if(n1 %i == 0 && n2%i==0) {
//			return i;
//		}
//		return gcd(n1,n2,i-1);
//	}
//	public static void main(String[] args) {
//		System.out.println(gcd(3,6,3));
//	}
	
	
//Palindrome
//	public static boolean palindrome(String s,int si,int ei) {
//		if(si<=ei) {
//			if(s.charAt(si) != s.charAt(ei)) {
//				return false;
//			}
//			si++;
//			ei--;
//		}
//		return true;
//	}
//	public static void main(String [] args) {
//		String s ="abcba";
//		System.out.println(palindrome(s,0,s.length()-1));
//	}
	
	
//subset of string
	public static void subset(String s,int idx,int n,String empty) {
		if(idx == n) {
			System.out.println(empty);
			return;
		}
		//not take
		subset(s,idx+1,n,empty);
		subset(s,idx+1,n,empty+s.charAt(idx));
	}
	public static void main(String[] args) {
		String s = "abc";
		int idx = 0;
		int n = s.length();
		subset(s,idx,n," ");
	}
	
}
