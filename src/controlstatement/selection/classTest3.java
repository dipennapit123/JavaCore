package controlstatement.selection;

import java.util.Scanner;

public class classTest3 {
	/*
	 * Q2). Airline Ticket Pricing System**
	 * 
	 * Problem Statement:* Design a system for an airline that calculates ticket
	 * prices based on travel class, age group, and membership status.
	 * 
	 * Requirements:*
	 * 
	 * •⁠ ⁠Classes: Economy, Premium Economy, Business. •⁠ ⁠Age groups:
	 * 
	 * Child (<12): 50% discount Senior (>=60): 30% discount •⁠ ⁠Loyalty members get
	 * an additional 10% discount. •⁠ ⁠Use base price as input and apply conditional
	 * logic accordingly.
	 * 
	 * Constraints:*
	 * 
	 * •⁠ ⁠Implement input validation for negative prices and invalid class
	 * selections. •⁠ ⁠Use nested ⁠ if ⁠ or ⁠ switch ⁠ for class and discount logic.
	 * 
	 */
	public static void main(String[] args) {

		int seat;

		int age;
		String membership;
		double discount=0.0;
		double price;
		double totalPrice;

		Scanner sc = new Scanner(System.in);
		System.out.println("Seat you want ");
		System.out.println("Press 1 for Economic ");
		System.out.println("Press 2 for Premium ");
		System.out.println("Press 3 for Buisness ");
		seat = sc.nextInt();

		switch (seat) {
		case 1:
			price = 40000;
			break;
		case 2:
			price = 80000;
			break;
		case 3:
			price = 120000;
			break;
		default:
			System.out.println("Invalid Seat ");
			return;

		}
		// Age Base Discount
		System.out.println("Enter Your age");
		age = sc.nextInt();

		if (age <= 0) {
			System.out.println("Invalid age" );
			System.out.println("Please try again !!" );
			return;
		} else if (age < 12) {
			discount = 0.5;

		} else if (age >= 60) {
			discount = 0.3;

		} else {
			discount = 0;
		}

		// Membership discount
		System.out.print("Are you a loyalty member? (yes/no): ");
		membership = sc.next().toLowerCase();

		if (membership.equals("yes")) {
			discount = discount + 0.1; // additional 10%
		}

		totalPrice = price - (price * discount);
		
		
		System.out.println("Base Price: Rs. " + price);
		System.out.println("Total Discount: " + (discount * 100) + "%");
		System.out.println("Final Ticket Price: Rs. " + totalPrice);
		

	}

}
