package ObjectWithArray;

import java.util.Scanner;

public class TestEmplyee {
	public static void main(String[] args) {
		// create array
		Employee emps[] = new Employee[4];

		// write data
		Scanner sc = new Scanner(System.in);
		for (int i = 0; i < emps.length; i++) {
			Employee e = new Employee();
			System.out.print("Enter ID: ");
			e.setId(sc.nextInt());
			System.out.print("Enter Salary: ");
			e.setSalary(sc.nextInt());
			System.out.print("Enter Your Name: ");
			e.setName(sc.next());
			System.out.print("Enter City: ");
			e.setCity(sc.next());
			System.out.print("Enter Company: ");
			e.setCompany(sc.next());
			System.out.print("Enter Department: ");
			e.setDepartment(sc.next());

			System.out.print("Enter Post: ");
			e.setPost(sc.next());

			emps[i] = e;

		}

		// read data
		int totalSalary = 0;
		int adminCount = 0;
		int highestSalary=emps[0].getSalary();
		int lowestSalary=emps[0].getSalary();
		Employee highestEmployee=emps[0];
		Employee lowestEmployee=emps[0];
		
		
		for (Employee emp : emps) {
			totalSalary = totalSalary + emp.getSalary();

			if (emp.getDepartment().equalsIgnoreCase("it")) {
				System.out.println(emp);
			}

			if (emp.getDepartment().equalsIgnoreCase("admin")) {
				adminCount++;
			}
			if(highestSalary<emp.getSalary()) {
				highestSalary=emp.getSalary();
				highestEmployee=emp;
			}

		}
		//total salary
		System.out.println("Total Salary of Employee : " + totalSalary);
		System.out.println("Total Admin Employees: " + adminCount);
		System.out.println("Employee details of highest Salary of "+highestSalary+" "+highestEmployee);
	}

}
