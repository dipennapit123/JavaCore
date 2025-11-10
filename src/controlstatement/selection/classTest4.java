package controlstatement.selection;

import java.util.Scanner;

public class classTest4 {
	public static void main(String[] args) {
		/*
		 * *Problem Statement:* A company needs a program to calculate the monthly
		 * salary of its employees. Each employee has a basic salary and may qualify for
		 * additional benefits based on their designation. Use control statements to
		 * determine the final salary.
		 * 
		 * Requirements:*
		 * 
		 * •⁠ ⁠Input: Employee name, designation (Manager, Developer, Clerk), basic
		 * salary. •⁠ ⁠Perks:
		 * 
		 * Manager: 30% HRA, 20% DA Developer: 20% HRA, 15% DA Clerk: 10% HRA, 5% DA •⁠
		 * ⁠Output: Employee name, designation, total salary.
		 * 
		 * Constraints:*
		 * 
		 * •⁠ ⁠Use ⁠ if-else ⁠ or ⁠ switch ⁠ for designation-based calculation. •⁠
		 * ⁠Validate that basic salary is not negative.
		 * 
		 */

		String Name;
		String Position;
		double Salary;
		double HRA;
		double DA;

		Scanner sc = new Scanner(System.in);

		System.out.println("Enter Your Name");
		Name = sc.next();

		System.out.println("Enter Your Position");
		Position = sc.next().toLowerCase();

		switch (Position) {
		case "manager":
			Salary = 80000;
			HRA = 0.3;
			DA = 0.2;
			Salary = Salary + (Salary * (HRA + DA));
			System.out.println(Name + " Your Total Salary is :" + Salary);
			break;
		case "developer":
			Salary = 60000;
			HRA = 0.2;
			DA = 0.15;
			Salary = Salary + (Salary * (HRA + DA));
			System.out.println(Name + " Your Total Salary is :" + Salary);
			break;
		case "clerk":
			Salary = 60000;
			HRA = 0.1;
			DA = 0.05;
			Salary = Salary + (Salary * (HRA + DA));
			System.out.println(Name + " Your Total Salary is :" + Salary);
			break;
		default:
			System.out.println(Name + "Invalid Position");
			return;

		}

	}
}
