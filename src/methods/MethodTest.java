package methods;

import java.awt.print.Printable;
import java.util.Scanner;

public class MethodTest {

	// 1. no return type with no arguments
	static void sum() {
		int a;
		int b;
		int s;
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a");
		a = sc.nextInt();
		System.out.println("Enter b");
		b = sc.nextInt();

		s = a + b;
		System.out.println("Sum =" + s);
	}

	// 2. no return type with arguments

	static void printTable(int n) {
		for (int i = 1; 1 <= 10; i++) {
			System.out.println(n + " x " + i + " = " + (n * i));
		}

	}

	// 3. return type with no arguments
	static int getSumOf1to100() {
		int s = 0;
		for (int i = 0; i <= 100; i++) {
			s = s + i;
		}
		return s;

	}

	// return type with arguments
	static int getSmallestValue(int x, int y) {
		if (x < y)
			return x;
		else
			return y;

	}

	public static void main(String[] args) {
		// sum();
		// printTable(444);

		System.out.println("-------------------");
		int ts = getSumOf1to100();
		System.out.println("sum of 100 =" + ts);
		System.out.println("-------------------");

		int sv = getSmallestValue(344, 45564);
		System.out.println("Smallest value is= " + sv);

	}

}
