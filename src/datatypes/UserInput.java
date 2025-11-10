package datatypes;

import java.util.Scanner;

public class UserInput {
	
	
	public static void main(String[] args) {
		//Scanner class is use to get data from user/keyboard
		
		
		int l;
		int b;
		
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter Length =");
		l=sc.nextInt();	
		
		System.out.print("Enter Breadth =");
		b=sc.nextInt();
		
		int a=l*b;
		System.out.println(a);
	}
	
	
	
	
	

}
