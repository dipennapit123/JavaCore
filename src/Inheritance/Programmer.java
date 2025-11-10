package Inheritance;

public class Programmer extends Employee {
	String proLang;
	String project;
	int bonus;

	void print() {
//		super();//calling parent class constructor
		super.print();// calling parent class method
//		super.id//calling parent class properties
		
		System.out.println("P.Lang =" + proLang);
		System.out.println("project =" + project);
		System.out.println("bonus =" + bonus);
	}
	

}
