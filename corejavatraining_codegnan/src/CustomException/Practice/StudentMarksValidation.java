package CustomException.Practice;

import java.util.Scanner;

class InvalidMarksException extends RuntimeException{

	public InvalidMarksException(String msg) {
		super(msg);
	}	
}
public class StudentMarksValidation {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
	    int[] marks = new int[5];
	    int total =0;
	    double percentage;
	    
	    
	    try {
	    for(int i=0;i<marks.length;i++) {
	    	System.out.println("Enter marks for subject "+(i+1)+":");
	    	marks[i]=sc.nextInt();
	    	if(marks[i]<0 || marks[i]>100) {
	    		throw new InvalidMarksException("Invalid Marks");
	    	}
	    	total = total+marks[i];
	    }
	    percentage = (total+500.0)*100;
	    System.out.println("\n----- Student Result -----");
        System.out.println("Total Marks: " + total);
        System.out.println("Percentage: " + percentage + "%");
	}catch(InvalidMarksException e) {
		System.out.println("Exception : "+e.getMessage());
	}
	
}
}