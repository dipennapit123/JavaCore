package controlstatement.selection;

import java.util.Scanner;

public class ClassTest1 {
	/*
	 *   Q1>  WAP to calculate total salary of following post :
	 *   
	 *      post         basic salary      bonus   total salary 
	 *    ---------     --------------    -------  --------------
	 *    MD                 230000         20%         ?
	 *    CEO                250000         25.79%      ?
	 *    MANAGER            176000         16 %        ?
	 *    HELPER             145900         9%          ?
	 *  ---------------------------------------------------
	 *  
	 *  Q2> WAP to calculate +,-,*,/ of two int values using switch.
	 *  
	 *    char op = sc.next().chatAt(0);
	 */

	public static void main(String[] args) {
		String post;
		int totalSalary;
		int basicSalary;
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Your post");
		post = sc.next().toUpperCase();

		System.out.println("Enter Your Basic Salary");
		basicSalary = sc.nextInt();

		switch (post) {
		case "MD":
			totalSalary = (int) (basicSalary + (basicSalary * (20.0 / 100)));

			System.out.println("Your Total Salary is = " + totalSalary);
			break;
		case "CEO":
			totalSalary = (int) (basicSalary + (basicSalary * (25.79 / 100)));

			System.out.println("Your Total Salary is = " + totalSalary);
			break;
		case "MANAGER":
			totalSalary = (int) (basicSalary + (basicSalary * (16.0 / 100)));

			System.out.println("Your Total Salary is = " + totalSalary);
			break;
		case "HELPER":
			totalSalary = (int) (basicSalary + (basicSalary * (9.0 / 100)));

			System.out.println("Your Total Salary is = " + totalSalary);
			break;
		default:
			System.out.println("Invalid Post");

		}

	}

}
