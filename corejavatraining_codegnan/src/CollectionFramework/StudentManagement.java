package CollectionFramework;

import java.util.ArrayList;
import java.util.Scanner;

// 1. Model class to store student details
class Student {
    int id;
    String name;
    int age;
    String course;

    public Student(int id, String name, int age, String course) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.course = course;
    }

    public void display() {
        System.out.println("ID: " + id + " | Name: " + name + " | Age: " + age + " | Course: " + course);
    }
}

class cursor{
	
}

// 2. Main class with CRUD operations
public class StudentManagement {
    public static void main(String[] args) {
        ArrayList<Student> studentList = new ArrayList<>();
        Scanner sc = new Scanner(System.in);
        int choice;

        while (true) {
            System.out.println("\n--- Student Management System ---");
            System.out.println("1. Add Student (Create)");
            System.out.println("2. View All Students (Read)");
            System.out.println("3. Update Student (Update)");
            System.out.println("4. Delete Student (Delete)");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            // CREATE: Add a new student
            if (choice == 1) {
                System.out.print("Enter Student ID: ");
                int id = sc.nextInt();
                sc.nextLine(); // Clear buffer

                // Check for duplicate ID
                boolean exists = false;
                for (int i = 0; i < studentList.size(); i++) {
                    if (studentList.get(i).id == id) {
                        exists = true;
                        break;
                    }
                }

                if (exists) {
                    System.out.println("Error: Student ID already exists!");
                } else {
                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter Age: ");
                    int age = sc.nextInt();
                    sc.nextLine(); // Clear buffer
                    System.out.print("Enter Course: ");
                    String course = sc.nextLine();

                    Student newStudent = new Student(id, name, age, course);
                    studentList.add(newStudent);
                    System.out.println("Student added successfully!");
                }

            // READ: Display all students
            } else if (choice == 2) {
                if (studentList.isEmpty()) {
                    System.out.println("No student records found.");
                } else {
                    System.out.println("\n--- Student List ---");
                    for (int i = 0; i < studentList.size(); i++) {
                        studentList.get(i).display();
                    }
                }

  // UPDATE: Modify an existing student's details
            } else if (choice == 3) {
                System.out.print("Enter Student ID to update: ");
                int searchId = sc.nextInt();
                sc.nextLine(); // Clear buffer
                boolean found = false;

                for (int i = 0; i < studentList.size(); i++) {
                    Student s = studentList.get(i);
                    if (s.id == searchId) {
                        System.out.print("Enter New Name: ");
                        s.name = sc.nextLine();
                        System.out.print("Enter New Age: ");
                        s.age = sc.nextInt();
                        sc.nextLine(); // Clear buffer
                        System.out.print("Enter New Course: ");
                        s.course = sc.nextLine();

                        System.out.println("Student details updated successfully!");
                        found = true;
                        break;
                    }
                }

                if (!found) {
                    System.out.println("Student with ID " + searchId + " not found.");
                }

            // DELETE: Remove a student from the list
            } else if (choice == 4) {
                System.out.print("Enter Student ID to delete: ");
                int deleteId = sc.nextInt();
                boolean removed = false;

                for (int i = 0; i < studentList.size(); i++) {
                    if (studentList.get(i).id == deleteId) {
                        studentList.remove(i);
                        System.out.println("Student deleted successfully!");
                        removed = true;
                        break;
                    }
                }

                if (!removed) {
                    System.out.println("Student with ID " + deleteId + " not found.");
                }

            // EXIT
            } else if (choice == 5) {
                System.out.println("Exiting system. Goodbye!");
                break;

            } else {
                System.out.println("Invalid choice! Please enter a number between 1 and 5.");
            }
        }
        sc.close();
    }
}
