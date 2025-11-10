package ObjectWithArray;

import java.util.Scanner;

public class Test {
	public static void main(String[] args) {
		//store and print data of 5 students
		
		//create array of student
		Student students[]=new Student[5];
		
		
		//write values in array
		Scanner sc=new Scanner(System.in);
		for(int i=0;i<students.length;i++) {
		Student s=new Student();
		System.out.println("Enter Id");
		s.setId(sc.nextInt());
		
		System.out.println("Enter Name");
		s.setName(sc.next());
		
		System.out.println("Enter Age");
		s.setAge(sc.nextInt());
		
		System.out.println("Enter College");
		s.setCollege(sc.next());
		
		System.out.println("Enter Fee");
		s.setFee(sc.nextInt());
		
		students[i]=s;
		
		
		}
		
		//read values from array
		int totalFee=0;
		
		for(Student std:students) {
			totalFee=totalFee+std.getFee();
		
		}
		
		System.out.println(totalFee);
		
		
	}

}
