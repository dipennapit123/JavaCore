package array;

import java.util.Scanner;

public class arrayExample2 {
	public static void main(String[] args) {
//		WAP to store and print odd numbers from 1 to 100.

		int[] num = new int[100];

		for (int i = 0; i < num.length; i++) {
			if (i % 2 != 0) {
				num[i] = i;
				System.out.println(num[i]);

			}
		}

	}

}
