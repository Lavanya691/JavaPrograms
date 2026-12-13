package EqualsMethod;

import java.util.Scanner;

public class StudentMain {
	
	  static Student stds[]=new Student[3];
	  static int index=0;
	  static  Scanner sc=new Scanner(System.in);
	 
	  public static void checkObj(Student s) {
		   boolean found=true;
		   for(int i=0;i<index;i++) {
			   if(s.equals(stds[i])) {
				   found=false;
				   break;
			   }
		   }		  
		   if(found) {
			   stds[index++]=s;
			   System.out.println("student add successfully");
		   }else{
			   System.out.println("student alredy exist");
		   }
	  }
	 	 
	  public static void addStudent() {
		   System.out.println("enter student id");
		   int sid=sc.nextInt();
		  
		   System.out.println("enter student name");
		   String sname=sc.next();
		  
		   Student s=new Student(sid,sname);
		  
		   checkObj(s);
	  }
	  
	public static void viewStudent() {
		 for(int i=0;i<index;i++) {
			 System.out.println(stds[i]);
		 }
		
	}
		public static void main(String[] args) {
			
			while(true) {
			System.out.println("1.addstudent \n 2.exit \n 3. viewStudent");
			System.out.println("enter choice");
			int ch=sc.nextInt();
			
			switch(ch) {
			case 1: addStudent();
			        break;
			case 2:System.out.println("exist success");
				    return;
			case 3:viewStudent();
			       break;
			default:System.out.println("plz enter valid choice");    
			
			}
		}		
	}
}
