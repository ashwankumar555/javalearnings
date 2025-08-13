package com.example.my_first_maven_project;

import java.util.ArrayList;

class Color {
	  void addColor() {
	    System.out.println("Colorful Life");
	  }
	}
	class Red extends Color {
	@Override
	  void addColor() { // Typo here!
	    System.out.println("Red Color!");
	  }
	}
public class JavaAnnotations {
	@Deprecated
	  static void oldMethod() {
	    System.out.println("This method is outdated.");
	  }
	@SuppressWarnings("unchecked")
	public static void main(String[] args) {
		Color myColor = new Red();
		myColor.addColor();
		oldMethod();
		ArrayList cars = new ArrayList();
	    cars.add("Volvo");
	    System.out.println(cars);
	}
}
