package com.college.app;
import java.util.Scanner;
import com.college.model.Student;
import com.college.model.Course;
import com.colllege.service.StudentService;
public class MainApp {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

        System.out.print("Enter Student Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Age: ");
        int age = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Contact Number: ");
        int contactNumber = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Student Id: ");
        int studentId = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Department: ");
        String department = sc.nextLine();

        System.out.print("Enter Course Name: ");
        String courseName = sc.nextLine();

        System.out.print("Enter Course Fee: ");
        double fee = sc.nextDouble();

        
        Student student = new Student(studentId, department, courseName);
        Course course = new Course("101", courseName, fee);

        
        student.setName(name);
        student.setAge(age);
        student.setContactNumber(contactNumber);

        
        StudentService service = new StudentService();
        double finalFee = service.calculateDiscountedFee(fee, department);

        double discount = fee - finalFee;

        
        System.out.println("\n--- Student Details ---");
        System.out.println("Name: " + student.getName());
        System.out.println("Age: " + student.getAge());
        System.out.println("Contact: " + student.getContactNumber());
        System.out.println("Student ID: " + student.getStudentId());
        System.out.println("Department: " + student.getDepartment());
        System.out.println("Course: " + student.getCourseName());
        System.out.println("Original Fee: " + fee);
        System.out.println("Discount Applied: " + discount);
        System.out.println("Final Payable Fee: " + finalFee);

        

	}

}
/*
->Short note on why packages are important in real‑time projects:
Packages are used in java to organize and maintain the classes. 
It avoids Name Conflicts. 
If the project is big then package helps in maintaining the project in organized way in realtime projects.
 
->Explain why fields must be private and why we use getters and setters.
We use private as field type to protect the data 
if we use public as type it can be access by anyone and change them directly.
Getters are used to read the value of input field.
Setters are used to the change and update the value of private field.

->Explain in your own words how Student inherits properties from Person.



 * 
 * 
 * 
 * 
 */
