package OOP;

import java.util.Scanner;

public class Rectangle {
	double length;
	double breadth;

	void CalculateArea() {
		double Area;
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter length");
		length = sc.nextDouble();
		System.out.println("Enter breadth");
		breadth = sc.nextDouble();

		Area = length * breadth;
		System.out.println("Are of Rectangle is :" + Area + "cmsquare");

	}

}
