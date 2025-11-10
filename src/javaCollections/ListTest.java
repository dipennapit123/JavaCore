package javaCollections;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class ListTest {
	public static void main(String[] args) {
		
//		List<String> list = new ArrayList<>();
		
		List<String> list = new LinkedList<>();
		

		list.add("Hari");
		list.add("Ram");
		list.add("Shyam");
		list.add("anu");
		list.add("kamal");

		System.out.println(list.size());

		for (String s : list) {
			System.out.println(s);
		}
		System.out.println(list.remove(2));
		System.out.println(list);
		System.out.println(list.contains("Ram"));

		list.clear();
		System.out.println(list);

		list.add("Nepal");
		System.out.println(list);

	}
	/*
	 * Q1 Create list of :
	 * a.Student
	 * b.Car
	 * 
	 * Hint:
	 * List<Student> list new LinkedList<>();
	 * 
	 * list.add(object)
	 * 
	 */
	

}
