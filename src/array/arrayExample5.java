package array;

import java.util.Scanner;

public class arrayExample5 {
	public static void main(String[] args) {
		String subjects[] = new String[5];
		double marks[] = new double[5];
		Scanner sc = new Scanner(System.in);
		for (int i = 0; i < 5; i++) {
			System.out.println("Enter the Subjects ");
			subjects[i] = sc.next().toLowerCase();

			System.out.println("Enter the Marks for " + subjects[i]);
			marks[i] = sc.nextDouble();

		}
		System.out.println("Subjects        marks  ");
		System.out.println("------------------  ");
		for (int i = 0; i < subjects.length; i++) {
			System.out.println(subjects[i] + "           " + marks[i]);

		}
		System.out.println("------------------  ");
		double total = 0;
		double percentage;
		for (double x : marks) {
			total = total + x;
		}
		percentage = total / 5;
		System.out.println("Total          " + total);
		System.out.println("Percentage     " + percentage);

	}

}
