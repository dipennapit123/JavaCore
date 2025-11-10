package Encapsulation;

public class Test {
	public static void main(String[] args) {
		Customer c=new Customer();
		c.setId(434);
		c.setName("Hari KC");
		c.setAge(20);
		c.setCity("Kathmandu");
		System.out.println(c);
//		System.out.println("Id = "+c.getId());
//		System.out.println("Name = "+c.getName());
//		System.out.println("Aged = "+c.getAge());
//		System.out.println("City = "+c.getCity());
	}

}
