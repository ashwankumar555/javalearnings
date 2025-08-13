package com.example.my_first_maven_project;

import java.util.ArrayList;
import java.util.function.Consumer;

public class LambdaExample {

	public static void main(String[] args) {
		ArrayList<Integer> numbers = new ArrayList<Integer>();
	    numbers.add(5);
	    numbers.add(9);
	    numbers.add(8);
	    numbers.add(1);
	    //Using forEach loop
	    numbers.forEach( (n) -> { System.out.print(n+" "); } );
	    System.out.println();
	    
	    //Use Java's Consumer interface to store a lambda expression in a variable:
	    Consumer<Integer> method = (n) -> { System.out.print(n+" "); };
	    numbers.forEach( method );
	}
}
