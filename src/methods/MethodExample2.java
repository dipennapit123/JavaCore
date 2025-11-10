package methods;

public class MethodExample2 {

	static void PrimeNumber(int num) {
		for (int i = 2; i <= num; i++) {
			if (num % i != 0) {
				System.out.println(num);

			}

		}
	}

	public static void main(String[] args) {
		PrimeNumber(10);

	}

}
