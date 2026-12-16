package CustomException;

public class StudentExamResult {
	int studentId;
	String studentName;
	int marks1;
	int marks2;
	int marks3 ;
	
	public StudentExamResult(int studentId, String studentName, int marks1, int marks2, int marks3) {
		this.studentId = studentId;
		this.studentName = studentName;
		this.marks1 = marks1;
		this.marks2 = marks2;
		this.marks3 = marks3;
	}
	
	public  void validateMarks() {
		if(marks1<0 ||marks1>100 ||marks2<0 ||marks2>100 || marks3<0 ||marks3>100) {
			throw new InvalidMarksException("Invalid Marks");
		}
	}
	
	public int calculateTotal() {
		int Total = marks1 + marks2 + marks3;
		return Total;
	}
	
	public double calculatePercentage() {
		double percentage = (calculateTotal()/300.0)*100;
		return percentage;
	}
	
	public void checkResult() {
		if(marks1<35 || marks2<35 || marks3<35) {
			throw new FailException("FResult : Failed");
		}
		System.out.println("Result :Pass");		
	}
			

	public static void main(String[] args) {
		 StudentExamResult s1 = new StudentExamResult(101, "ravi",80, 175, 90);
		 
		 try {
			 //1.validate marks
			 s1.validateMarks();
			 
			 //display  student details
			 System.out.println("Student ID : " +s1.studentId);
			 System.out.println("Student Name : "+s1.studentName);
			 System.out.println("Marks : " + s1.marks1 + " " + s1.marks2 + " " + s1.marks3);
		 
			 //calculate total
		     int total = s1.calculateTotal();
		     System.out.println("Total Marks : "+total);
		     
		     //calculate percentage
		     double percentage = s1.calculatePercentage();
		     System.out.printf("Percentage : %.2f%%\n",percentage);
		     
		     //check Result
		     s1.checkResult();
		     
		 }catch(InvalidMarksException e){
			 System.out.println("Error: Marks should be between 0 and 100!");		 
		 }
		 catch(FailException e) {
			 System.out.println("Error: Student failed in one or more subjects!");
		 }
}

class InvalidMarksException extends RuntimeException{
	InvalidMarksException(String msg){
		super(msg);
	}
}

class FailException extends RuntimeException{
	FailException(String m){
		super(m);
}
}
}