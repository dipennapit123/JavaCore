package looping;

public class Print {
	public static void main(String[] args) {
		int esum = 0;
		int osum = 0;
		for (int i = 1; i <= 100; i++) {
			if (i % 2 == 0) {
				esum = esum + i;

			} else {
				osum = osum + i;
			}

		}
		System.out.println("even sum is " + esum);
		System.out.println("even sum is " + osum);
		System.out.println("-----------------");
		System.out.println("total sum is " + (esum + osum));

	}

}
