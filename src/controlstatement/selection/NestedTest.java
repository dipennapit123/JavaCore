package controlstatement.selection;

public class NestedTest {
	public static void main(String[] args) {

		String citizen = "nepali";
		int age = 30;
		boolean voteId = true;

		if (citizen.equals("nepali")) {
			if (age >= 18) {
				if (voteId) {
					System.out.println("You can vote");
				} else {
					System.out.println("You dont have voter Id");
				}

			} else {
				System.out.println("invalid age !!");

			}

		} else {

			System.out.println("invalid citizenship !!");

		}

	}

}
