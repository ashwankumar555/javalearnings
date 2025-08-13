package com.example.my_first_maven_project;

class Child {
	  protected String brand = "Ford";        // Child attribute
	  public void honk() {                    // Child method
	    System.out.println("Child class statement");
	  }
	}
public class Inheritance extends Child {
		  private String modelName = "Mustang";    // Inheritance class attribute
		  public static void main(String[] args) {
		    // Create a myCar object
			  Inheritance myCar = new Inheritance();
		    // Call the honk() method (from the Child class) on the myCar object
		    myCar.honk();
		    // Display the value of the brand attribute (from the Vehicle class) and the value of the modelName from the Car class
		    System.out.println(myCar.brand + " " + myCar.modelName);
	}
}
