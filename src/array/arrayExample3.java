package array;

public class arrayExample3 {
	public static void main(String[] args) {
		int[] num = new int[100];
		System.out.println("Even Number are");
		for (int i = 0; i < num.length; i++) {

			if (i % 2 == 0) {
				num[i] = i;
				System.out.println(num[i]);
			}

		}
	}

}
