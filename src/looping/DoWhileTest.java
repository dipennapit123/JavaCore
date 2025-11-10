package looping;

public class DoWhileTest {
	public static void main(String[] args) {
		/*
		 * 8x1=8 8x2=16 ..... ..... 8x10=80
		 */
		int n = 8;
		int i = 1;
		do {
			System.out.println(n + " x " + i + " = " + (n * i));
			i++;

		} while (i <= 10);

	}

}
