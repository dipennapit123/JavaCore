package aggregation;

public class Test {
	public static void main(String[] args) {
		Car c =new Car();
		c.setColor("Blue");
		c.setPrice(90000);
		c.setModel("BMX600");
		
		Employee emp=new Employee();
		emp.setId(4545);
		emp.setName("Dipen");
		emp.setPhone("987774484484");
		emp.setSalary(1223333);
		emp.setCar(c);
		
		System.out.println("Id ="+emp.getId());
		System.out.println("Name ="+emp.getName());
		System.out.println("Salary ="+emp.getSalary());
		System.out.println("Phone ="+emp.getPhone());
		System.out.println("-------- car info ------------");
		System.out.println("Price ="+emp.getCar().getPrice());
		System.out.println("Model ="+emp.getCar().getModel());
		System.out.println("Price ="+emp.getCar().getColor());
		
		
		
		
	}

}
