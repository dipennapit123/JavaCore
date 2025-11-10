package javaCollections;

import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.TreeSet;

public class SetTest {
	public static void main(String[] args) {
		Set<String> set = new HashSet<>();
		set.add("Nepal");
		set.add("Japan");
		set.add("Korea");
		set.add("India");
		set.add("Korea");
		set.add("France");
		set.add("China");

		set.add("India");
		set.add("Japan");
		set.add("China");
		System.out.println(set);
		Set<String> tset = new TreeSet<>();
		set.add("Nepal");
		set.add("Japan");
		set.add("Korea");
		set.add("India");
		set.add("Korea");
		set.add("France");
		set.add("China");

		set.add("India");
		set.add("Japan");
		set.add("China");
		System.out.println(tset);
		
		Set<String> lset = new LinkedHashSet<>();
		

		set.add("Nepal");
		set.add("Japan");
		set.add("Korea");
		set.add("India");
		set.add("Korea");
		set.add("France");
		set.add("China");

		set.add("India");
		set.add("Japan");
		set.add("China");

		System.out.println(lset);
		
		/*
		 * q>Create Set of:
		 * a.Dog
		 * b.Book
		 */

	}
}
