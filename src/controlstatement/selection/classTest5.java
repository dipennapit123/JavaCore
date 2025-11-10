package controlstatement.selection;

import java.util.Scanner;

/*
 * Online Shopping Cart Discount Engine**

*Problem Statement:*
Develop a system that applies discounts to a shopping cart based on total purchase amount and customer type.

*Requirements:*

•⁠  ⁠Input: Customer type (Regular, Member, VIP), purchase amount.
•⁠  ⁠Discounts:

  * Regular: No discount.
  * Member: 5% if purchase ≥ \$100
  * VIP: 10% for \$100–\$500, 20% if > \$500
•⁠  ⁠Output final bill after applying discounts.

*Constraints:*

•⁠  ⁠Use ⁠ if-else-if ⁠ ladder or ⁠ switch ⁠ with nested conditions.
•⁠  ⁠Must reject negative purchase values.

 */
public class classTest5 {
	public static void main(String[] args) {

		int customerType;
		double purchaseAmount = -800;
		double totalAmount;

		Scanner sc = new Scanner(System.in);

		System.out.println("Press 1 for Regular ");
		System.out.println("Press 2 for Member ");
		System.out.println("Press 3 for VIP ");
		System.out.print("Which customer type are you? ");
		customerType = sc.nextInt();
		System.out.println("------------------");
		if (purchaseAmount < 0) {
			System.out.println("Invalid amount! Purchase amount cannot be negative.");
			return;
		}
		switch (customerType) {
		case 1:
			System.out.println("total amount is $" + purchaseAmount);
			break;

		case 2:
			if (purchaseAmount >= 100) {
				totalAmount = purchaseAmount - (purchaseAmount * 0.05);
				System.out.println("total amount to be paid $" + totalAmount);
			} else {
				System.out.println("total amount to be  $" + purchaseAmount);
			}
			break;
		case 3:
			if (purchaseAmount > 100 || purchaseAmount < 500) {
				totalAmount = purchaseAmount - (purchaseAmount * 0.1);
				System.out.println("total amount to be paid $" + totalAmount);
			} else if (purchaseAmount > 500) {
				totalAmount = purchaseAmount - (purchaseAmount * 0.2);
				System.out.println("total amount to be paid $" + totalAmount);
			} else {
				System.out.println("total amount to be paid $" + purchaseAmount);
			}
			break;
		default:
			System.out.println("You pressed Invalid Number");
		}

	}

}
