package com.college.app;
import java.util.Scanner;
import com.college.model.Student;
import com.college.service.StudentService;
import com.college.model.Course;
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
->1.Short note on why packages are important in real‑time projects:
--------------------------------------------------------------------
Packages are used in java to organize and maintain the classes. 
It avoids Name Conflicts. 
If the project is big then package helps in maintaining the project in organized way in realtime projects.
 
->2.Explain why fields must be private and why we use getters and setters.
-----------------------------------------------------------------------------
We use private as field type to protect the data 
if we use public as type it can be access by anyone and change them directly.
Getters are used to read the value of input field.
Setters are used to the change and update the value of private field.

->3.Explain in your own words how Student inherits properties from Person.
--------------------------------------------------------------------------
we use extends keyword to inherit the properties of person to student 

->4.Write why constructors are required to initialize objects.
-----------------------------------------------------------------
JVM provides automatic constructor when we initialize the object by using super keyword.

->5.Explain why business logic is written in a separate class.
--------------------------------------------------------------
because it contains the main logic of the project.

->6.Explain why Scanner is used instead of hard‑coded values.
-------------------------------------------------------------
by using scanner the user can give the input value at the time runtime 
so he can change the value as he wants at every compilation 
if he give manualy he cannot change the value at runtime

->7.What is encapsulation and where is it used in this assignment?
-------------------------------------------------------------------
Encapsulation means wrapping up of data.
we use this keyword in encapsulation
in this assingment we wrap up the data of child class and accessed in the main logic 

->8.Why did we create a Person class as a parent class?
--------------------------------------------------------
beacuse person class contains the important feilds so that student class can aquire the propertirs of parent class(person class)

->9.How does inheritance reduce code duplication?
----------------------------------------------------
once we extend the properties of parent class to child class then 
there is no need of re-writting the same logic of parent class again.

->10.Why should we not hard‑code values inside programs?
------------------------------------------------------------
because user should give multiple values to check the logic
for example in this assingment 
if user enter "it" then discount should apply 
if user enter other then no discount should apply
in this case user should not use hardcode

->11.Why is project structure important in Java?
----------------------------------------------------
to maintain the data organized way 
avoid conflicts

 * 
 * 
 * 
 * 
 */
