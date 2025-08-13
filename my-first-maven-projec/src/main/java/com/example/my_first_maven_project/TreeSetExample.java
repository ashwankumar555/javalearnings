package com.example.my_first_maven_project;
import java.util.TreeSet;
//A TreeSet is a collection that stores unique elements in sorted order.
public class TreeSetExample {
	public static void main(String[] args) {
		TreeSet<Integer> numbers = new TreeSet<>();
	    numbers.add(40);
	    numbers.add(10);
	    numbers.add(30);
	    numbers.add(20);
	    for (int n : numbers) {
	      System.out.println(n);
	    } 
	    TreeSet<String> cars = new TreeSet<>();
	    cars.add("Volvo");
	    cars.add("BMW");
	    cars.add("Ford");
	    cars.add("BMW");  // Duplicate
	    cars.add("Mazda");
	    System.out.println(cars);
	    System.out.println(cars.size());
	}
}
