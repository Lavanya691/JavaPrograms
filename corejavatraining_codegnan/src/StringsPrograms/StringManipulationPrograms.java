package StringsPrograms;

import java.util.Arrays;

public class StringManipulationPrograms {
	public static void main(String[] args) {

//Counting Characters
	
//		String s= "javaEEdeve";
//		int count =0;		
//		for(int i =0;i<=s.length()-1;i++) {
//			if(s.charAt(i) == 'e' || s.charAt(i)=='E') {
//				count++;				
//			}
//		}
//		System.out.println("Count :" +count);

		
//method - 2
//		String s= "javaEEdeve";
//		int count =0;		
//		for(int i =0;i<s.length();i++) {
//			char ch = s.charAt(i);
//			if(ch == 'e' || ch=='E') {
//				count++;				
//			}
//		}
//		System.out.println("Count :" +count);		

//using array 
//		String s= "javaEEdeve";
//		char arr[] = s.toCharArray();
//		int count =0;		
//		for(int i =0;i<=arr.length-1;i++) {
//			if(arr[i] == 'e' || arr[i] =='E') {
//				count++;				
//			}
//		}
//		System.out.println("Count :" +count);
		
		
//finding vowels
//		String s = "javadev";
//		int count = 0;
//		for(int i=0;i<s.length()-1;i++) {
//			char ch = s.charAt(i);
//			if(ch=='a' || ch=='e' || ch=='i' || ch=='o' || ch=='u') {
//				count++;
//				System.out.print(ch + " ");
//			}	
//		}
//		System.out.println();
//		System.out.println("Count :" +count);
		
		
//Method -2 
//		String s = "javadev";
//		int count = 0;
//		String vowel = "aeiouAEIOU";
//		for(int i=0;i<s.length();i++) {
//			char ch = s.charAt(i);
//			if(vowel.indexOf(ch) != -1) {
//				count++;
//				System.out.print(ch + " ");
//			}			
//		}
//		System.out.println();
//		System.out.println("Count :" +count);
		
//Reverse String 
//		String s = "Lavanya";
//		String rev = " ";
//		for(int i = 0;i<s.length();i++) {
//			rev = s.charAt(i)+rev;
//		}
//		System.out.println(rev);
		
//Method-2
//		String s = "Lavanya";
//		StringBuffer sb = new StringBuffer(s);
//		System.out.println(sb.reverse());

		
//Palindrome
//		String s = "madam";
//		String rev = "";
//		for(int i=s.length()-1;i>=0;i--) {
//			char ch=s.charAt(i);
//			rev = rev+ch;
//		}
//		System.out.println(rev);
//		if(s.equals(rev)) {
//			System.out.println("It is a Palindrome");
//		}else {
//			System.out.println("Not a palindrome");
//		}
//		
//method-2
//		String str = "madam";
//        StringBuilder sb = new StringBuilder(str);
//        String rev = sb.reverse().toString();
//        if (str.equals(rev)) {
//            System.out.println("Palindrome");
//        } else {
//            System.out.println("Not Palindrome");
//        }
		
		
//counting words
//	String s = "I am a java developer";
//	String []word = s.split("\\s+");
//	System.out.println(word.length);
		

//Uniquie chara
//		String s = "javajavajavadevdev";
//		String unique = "";
//		for(int i=0;i<s.length();i++) {
//			char ch = s.charAt(i);
//			if(unique.indexOf(ch) == -1) {
//				unique = unique+ch;
//			}
//		}
//		System.out.println(unique);
		
		
//method 2
//		String s = "programming";
//		for(int i=0;i<s.length();i++) {
//			char ch = s.charAt(i);
//			if(s.indexOf(ch!= i)) {
//				continue;
//			}
//			System.out.println(ch);
//		}

//Replace characters 
//		String s = "java development";
//		System.out.println(s.replace('e', 'a'));
		
//Method -2
//		String s = "java development";
//		char c1 = 'e';
//		char c2 = 'a';
//		String result = "";
//		for(int i=0;i<s.length();i++) {
//			char ch = s.charAt(i);
//			if(ch == c1) {
//				result = result+c2;							
//			}else {
//                result = result + ch;
//            }
//		}
//		System.out.println(result);
		
		
//Replace SubStrings characters
		
//		String s = "java development";
//		System.out.println(s.replace("java", "corejava"));
		
		
//Removing Spaces
//		String s = "java development";
//		System.out.println(s.replace(" ", ""));
		
//Remove CapitalLetters
//		String s = "jAvA DeVeloPment";
//		String s1=s.replace(" ","");
//		System.out.println(s1.replaceAll("[A-Z]", ""));
		
//Removing small Letters
//		String s = "jAvA DeVeloPment";
//		String s1=s.replace(" ","");
//		System.out.println(s1.replaceAll("[a-z]", ""));
		
		
//Removing Digits
//		String s = "ja123vaDEveloper";	
//		System.out.println(s.replaceAll("[0-9]", ""));
		

//Removing Vowels
//		String s = "javaDEveloper";	
//		System.out.println(s.replaceAll("[aeiouAEIOU]", ""));
		
//14. Counting Substring Frequency
//		String s = "we work to live and live to be happy live";
//		String word = "live";
//		String arr[] = s.split(word);
//		int count = arr.length;
//		System.out.println("Frequency of " + word + ": " + count);
				
		
//15. Finding the Longest Word	
//		String s = "I am a java developer";
//		String arr[]= s.split(" ");
//		String longest = "";
//		for(int i=0;i<arr.length;i++) {
//			if(arr[i].length() > longest.length()) {
//				longest = arr[i];
//			}
//		}
//		System.out.println("Longest word: " + longest);		 
		
//16. Counting character frequency
//		String s = "javadev".toUpperCase();
//		char[] arr = s.toCharArray();
//		boolean[] visited = new boolean[arr.length];
//		for(int i=0;i<arr.length;i++) {
//			if(visited[i]) {
//				continue;
//			}
//			int count =1;
//			for(int j=i+1;j<arr.length;j++) {
//				if(arr[i] == arr[j]) {
//					count++;
//					visited[j] = true;
//				}
//			}
//			System.out.println(s.charAt(i) + " - " +count);
//		}
			
		
//17. Reversing Words in a Sentence
//		String s =  "I love Java";
//		String[] arr = s.split(" ");
//		for(int i=arr.length-1;i>=0;i--) {
//			System.out.print(arr[i]+ " ");
//		}
		
//Anagram
//		String s1 = "anagram";
//		String s2 = "nagaram";
//		
//		if(s1.length() != s2.length()) {
//			System.out.println("Not anagram");
//			return ;
//		}
//		
//		char[] a = s1.toCharArray();
//		char[] b = s2.toCharArray();
//		
//		Arrays.sort(a);
//		Arrays.sort(b);
//		
//		if(Arrays.equals(a,b)) {
//			System.out.println("Anagram");
//		}else {
//			System.out.println("Not anagram");
//		}
	

//method 2 
		String s1 = "add";
		String s2= "dad";
		int arr[] = new int[256];
		if(s1.length() != s2.length()) {
			System.out.println("Not anagram");
			return;
		}
		for(int i=0;i<s1.length();i++) {
			arr[s1.charAt(i)]++;
			arr[s2.charAt(i)]--;
		}
		for(int i=0;i<arr.length;i++) {
			if(arr[i] != 0) {
				System.out.println("Not anagram");
				return;
			}
		}
		System.out.println("Anagram");
		
		
//practice assingnment 
// 1. Count Characters in a String

//class CountCharacters {
//	    public static void main(String[] args) {
//             String str = "Hello";
//             System.out.println("Number of characters: " + str.length());
//		    }
//		}


// 2. Count Vowels and Consonants

//class VowelsConsonants {
//		    public static void main(String[] args) {
//		    	String str = "education";
//		    }
//		    int vowels = 0, consonants = 0;
//            for (int i = 0; i < str.length(); i++) {
//            	char ch = str.charAt(i);
//            }
//            if (ch == 'a' || ch == 'e' || ch == 'i' ||
//		                ch == 'o' || ch == 'u' ||
//		                ch == 'A' || ch == 'E' || ch == 'I' ||
//		                ch == 'O' || ch == 'U') {
//		                vowels++;
//		    }else if (Character.isLetter(ch)) {
//		                consonants++;
//		            }
//		        }
//		        System.out.println("Vowels: " + vowels);
//		        System.out.println("Consonants: " + consonants);
//		    }
//		}


// 3. Convert String to Uppercase and Lowercase

//class UpperLower {
//		    public static void main(String[] args) {
//
//		        String str = "Java Programming";
//
//		        System.out.println("Uppercase: " + str.toUpperCase());
//		        System.out.println("Lowercase: " + str.toLowerCase());
//		    }
//		}


// 4. Reverse a String

//class ReverseString {
//		    public static void main(String[] args) {
//
//		        String str = "Hello";
//
//		        for (int i = str.length() - 1; i >= 0; i--) {
//		            System.out.print(str.charAt(i));
//		        }
//		    }
//		}


// 5. Check Whether a String is Palindrome

//class PalindromeString {
//		    public static void main(String[] args) {
//
//		        String str = "madam";
//		        String rev = "";
//
//		        for (int i = str.length() - 1; i >= 0; i--) {
//		            rev = rev + str.charAt(i);
//		        }
//
//		        if (str.equals(rev)) {
//		            System.out.println("Palindrome");
//		        }
//		        else {
//		            System.out.println("Not Palindrome");
//		        }
//		    }
//		}


// 6. Count Spaces in a String
//class CountSpaces {
//		    public static void main(String[] args) {
//		        String str = "Java is easy";
//		        int count = 0;
//
//		        for (int i = 0; i < str.length(); i++) {
//
//		            if (str.charAt(i) == ' ') {
//		                count++;
//		            }
//		        }
//
//		        System.out.println("Number of spaces: " + count);
//		    }
//		}


// 7. Count Alphabets, Digits and Special Characters

//class CountCharactersType {
//		    public static void main(String[] args) {
//
//		        String str = "Java123@#";
//
//		        int alphabets = 0, digits = 0, special = 0;
//
//		        for (int i = 0; i < str.length(); i++) {
//
//		            char ch = str.charAt(i);
//
//		            if (Character.isLetter(ch)) {
//		                alphabets++;
//		            }
//		            else if (Character.isDigit(ch)) {
//		                digits++;
//		            }
//		            else {
//		                special++;
//		            }
//		        }
//
//		        System.out.println("Alphabets: " + alphabets);
//		        System.out.println("Digits: " + digits);
//		        System.out.println("Special Characters: " + special);
//		    }
//}
}
}
