package array;

import java.util.Scanner;
//WAP to store and  print name of 6 cities.

public class arrayExample1 {
	public static void main(String[] args) {
		String cities[] = new String[6];
		Scanner sc = new Scanner(System.in);

		for (int i = 0; i < cities.length; i++) {
			System.out.println("Enter Your City");
			cities[i] = sc.next();

		}
		System.out.println("----------------");
		for (String x : cities) {
			System.out.println(x);

		}

	}

}
