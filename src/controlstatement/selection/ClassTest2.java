package controlstatement.selection;

import java.util.Scanner;

public class ClassTest2 {
	public static void main(String[] args) {
		int num1;
		int num2;
		int total;
		char operator;

		Scanner sc = new Scanner(System.in);
		System.out.print("Enter the First Number = ");
		num1 = sc.nextInt();

		System.out.print("Enter the Second Number = ");
		num2 = sc.nextInt();

		System.out.print("Enter the operator = ");
		operator = sc.next().charAt(0);

		switch (operator) {
		case '+':
			total = num1 + num2;
			System.out.print("Total = " + total);
			break;
		case '-':
			total = num1 - num2;
			System.out.print("Total = " + total);
			break;
		case '/':
			total = num1 / num2;
			System.out.print("Total = " + total);
			break;
		case '*':
			total = num1 / num2;
			System.out.print("Total = " + total);
			break;
		default:
			System.out.print("Invalid Operator!! ");
			break;

		}

	}
}
