package OOP;

import java.util.Scanner;

public class Student {
	int StudentId;
	String FirstName;
	String LastName;
	int age;
	String Address;
	int PhoneNumber;
	String Faculty;
	int grade;

	void StudentInfo() {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter StudentId :");
		StudentId = sc.nextInt();

		System.out.println("Enter FirstName :");
		FirstName = sc.next();

		System.out.println("Enter LastName :");
		LastName = sc.next();

		System.out.println("Enter student age :");
		age = sc.nextInt();

		System.out.println("Enter Address :");
		Address = sc.next();

		System.out.println("Enter Phone Number :");
		PhoneNumber = sc.nextInt();

		System.out.println("Enter Faculty :");
		Faculty = sc.next();

		System.out.println("Enter grade :");
		grade = sc.nextInt();

		System.out.println("Student Id  :" + StudentId);
		System.out.println("FirstName :" + FirstName);
		System.out.println("LastName :" + LastName);
		System.out.println("Age :" + age);
		System.out.println("Address :" + Address);
		System.out.println("Phone Number :" + PhoneNumber);
		System.out.println("Faculty :" + Faculty);
		System.out.println("grade :" + grade);

	}

}
