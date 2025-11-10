package constructor;

public class User {

	// instance variables

	String username;
	String password;

	// --------------- default constructor ------------
//	User(){
//		username="root";
//		password="123";
//	}
	
	
	User(String un){
		username=un;
	}
	
	

	// ---------------- parameterized constructor ---------------
	User(String username, String password) {
//		this();//calling default constructor
//		this(343,456);//calling parameterized constructor
		this.username = username;
		this.password = password;

		/*
		 * 'this' keyword use to current object.
		 * 
		 * using 'this' keyword we can call: a.instance variable. b.instance methods.
		 * c.constructor
		 */

	}

	void printUser() {
		System.out.println("Username :" + username);
		System.out.println("Password :" + password);
	}

	public static void main(String[] args) {
		User u = new User("hari", "4545554");
		u.printUser();
	}

}
